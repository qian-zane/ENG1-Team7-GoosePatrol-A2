package uk.ac.york.eng1.goosepatrol.core;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.GdxNativesLoader;
import org.junit.jupiter.api.*;
import org.mockito.*;
import uk.ac.york.eng1.goosepatrol.*;
import uk.ac.york.eng1.goosepatrol.geese.*;
import uk.ac.york.eng1.goosepatrol.item.*;
import uk.ac.york.eng1.goosepatrol.mechanics.*;
import uk.ac.york.eng1.goosepatrol.score.*;
import uk.ac.york.eng1.goosepatrol.ui.*;
import java.util.*;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GameScreenIntegrationTest {

    static { GdxNativesLoader.load(); }

    private final List<AutoCloseable> mocks = new ArrayList<>();
    private Graphics oldGraphics;
    private Input oldInput;
    private Files oldFiles;
    private GL20 oldGl, oldGl20;
    private CoreMain game;
    private GameScreen screen;
    private GameTimer timer;
    private OrthographicCamera camera;
    private MapManager map;
    private Input input;
    private SpriteBatch batch;

    @BeforeEach
    void setup() throws Exception {
        oldGraphics = Gdx.graphics;
        oldInput = Gdx.input;
        oldFiles = Gdx.files;
        oldGl = Gdx.gl;
        oldGl20 = Gdx.gl20;

        Gdx.graphics = mock(Graphics.class);
        when(Gdx.graphics.getWidth()).thenReturn(1280);
        when(Gdx.graphics.getHeight()).thenReturn(720);
        when(Gdx.graphics.getDeltaTime()).thenReturn(0.016f);
        input = mock(Input.class);
        Gdx.input = input;
        Gdx.files = mock(Files.class);
        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = Gdx.gl;

        game = mock(CoreMain.class);
        batch = mock(SpriteBatch.class);
        when(game.getBatch()).thenReturn(batch);
        when(game.getDifficulty()).thenReturn(Difficulty.NORMAL);
        when(game.getFont(anyInt())).thenReturn(mock(BitmapFont.class));

        camera = new OrthographicCamera();
        camera.setToOrtho(false,1600,1280);

        CollisionManager collision = mock(CollisionManager.class);
        when(collision.getWorldWidth()).thenReturn(1600f);
        when(collision.getWorldHeight()).thenReturn(1280f);

        WorldBounds world = new WorldBounds(1600,1280);

        var maps = mockConstruction(MapManager.class,
            (m,c) -> {
                when(m.getCamera()).thenReturn(camera);
                when(m.getCollisionManager()).thenReturn(collision);
                when(m.getWorldBounds()).thenReturn(world);
                when(m.createSpawnPositionFinder(any(Random.class)))
                    .thenReturn(new SpawnPositionFinder(
                        world,collision,new Random(42)));
            });

        mocks.add(maps);

        mocks.add(mockConstruction(Texture.class,
            (m,c) -> {
                when(m.getWidth()).thenReturn(64);
                when(m.getHeight()).thenReturn(64);
            }));

        mocks.add(mockConstruction(Player.class,
            (m,c) -> {
                when(m.getX()).thenReturn(800f);
                when(m.getY()).thenReturn(500f);
                when(m.getWidth()).thenReturn(32f);
                when(m.getHeight()).thenReturn(32f);
                when(m.getBoundingRectangle()).thenAnswer(
                    i -> new Rectangle(800,500,32,32));
            }));

        mocks.add(mockConstruction(HUD.class));
        mocks.add(mockConstruction(StatusPanel.class));
        mocks.add(mockConstruction(TacticalOverlay.class));
        mocks.add(mockConstruction(ItemUseEffects.class));
        mocks.add(mockConstruction(ItemIcons.class));

        mocks.add(mockConstruction(InventoryView.class,
            (m,c) -> when(m.hoveredSlot()).thenReturn(-1)));

        mocks.add(mockConstruction(PauseMenu.class,
            (m,c) -> when(m.update(any(CoreMain.class)))
                .thenReturn(PauseMenu.Action.NONE)));

        screen = new GameScreen(game);
        map = maps.constructed().get(0);
        timer = field("timer",GameTimer.class);
    }

    private <T> T field(String name,Class<T> type)
            throws Exception {
        Field f = GameScreen.class.getDeclaredField(name);
        f.setAccessible(true);
        return type.cast(f.get(screen));
    }

    @SuppressWarnings("unchecked")
    private List<Geese> geese() throws Exception {
        return field("geese",List.class);
    }

    private GameState state() throws Exception {
        return field("state",GameState.class);
    }

    @AfterEach
    void cleanup() throws Exception {
        try {
            if(screen != null) screen.dispose();
        } finally {
            for(int i=mocks.size()-1;i>=0;i--)
                mocks.get(i).close();

            Gdx.graphics=oldGraphics;
            Gdx.input=oldInput;
            Gdx.files=oldFiles;
            Gdx.gl=oldGl;
            Gdx.gl20=oldGl20;
        }
    }

    @Test
    void freshRoundStartsPaused() throws Exception {
        assertEquals(GameState.PAUSED,state());
        assertTrue(timer.isPaused);
        assertEquals(300f,timer.getRemaining(),0.001f);
        assertEquals(3,geese().size());
    }

    @Test
    void pausedFrameDoesNotConsumeTime() throws Exception {
        screen.render(1f);
        assertEquals(300f,timer.getRemaining(),0.001f);
        assertEquals(GameState.PAUSED,state());
        verify(map).render();
    }

    @Test
    void resumeAdvancesActiveTime() throws Exception {
        screen.resumeGame();
        screen.render(1f);
        assertEquals(GameState.RUNNING,state());
        assertEquals(299f,timer.getRemaining(),0.001f);
        assertEquals(1f,timer.getElapsedSeconds(),0.001f);
    }

    @Test
    void pauseAndResumePreserveElapsedTime() {
        screen.resumeGame();
        screen.render(1f);
        screen.pauseGame();
        screen.render(10f);
        assertEquals(299f,timer.getRemaining(),0.001f);
        screen.resumeGame();
        screen.render(2f);
        assertEquals(297f,timer.getRemaining(),0.001f);
        assertEquals(3f,timer.getElapsedSeconds(),0.001f);
    }

    @Test
    void losingWindowFocusPausesRound() throws Exception {
        screen.resumeGame();
        screen.pause();
        screen.resume();
        assertEquals(GameState.PAUSED,state());
        assertTrue(timer.isPaused);
    }

    @Test
    void escapePausesRunningRound() throws Exception {
        screen.resumeGame();
        when(input.isKeyJustPressed(Input.Keys.ESCAPE))
            .thenReturn(true);
        screen.render(1f);
        assertEquals(GameState.PAUSED,state());
        assertEquals(300f,timer.getRemaining(),0.001f);
    }

    @Test
    void radarCanBeToggled() throws Exception {
        screen.resumeGame();
        assertTrue(field("radarVisible",Boolean.class));
        when(input.isKeyJustPressed(Input.Keys.TAB))
            .thenReturn(true);
        screen.render(0.016f);
        assertFalse(field("radarVisible",Boolean.class));
        screen.render(0.016f);
        assertTrue(field("radarVisible",Boolean.class));
    }

    @Test
    void resizePreservesWorldAspectRatio() {
        screen.resize(1920,1080);
        assertEquals(1920f/1080f,
            camera.viewportWidth/camera.viewportHeight,0.001f);
        float previous = camera.viewportWidth;
        screen.resize(0,0);
        assertEquals(previous,camera.viewportWidth);
    }

    @Test
    void clearingFirstWaveStartsSecond() throws Exception {
        screen.resumeGame();
        for(Geese goose:geese())
            while(goose.isHungry()) goose.feed();

        screen.render(0.016f);

        assertEquals(2,
            field("waveManager",GooseWaveManager.class)
                .getWaveCount());
        assertEquals(4,geese().size());
    }

    @Test
    void timeoutProducesOneFinalResult() throws Exception {
        screen.resumeGame();
        screen.render(300f);

        assertEquals(GameState.LOST,state());
        assertTrue(timer.isPaused);

        ArgumentCaptor<RoundResult> result =
            ArgumentCaptor.forClass(RoundResult.class);

        verify(game).showEndScreen(
            result.capture(),eq("TIME IS UP!"));

        assertFalse(result.getValue().stats().won());
        assertEquals("05:00",
            result.getValue().formattedPlayTime());

        screen.render(1f);
        verify(game,times(1)).showEndScreen(
            any(RoundResult.class),anyString());
    }

    @Test
    void completingAllWavesProducesVictory() throws Exception {
        screen.resumeGame();

        for(int wave=1;wave<=4;wave++) {
            for(Geese goose:geese())
                while(goose.isHungry()) goose.feed();

            screen.render(0.016f);
        }

        assertEquals(GameState.WON,state());
        assertTrue(timer.isPaused);

        ArgumentCaptor<RoundResult> result =
            ArgumentCaptor.forClass(RoundResult.class);

        verify(game).showEndScreen(
            result.capture(),eq("YOU WIN!"));

        assertTrue(result.getValue().stats().won());
    }

    @Test
    void pauseMenuCanRestartRound() throws Exception {
        PauseMenu menu=field("pauseMenu",PauseMenu.class);
        when(menu.update(game)).thenReturn(PauseMenu.Action.RESTART);
        screen.render(0f);
        verify(game).startNewGame();
    }

    @Test
    void pauseMenuCanReturnToMainMenu() throws Exception {
        PauseMenu menu=field("pauseMenu",PauseMenu.class);
        when(menu.update(game)).thenReturn(PauseMenu.Action.MAIN_MENU);
        screen.render(0f);
        verify(game).showMainMenu();
    }

    @Test
    void pauseMenuCanChangeDifficulty() throws Exception {
        PauseMenu menu=field("pauseMenu",PauseMenu.class);
        when(menu.update(game)).thenReturn(PauseMenu.Action.DIFFICULTY);
        screen.render(0f);
        verify(game).showDifficultyMenu();
    }


    @Test
    void pauseMenuResumeStartsRound() throws Exception {
        PauseMenu menu = field("pauseMenu", PauseMenu.class);
        when(menu.update(game)).thenReturn(PauseMenu.Action.RESUME);
        screen.render(0f);
        assertEquals(GameState.RUNNING, state());
        assertFalse(timer.isPaused);
    }

    @Test
    void pauseMenuQuitExitsApplication() throws Exception {
        Application previous = Gdx.app;
        try {
            Gdx.app = mock(Application.class);
            PauseMenu menu = field("pauseMenu", PauseMenu.class);
            when(menu.update(game)).thenReturn(PauseMenu.Action.QUIT);
            screen.render(0f);
            verify(Gdx.app).exit();
            assertTrue(timer.isPaused);
        } finally {
            Gdx.app = previous;
        }
    }

    @Test
    void inventoryClickIsHandledDuringGameplay() throws Exception {
        screen.resumeGame();
        InventoryView view = field("inventoryView", InventoryView.class);
        when(view.hoveredSlot()).thenReturn(0);
        when(input.isButtonJustPressed(Input.Buttons.LEFT)).thenReturn(true);
        screen.render(0.016f);
        verify(view).handleClick();
        assertEquals(GameState.RUNNING, state());
    }

    @Test
    void activeEffectsAreDisplayedAndAdvance() throws Exception {
        var effects = field("effects",
            uk.ac.york.eng1.goosepatrol.effects.EffectManager.class);

        for (var type :
            uk.ac.york.eng1.goosepatrol.effects.EffectType.values()) {
            effects.activate(type, 8f);
        }

        screen.resumeGame();
        screen.render(1f);

        for (var type :
            uk.ac.york.eng1.goosepatrol.effects.EffectType.values()) {
            assertTrue(effects.isActive(type));
            assertEquals(7f, effects.getRemaining(type), 0.001f);
        }

        screen.pauseGame();
        screen.render(2f);

        for (var type :
            uk.ac.york.eng1.goosepatrol.effects.EffectType.values()) {
            assertEquals(7f, effects.getRemaining(type), 0.001f);
        }
    }

    @Test
    void secondWaveCreatesChargeState() throws Exception {
        screen.resumeGame();

        for (Geese goose : geese())
            while (goose.isHungry()) goose.feed();

        screen.render(0.016f);
        screen.render(0.016f);

        Map<?, ?> charges = field("gooseCharges", Map.class);
        assertEquals(1, charges.size());
    }

    @Test
    void finalWaveCreatesBossChargeState() throws Exception {
        screen.resumeGame();

        for (int wave = 1; wave <= 3; wave++) {
            for (Geese goose : geese())
                while (goose.isHungry()) goose.feed();
            screen.render(0.016f);
        }

        screen.render(0.016f);

        Geese boss = geese().stream()
            .filter(Geese::isBoss).findFirst().orElseThrow();

        Map<?, ?> charges = field("gooseCharges", Map.class);
        assertTrue(charges.containsKey(boss));
        assertEquals(3, charges.size());
    }

    @Test
    void sprintWithoutMovementDoesNotConsumeStamina() throws Exception {
        screen.resumeGame();
        when(input.isKeyPressed(Input.Keys.SHIFT_LEFT)).thenReturn(true);
        screen.render(1f);
        PlayerVitals vitals = field("vitals", PlayerVitals.class);
        assertTrue(vitals.canSprint());
        assertEquals(GameState.RUNNING, state());
    }

    @Test
    void screenLifecyclePreservesPausedRound() throws Exception {
        screen.show();
        screen.hide();
        screen.resume();
        assertEquals(GameState.PAUSED, state());
        assertTrue(timer.isPaused);
    }


    @Test
    void performanceMonitorCanBeEnabledAndDisabled() throws Exception {
        screen.resumeGame();
        when(input.isKeyJustPressed(Input.Keys.F3)).thenReturn(true);
        screen.render(0.5f);
        assertTrue(field("performanceVisible",Boolean.class));

        when(input.isKeyJustPressed(Input.Keys.F3)).thenReturn(false);
        screen.render(0.5f);
        assertEquals(2,field("displayedFps",Integer.class).intValue());
        assertEquals(500f,field("displayedWorstMs",Float.class),0.01f);

        when(input.isKeyJustPressed(Input.Keys.F3)).thenReturn(true);
        screen.render(0.016f);
        assertFalse(field("performanceVisible",Boolean.class));
    }

    @Test
    void overwhelmingPressureEndsRound() throws Exception {
        screen.resumeGame();
        PlayerVitals vitals=field("vitals",PlayerVitals.class);
        vitals.applyGoosePressure(100);
        screen.render(0.016f);
        assertEquals(GameState.LOST,state());
        assertTrue(timer.isPaused);
        verify(game).showEndScreen(any(RoundResult.class),anyString());
    }

    private void recreateRound(Difficulty difficulty,
                               boolean tutorialMode) throws Exception {
        screen.dispose();
        when(game.getDifficulty()).thenReturn(difficulty);
        screen=new GameScreen(game,tutorialMode);
        timer=field("timer",GameTimer.class);
    }

    private void completeTutorialSkills() throws Exception {
        TutorialProgress t=field("tutorial",TutorialProgress.class);
        t.observe(64,false,false,false);
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());
        t.observeSwitch(true,false);
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());
        t.observeSwitch(false,true);
        assertEquals(TutorialProgress.Step.SELECT,t.getStep());

        t.observe(0,true,false,false);
        t.observe(0,false,true,false);
        t.observe(64,false,false,true);
        t.observe(0,false,false,false,true,false);
        t.observe(0,false,false,false,false,true);
        assertEquals(TutorialProgress.Step.COMPLETE,t.getStep());
    }

    @Test
    void tutorialStartsWithOneGooseAndNoSupplyStation() throws Exception {
        recreateRound(Difficulty.NORMAL,true);
        assertEquals(1,geese().size());
        assertNull(field("supplyBounds",Rectangle.class));
        screen.render(1f);
        assertEquals(GameState.RUNNING,state());
        assertEquals(300f,timer.getRemaining(),0.001f);
        verify(game,never()).showEndScreen(
            any(RoundResult.class),anyString());
    }

    @Test
    void unfinishedTutorialEscapeOpensDifficultyMenu() throws Exception {
        recreateRound(Difficulty.NORMAL,true);
        when(input.isKeyJustPressed(Input.Keys.ESCAPE))
            .thenReturn(true);
        screen.render(0.016f);
        verify(game).showDifficultyMenu();
        verify(game,never()).showMainMenu();
    }

    @Test
    void completedTutorialEnterOpensDifficultyMenu() throws Exception {
        recreateRound(Difficulty.NORMAL,true);
        completeTutorialSkills();
        when(input.isKeyJustPressed(Input.Keys.ENTER))
            .thenReturn(true);
        screen.render(0.016f);
        verify(game).showDifficultyMenu();
    }

    @Test
    void completedTutorialEscapeOpensDifficultyMenu() throws Exception {
        recreateRound(Difficulty.NORMAL,true);
        completeTutorialSkills();
        when(input.isKeyJustPressed(Input.Keys.ESCAPE))
            .thenReturn(true);
        screen.render(0.016f);
        verify(game).showDifficultyMenu();
        verify(game,never()).showMainMenu();
    }

    @Test
    void completedTutorialWaitsForConfirmation() throws Exception {
        recreateRound(Difficulty.NORMAL,true);
        completeTutorialSkills();
        screen.render(10f);
        assertEquals(300f,timer.getRemaining(),0.001f);
        verify(game,never()).showDifficultyMenu();
        verify(game,never()).showEndScreen(
            any(RoundResult.class),anyString());
    }

    @Test
    void easyRoundCompletesThreeWaves() throws Exception {
        recreateRound(Difficulty.EASY,false);
        screen.resumeGame();
        for(int wave=1;wave<=3;wave++) {
            assertEquals(wave+2,geese().size());
            for(Geese goose:geese())
                while(goose.isHungry()) goose.feed();
            screen.render(0.016f);
        }
        assertEquals(GameState.WON,state());
        verify(game).showEndScreen(
            any(RoundResult.class),eq("YOU WIN!"));
    }

    @Test
    void hardRoundCompletesFiveWaves() throws Exception {
        recreateRound(Difficulty.HARD,false);
        screen.resumeGame();
        for(int wave=1;wave<=5;wave++) {
            assertEquals(wave+3,geese().size());
            if(wave==5) {
                Geese boss=geese().stream()
                    .filter(Geese::isBoss).findFirst().orElseThrow();
                assertEquals(15,boss.getRequiredFeeds());
            }
            for(Geese goose:geese())
                while(goose.isHungry()) goose.feed();
            screen.render(0.016f);
        }
        assertEquals(GameState.WON,state());
        verify(game).showEndScreen(
            any(RoundResult.class),eq("YOU WIN!"));
    }

    @Test
    void pausePreservesSupplyCooldown() throws Exception {
        SupplyStation supply=field("supply",SupplyStation.class);
        assertTrue(supply.update(3f,true,true,false,false));
        screen.render(10f);
        assertEquals(20f,supply.cooldown(),0.001f);
    }

    @Test
    void supplyProgressCancelsWhenRoundPaused() throws Exception {
        screen.resumeGame();
        SupplyStation supply=field("supply",SupplyStation.class);
        supply.update(2f,true,true,false,false);
        screen.pauseGame();
        assertEquals(0f,supply.progress(),0.001f);
    }



    @Test
    void tutorialSwitchRequiresActualQAndEInput() throws Exception {
        recreateRound(Difficulty.NORMAL,true);
        var t=field("tutorial",TutorialProgress.class);
        var bag=field("bag",Inventory.class);

        t.observe(64,false,false,false);
        bag.select(1);

        screen.render(0.016f);
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());

        when(input.isKeyJustPressed(Input.Keys.Q)).thenReturn(true);
        screen.render(0.016f);
        assertTrue(t.previousDemonstrated());
        assertFalse(t.nextDemonstrated());
        assertEquals(TutorialProgress.Step.SWITCH,t.getStep());

        when(input.isKeyJustPressed(Input.Keys.Q)).thenReturn(false);
        when(input.isKeyJustPressed(Input.Keys.E)).thenReturn(true);
        screen.render(0.016f);
        assertEquals(TutorialProgress.Step.SELECT,t.getStep());

        when(input.isKeyJustPressed(Input.Keys.E)).thenReturn(false);
        when(input.isKeyJustPressed(Input.Keys.NUM_1)).thenReturn(true);
        screen.render(0.016f);

        assertEquals(TutorialProgress.Step.FEED,t.getStep());
        assertTrue(bag.getSelected() instanceof Oats);
    }

    @Test
    void earlyWorldClickCannotConsumeTutorialFood() throws Exception {
        recreateRound(Difficulty.NORMAL,true);
        var bag=field("bag",Inventory.class);
        var item=bag.getSelected();
        int before=item.getUses();

        when(input.isButtonJustPressed(Input.Buttons.LEFT))
            .thenReturn(true);

        screen.render(0.016f);

        assertEquals(before,item.getUses());
        assertEquals("Complete the current step first.",
                field("eventMessage",String.class));
    }

    @Test
    void selectingOtherItemAndClickingCannotBypassTutorial()
            throws Exception {
        recreateRound(Difficulty.NORMAL,true);
        var t=field("tutorial",TutorialProgress.class);
        var bag=field("bag",Inventory.class);

        t.observe(64,false,false,false);
        t.observeSwitch(true,true);
        t.observe(0,true,false,false);

        bag.select(0);

        var bread=bag.getItems().get(1);
        int before=bread.getUses();

        when(input.isKeyJustPressed(Input.Keys.NUM_2))
            .thenReturn(true);
        when(input.isButtonJustPressed(Input.Buttons.LEFT))
            .thenReturn(true);

        screen.render(0.016f);

        assertSame(bread,bag.getSelected());
        assertEquals(before,bread.getUses());
        assertEquals("Complete the current step first.",
                field("eventMessage",String.class));
    }

    @Test
    void completedTrainingGooseAdvancesToSprint() throws Exception {
        recreateRound(Difficulty.NORMAL,true);
        var t=field("tutorial",TutorialProgress.class);

        t.observe(64,false,false,false);
        t.observeSwitch(true,true);
        t.observe(0,true,false,false);

        for(var goose:geese())
            while(goose.isHungry()) goose.feed();

        screen.render(0.016f);

        assertEquals(TutorialProgress.Step.SPRINT,t.getStep());
        assertEquals("Step completed!",
                field("eventMessage",String.class));
        assertEquals(300f,timer.getRemaining(),0.001f);
    }

    @Test
    void stationaryResupplyAddsFoodAndStartsCooldown()
            throws Exception {
        var bag=field("bag",Inventory.class);
        var supply=field("supply",SupplyStation.class);
        var bounds=field("supplyBounds",Rectangle.class);
        var player=field("player",Player.class);

        assertNotNull(bounds);

        float px=bounds.x+bounds.width/2f-16f;
        float py=bounds.y+bounds.height/2f-16f;

        when(player.getX()).thenReturn(px);
        when(player.getY()).thenReturn(py);
        when(player.getBoundingRectangle())
                .thenReturn(new Rectangle(px,py,32,32));

        int oats=bag.getItems().get(0).getUses();
        int bread=bag.getItems().get(1).getUses();

        screen.resumeGame();

        when(input.isKeyPressed(Input.Keys.R)).thenReturn(true);

        // Exercise the same supply handler used by render.
        var method=GameScreen.class.getDeclaredMethod(
                "updateSupply",float.class,boolean.class,boolean.class);
        method.setAccessible(true);

        assertEquals(false,method.invoke(screen,2f,false,false));
        assertEquals(true,method.invoke(screen,1f,false,false));

        assertEquals(oats+5,bag.getItems().get(0).getUses());
        assertEquals(bread+2,bag.getItems().get(1).getUses());
        assertEquals(20f,supply.cooldown(),0.001f);
        assertEquals(false,method.invoke(screen,3f,false,false));
    }


    private GardenArena newGardenArenaForRegression(
            SecretGardenChallenge challenge) {
        assertTrue(challenge.discover());

        Texture texture=mock(Texture.class);
        when(texture.getWidth()).thenReturn(64);
        when(texture.getHeight()).thenReturn(64);

        return new GardenArena(game,challenge,
                texture,texture,texture,mock(ItemIcons.class));
    }

    private GameTimer gardenRegressionTimer() {
        GameTimer t=mock(GameTimer.class);
        when(t.format()).thenReturn("04:59");
        return t;
    }

    private <T> T gardenField(GardenArena arena,
            String name,Class<T> type) throws Exception {
        Field f=GardenArena.class.getDeclaredField(name);
        f.setAccessible(true);
        return type.cast(f.get(arena));
    }

    @Test
    void gardenCreatesCorrectTargetsForEveryDifficulty() {
        for(Difficulty difficulty:Difficulty.values()) {
            when(game.getDifficulty()).thenReturn(difficulty);
            var challenge=new SecretGardenChallenge(difficulty);
            var arena=newGardenArenaForRegression(challenge);

            try {
                assertEquals(challenge.stock().geese(),
                        challenge.remainingGeese());
                assertEquals(SecretGardenChallenge.State.ACTIVE,
                        challenge.state());
                assertEquals(challenge.stock().oats(),
                        challenge.inventory().getItems().get(0).getUses());
            } finally {
                arena.dispose();
            }
        }
    }

    @Test
    void gardenActiveFrameUpdatesSharedTimer() {
        var challenge=new SecretGardenChallenge(Difficulty.EASY);
        var arena=newGardenArenaForRegression(challenge);
        var t=gardenRegressionTimer();

        try {
            assertEquals(GardenArena.Outcome.ACTIVE,
                    arena.render(0.016f,t));
            verify(t).update(0.016f);
            verify(batch,atLeastOnce()).begin();
            verify(batch,atLeastOnce()).end();
            assertEquals(5,challenge.remainingGeese());
        } finally {
            arena.dispose();
        }
    }

    @Test
    void gardenPauseFreezesTimerAndMovement() throws Exception {
        var arena=newGardenArenaForRegression(
                new SecretGardenChallenge(Difficulty.EASY));
        var t=gardenRegressionTimer();

        try {
            var before=new Rectangle(
                    gardenField(arena,"player",Rectangle.class));

            arena.pause();
            when(input.isKeyPressed(Input.Keys.D)).thenReturn(true);

            assertEquals(GardenArena.Outcome.ACTIVE,
                    arena.render(0.1f,t));

            verify(t,never()).update(anyFloat());
            assertEquals(before,
                    gardenField(arena,"player",Rectangle.class));

            when(input.isKeyJustPressed(Input.Keys.SPACE))
                    .thenReturn(true);

            assertEquals(GardenArena.Outcome.ACTIVE,
                    arena.render(0.1f,t));

            verify(t).update(0.1f);
            assertTrue(gardenField(arena,"player",Rectangle.class).x
                    >before.x);
        } finally {
            arena.dispose();
        }
    }

    @Test
    void gardenEscapeReturnsAbandonedOutcome() {
        var arena=newGardenArenaForRegression(
                new SecretGardenChallenge(Difficulty.EASY));
        var t=gardenRegressionTimer();

        try {
            when(input.isKeyJustPressed(Input.Keys.ESCAPE))
                    .thenReturn(true);

            assertEquals(GardenArena.Outcome.ABANDONED,
                    arena.render(0.1f,t));

            verify(t,never()).update(anyFloat());
        } finally {
            arena.dispose();
        }
    }

    @Test
    void gardenCannotContinueAfterMainTimerExpires() {
        var arena=newGardenArenaForRegression(
                new SecretGardenChallenge(Difficulty.NORMAL));
        var t=gardenRegressionTimer();

        try {
            when(t.isFinished()).thenReturn(true);

            assertEquals(GardenArena.Outcome.TIME_UP,
                    arena.render(0.1f,t));
            verify(t).update(0.1f);
        } finally {
            arena.dispose();
        }
    }

    @Test
    void gardenMovementCannotCrossArenaBoundary() throws Exception {
        var arena=newGardenArenaForRegression(
                new SecretGardenChallenge(Difficulty.EASY));

        try {
            var p=gardenField(arena,"player",Rectangle.class);
            p.setPosition(21,60);

            when(input.isKeyPressed(Input.Keys.A)).thenReturn(true);

            arena.render(0.1f,gardenRegressionTimer());

            assertTrue(gardenField(arena,"player",Rectangle.class).x
                    >=20f);
        } finally {
            arena.dispose();
        }
    }

    @Test
    void gardenTreasureCannotBeClaimedBeforeClearing() throws Exception {
        var challenge=new SecretGardenChallenge(Difficulty.EASY);
        var arena=newGardenArenaForRegression(challenge);

        try {
            gardenField(arena,"player",Rectangle.class)
                    .setPosition(384,420);

            when(input.isKeyJustPressed(Input.Keys.F))
                    .thenReturn(true);

            assertEquals(GardenArena.Outcome.ACTIVE,
                    arena.render(0f,gardenRegressionTimer()));

            assertFalse(challenge.completed());
        } finally {
            arena.dispose();
        }
    }

    @Test
    void gardenClearRequiresApproachingChestBeforeClaim() throws Exception {
        var challenge=new SecretGardenChallenge(Difficulty.EASY);
        var arena=newGardenArenaForRegression(challenge);
        var t=gardenRegressionTimer();

        try {
            for(Object target:gardenField(arena,"geese",List.class)) {
                Geese goose=(Geese)target;
                for(int i=0;i<goose.getRequiredFeeds();i++)
                    goose.feed();
                assertFalse(goose.isHungry());
            }

            when(input.isKeyJustPressed(Input.Keys.F))
                    .thenReturn(true);

            assertEquals(GardenArena.Outcome.ACTIVE,
                    arena.render(0f,t));
            assertEquals(SecretGardenChallenge.State.CLEARED,
                    challenge.state());

            gardenField(arena,"player",Rectangle.class)
                    .setPosition(384,420);

            assertEquals(GardenArena.Outcome.CLAIMED,
                    arena.render(0f,t));
        } finally {
            arena.dispose();
        }
    }

    @Test
    void gardenCameraKeepsArenaVisibleAtDifferentAspectRatios()
            throws Exception {
        var arena=newGardenArenaForRegression(
                new SecretGardenChallenge(Difficulty.HARD));

        try {
            for(int[] size:new int[][]{
                    {1280,720},{1024,768},{1920,1080},{800,1000}}) {

                when(Gdx.graphics.getWidth()).thenReturn(size[0]);
                when(Gdx.graphics.getHeight()).thenReturn(size[1]);

                arena.render(0f,gardenRegressionTimer());

                var cam=gardenField(arena,"camera",
                        OrthographicCamera.class);

                assertTrue(cam.viewportWidth>=800f);
                assertTrue(cam.viewportHeight>=520f);
                assertEquals((float)size[0]/size[1],
                        cam.viewportWidth/cam.viewportHeight,0.001f);
            }
        } finally {
            arena.dispose();
        }
    }

    @Test
    void gardenDrawsTargetPreviewForWorldPointer() throws Exception {
        var arena=newGardenArenaForRegression(
                new SecretGardenChallenge(Difficulty.EASY));
        var t=gardenRegressionTimer();

        try {
            arena.render(0f,t);

            Geese goose=(Geese)gardenField(
                    arena,"geese",List.class).get(0);

            gardenField(arena,"player",Rectangle.class)
                    .setPosition(goose.getTargetX()-110f,
                            goose.getTargetY()-16f);

            var cam=gardenField(arena,"camera",
                    OrthographicCamera.class);

            var point=cam.project(new com.badlogic.gdx.math.Vector3(
                    goose.getTargetX(),goose.getTargetY(),0f));

            when(input.getX()).thenReturn(Math.round(point.x));
            int mouseY=Gdx.graphics.getHeight()-Math.round(point.y);
            when(input.getY()).thenReturn(mouseY);

            arena.render(0f,t);

            var tactical=gardenField(arena,"tactical",
                    TacticalOverlay.class);

            verify(tactical,atLeastOnce()).drawTargeting(
                    eq(batch),any(BitmapFont.class),
                    anyFloat(),anyFloat(),anyFloat(),anyFloat(),
                    anyFloat(),anyFloat(),eq(true),eq(true));
        } finally {
            arena.dispose();
        }
    }


    private Object campusCall(String name,Class<?>[] types,
            Object... args) throws Exception {
        var method=GameScreen.class.getDeclaredMethod(name,types);
        method.setAccessible(true);
        return method.invoke(screen,args);
    }

    private void campusSet(String name,Object value) throws Exception {
        Field f=GameScreen.class.getDeclaredField(name);
        f.setAccessible(true);
        f.set(screen,value);
    }

    private uk.ac.york.eng1.goosepatrol.hidden_event.CampusEventZones
            campusZones() throws Exception {
        return field("campusEvents",
                uk.ac.york.eng1.goosepatrol.hidden_event
                        .CampusEventZones.class);
    }

    private int campusStock(Class<? extends Item> type)
            throws Exception {
        return field("bag",Inventory.class).getItems().stream()
                .filter(type::isInstance)
                .mapToInt(Item::getUses).sum();
    }

    private GardenArena enterGardenNormally() throws Exception {
        screen.resumeGame();

        campusSet("gardenEntrance",new Rectangle(800,500,32,32));

        String old=System.getProperty("goose.debugGarden");

        try {
            System.setProperty("goose.debugGarden","false");

            when(input.isKeyJustPressed(Input.Keys.F))
                    .thenReturn(true);

            assertEquals(true,campusCall(
                    "updateGardenEntrance",new Class<?>[0]));

            var arena=field("gardenArena",GardenArena.class);
            assertNotNull(arena);

            when(input.isKeyJustPressed(Input.Keys.F))
                    .thenReturn(false);

            return arena;
        } finally {
            if(old==null) System.clearProperty("goose.debugGarden");
            else System.setProperty("goose.debugGarden",old);
        }
    }

    @Test
    void campusGardenCannotBeEnteredFromFarAway() throws Exception {
        screen.resumeGame();

        campusSet("gardenEntrance",new Rectangle(100,100,32,32));

        when(input.isKeyJustPressed(Input.Keys.F)).thenReturn(true);

        assertEquals(false,campusCall(
                "updateGardenEntrance",new Class<?>[0]));

        assertNull(field("gardenArena",GardenArena.class));

        assertEquals(SecretGardenChallenge.State.HIDDEN,
                field("garden",SecretGardenChallenge.class).state());
    }

    @Test
    void campusGardenNaturalEntryAndAbandonmentPreserveInventory()
            throws Exception {

        int oats=campusStock(Oats.class);
        int bread=campusStock(Bread.class);
        int corn=campusStock(GoldenCorn.class);

        enterGardenNormally();

        assertEquals(SecretGardenChallenge.State.ACTIVE,
                field("garden",SecretGardenChallenge.class).state());

        when(input.isKeyJustPressed(Input.Keys.ESCAPE))
                .thenReturn(true);

        screen.render(0f);

        assertNull(field("gardenArena",GardenArena.class));

        assertEquals(SecretGardenChallenge.State.FAILED,
                field("garden",SecretGardenChallenge.class).state());

        assertEquals(oats,campusStock(Oats.class));
        assertEquals(bread,campusStock(Bread.class));
        assertEquals(corn,campusStock(GoldenCorn.class));
    }

    @Test
    void campusGardenTreasureRewardsMainInventoryOnce()
            throws Exception {

        int oats=campusStock(Oats.class);
        int bread=campusStock(Bread.class);
        int corn=campusStock(GoldenCorn.class);

        var arena=enterGardenNormally();
        var challenge=field("garden",SecretGardenChallenge.class);

        for(Object target:gardenField(arena,"geese",List.class)) {
            Geese goose=(Geese)target;

            for(int i=0;i<goose.getRequiredFeeds();i++)
                goose.feed();
        }

        gardenField(arena,"player",Rectangle.class)
                .setPosition(384,420);

        when(input.isKeyJustPressed(Input.Keys.F))
                .thenReturn(true);

        screen.render(0f);

        assertNull(field("gardenArena",GardenArena.class));
        assertTrue(challenge.completed());

        assertEquals(oats+10,campusStock(Oats.class));
        assertEquals(bread+4,campusStock(Bread.class));
        assertEquals(corn+2,campusStock(GoldenCorn.class));

        assertFalse(challenge.claimReward(
                field("bag",Inventory.class),
                field("vitals",PlayerVitals.class)));

        assertEquals(oats+10,campusStock(Oats.class));
    }

    @SuppressWarnings("unchecked")
    private List<Geese> campusAmbushTargets() throws Exception {
        List<Geese> targets=field("geese",List.class);
        targets.clear();

        Rectangle bounds=new Rectangle(0,0,1600,1280);

        for(int i=0;i<3;i++) {
            Geese goose=new Geese();

            goose.placeArenaSpawn(100+i*80,100,bounds);

            targets.add(goose);
        }

        return targets;
    }

    private void activateCampusAmbush() throws Exception {
        campusZones().discover(
                uk.ac.york.eng1.goosepatrol.hidden_event
                        .AdventureEvent.Type.ANGRY_GEESE,
                816,516);

        campusCall("startGooseAmbush",new Class<?>[0]);
    }

    @Test
    void campusAmbushPreservesGooseCountAndFeeding()
            throws Exception {

        var targets=campusAmbushTargets();

        targets.get(0).feed();
        int feeds=targets.get(0).getCompletedFeeds();

        activateCampusAmbush();

        assertEquals(3,targets.size());
        assertEquals(feeds,targets.get(0).getCompletedFeeds());

        long nearby=targets.stream()
                .filter(g->Math.hypot(g.getTargetX()-816,
                        g.getTargetY()-516)<=230)
                .count();

        assertEquals(2,nearby);

        for(int i=0;i<targets.size();i++) {
            for(int j=i+1;j<targets.size();j++) {
                assertFalse(targets.get(i).getBoundingRectangle()
                        .overlaps(targets.get(j).getBoundingRectangle()));
            }
        }
    }

    @Test
    void campusAmbushDoesNotSpawnInsideBlockedTerrain()
            throws Exception {

        var targets=campusAmbushTargets();

        var before=targets.stream()
                .map(g->new Rectangle(g.getBoundingRectangle()))
                .toList();

        when(map.getCollisionManager()
                .collidesWith(any(Rectangle.class)))
                .thenReturn(true);

        activateCampusAmbush();

        assertEquals(3,targets.size());

        for(int i=0;i<targets.size();i++) {
            assertEquals(before.get(i),
                    targets.get(i).getBoundingRectangle());
        }
    }

    @Test
    void campusActiveZonesRenderTheirSpatialFeedback()
            throws Exception {

        var zones=campusZones();

        zones.discover(
                uk.ac.york.eng1.goosepatrol.hidden_event
                        .AdventureEvent.Type.ANGRY_GEESE,816,516);

        zones.discover(
                uk.ac.york.eng1.goosepatrol.hidden_event
                        .AdventureEvent.Type.RAIN,816,516);

        zones.discover(
                uk.ac.york.eng1.goosepatrol.hidden_event
                        .AdventureEvent.Type.RELAXATION_BREAK,400,400);

        campusCall("drawCampusEventZones",
                new Class<?>[]{SpriteBatch.class},batch);

        verify(field("itemEffects",ItemUseEffects.class),
                atLeast(5)).drawRing(
                eq(batch),anyFloat(),anyFloat(),
                anyFloat(),any(Color.class),anyFloat());

        assertEquals(0.7f,zones.playerMultiplier(816,516));
        assertEquals(1.3f,zones.gooseMultiplier(816,516));
        assertEquals(25,zones.restRemaining());
    }

    @Test
    void campusRainDisplaysSlowdownStatus() throws Exception {
        campusZones().discover(
                uk.ac.york.eng1.goosepatrol.hidden_event
                        .AdventureEvent.Type.RAIN,816,516);

        campusCall("drawCampusStatus",
                new Class<?>[]{SpriteBatch.class,float.class,float.class},
                batch,1280f,720f);

        var font=game.getFont(16);

        verify(font).draw(
                eq(batch),
                eq("SLOWED -30% | Leave the puddle"),
                anyFloat(),anyFloat(),anyFloat(),
                anyInt(),eq(false));
    }

    @Test
    void campusExpiredAmbushCannotBeReactivatedByRecentering()
            throws Exception {

        var zones=campusZones();

        zones.discover(
                uk.ac.york.eng1.goosepatrol.hidden_event
                        .AdventureEvent.Type.ANGRY_GEESE,100,100);

        zones.update(10f,false,100,100,false,
                field("vitals",PlayerVitals.class));

        zones.recenterAmbush(816,516);

        assertNull(zones.ambush());
        assertEquals(1f,zones.gooseMultiplier(816,516));
    }


    @Test
    void campusGardenTimeoutEndsWholeRound() throws Exception {
        int oats=campusStock(Oats.class);

        enterGardenNormally();

        timer.timeRemaining=0.1f;

        screen.render(0.2f);

        assertTrue(timer.isFinished());
        assertNull(field("gardenArena",GardenArena.class));

        assertEquals(SecretGardenChallenge.State.FAILED,
                field("garden",SecretGardenChallenge.class).state());

        assertEquals(GameState.LOST,
                field("state",GameState.class));

        assertEquals(oats,campusStock(Oats.class));

        verify(game).showEndScreen(any(),eq("TIME IS UP!"));
    }

    @Test
    void campusGardenPausePreservesSharedCountdown()
            throws Exception {

        var arena=enterGardenNormally();

        float remaining=timer.getRemaining();

        arena.pause();

        screen.render(1f);

        assertEquals(remaining,timer.getRemaining(),0.001f);
        assertSame(arena,field("gardenArena",GardenArena.class));

        when(input.isKeyJustPressed(Input.Keys.P))
                .thenReturn(true);

        screen.render(0.1f);

        when(input.isKeyJustPressed(Input.Keys.P))
                .thenReturn(false);

        screen.render(0.1f);

        assertTrue(timer.getRemaining()<remaining);
    }

    @Test
    void campusGardenDiscoveryDoesNotAutomaticallyEnter()
            throws Exception {

        screen.resumeGame();

        campusSet("gardenEntrance",
                new Rectangle(800,500,32,32));

        assertEquals(false,campusCall(
                "updateGardenEntrance",new Class<?>[0]));

        assertEquals(SecretGardenChallenge.State.DISCOVERED,
                field("garden",SecretGardenChallenge.class).state());

        assertNull(field("gardenArena",GardenArena.class));

        campusCall("drawGardenEntrance",
                new Class<?>[]{SpriteBatch.class},batch);

        when(input.isKeyJustPressed(Input.Keys.F))
                .thenReturn(true);

        assertEquals(true,campusCall(
                "updateGardenEntrance",new Class<?>[0]));

        assertNotNull(field("gardenArena",GardenArena.class));
    }

    @Test
    void campusGardenAchievementIncludedInFinalResult()
            throws Exception {

        var arena=enterGardenNormally();

        for(Object target:gardenField(arena,"geese",List.class)) {
            Geese goose=(Geese)target;

            for(int i=0;i<goose.getRequiredFeeds();i++)
                goose.feed();
        }

        gardenField(arena,"player",Rectangle.class)
                .setPosition(384,420);

        when(input.isKeyJustPressed(Input.Keys.F))
                .thenReturn(true);

        screen.render(0f);

        assertTrue(field("garden",
                SecretGardenChallenge.class).completed());

        campusCall("finishRound",
                new Class<?>[]{boolean.class},true);

        verify(game).showEndScreen(
                argThat(result->result.achievements().contains(
                    uk.ac.york.eng1.goosepatrol.achievement
                        .Achievement.SECRET_GARDEN_CONQUEROR)),
                eq("YOU WIN!"));
    }

    @Test
    void campusTrainingTargetAvoidsPlayerAndGeese()
            throws Exception {

        Rectangle target=(Rectangle)campusCall(
                "nearbyTrainingTarget",
                new Class<?>[]{float.class,float.class},
                32f,32f);

        assertNotNull(target);
        assertTrue(map.getWorldBounds().contains(target));

        assertFalse(target.overlaps(
                new Rectangle(800,500,32,32)));

        for(Object obj:field("geese",List.class)) {
            Geese goose=(Geese)obj;

            assertFalse(target.overlaps(
                    goose.getBoundingRectangle()));
        }

        campusCall("prepareTrainingPickup",
                new Class<?>[0]);
    }

    @Test
    void campusTrainingSupplyUsesValidNearbyPosition()
            throws Exception {

        campusCall("prepareTrainingSupply",
                new Class<?>[0]);

        Rectangle target=field("supplyBounds",Rectangle.class);

        assertNotNull(target);
        assertTrue(map.getWorldBounds().contains(target));

        assertFalse(target.overlaps(
                new Rectangle(800,500,32,32)));
    }

}
