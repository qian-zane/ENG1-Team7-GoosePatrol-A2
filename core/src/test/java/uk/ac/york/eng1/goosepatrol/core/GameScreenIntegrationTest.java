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

}
