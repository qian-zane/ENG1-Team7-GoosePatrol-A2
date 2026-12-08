package uk.ac.york.eng1.goosepatrol.core;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.audio.*;
import com.badlogic.gdx.utils.GdxNativesLoader;
import org.junit.jupiter.api.*;
import org.mockito.MockedConstruction;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ScreenLifecycleTest {
    Graphics oldGraphics;
    Input oldInput;
    GL20 oldGl,oldGl20;
    CoreMain game;
    SpriteBatch batch;
    BitmapFont font;
    MockedConstruction<ShapeRenderer> shapes;

    @BeforeEach
    void setup() {
        GdxNativesLoader.load();
        oldGraphics = Gdx.graphics;
        oldInput = Gdx.input;
        oldGl = Gdx.gl;
        oldGl20 = Gdx.gl20;
        Gdx.graphics = mock(Graphics.class);
        Gdx.input = mock(Input.class);
        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = Gdx.gl;
        when(Gdx.graphics.getWidth()).thenReturn(1280);
        when(Gdx.graphics.getHeight()).thenReturn(720);
        when(Gdx.graphics.getBackBufferWidth()).thenReturn(1280);
        when(Gdx.graphics.getBackBufferHeight()).thenReturn(720);
        game = spy(new CoreMain());
        batch = mock(SpriteBatch.class);
        font = mock(BitmapFont.class);
        doReturn(batch).when(game).getBatch();
        doReturn(font).when(game).getFont(anyInt());
        doNothing().when(game).startNewGame();
        doNothing().when(game).showMainMenu();
        shapes = mockConstruction(ShapeRenderer.class);
    }

    @AfterEach
    void cleanup() {
        shapes.close();
        Gdx.graphics = oldGraphics;
        Gdx.input = oldInput;
        Gdx.gl = oldGl;
        Gdx.gl20 = oldGl20;
    }

    @Test
    void victoryScreenDrawsResultAndNavigation() {
        EndScreen screen = new EndScreen(game,true,60f);
        screen.show();
        screen.render(0.016f);
        verify(font).draw(eq(batch),eq("YOU WIN!"),
            anyFloat(),anyFloat(),anyFloat(),anyInt(),eq(false));
        verify(batch,atLeastOnce()).begin();
        verify(batch,atLeastOnce()).end();
        screen.dispose();
        verify(shapes.constructed().get(0)).dispose();
    }

    @Test
    void defeatScreenDrawsTimeout() {
        EndScreen screen = new EndScreen(game,false,0f);
        screen.show();
        screen.render(0.016f);
        verify(font).draw(eq(batch),eq("TIME IS UP!"),
            anyFloat(),anyFloat(),anyFloat(),anyInt(),eq(false));
        screen.dispose();
    }

    @Test
    void restartKeyStartsFreshRound() {
        EndScreen screen = new EndScreen(game,false,0f);
        screen.show();
        when(Gdx.input.isKeyJustPressed(Input.Keys.R))
            .thenReturn(true);
        screen.render(0.016f);
        verify(game).startNewGame();
        screen.dispose();
    }

    @Test
    void enterKeyRestartsRound() {
        EndScreen screen = new EndScreen(game,true,0f);
        screen.show();
        when(Gdx.input.isKeyJustPressed(Input.Keys.ENTER))
            .thenReturn(true);
        screen.render(0.016f);
        verify(game).startNewGame();
        screen.dispose();
    }

    @Test
    void mainMenuKeyNavigatesBack() {
        EndScreen screen = new EndScreen(game,true,0f);
        screen.show();
        when(Gdx.input.isKeyJustPressed(Input.Keys.M))
            .thenReturn(true);
        screen.render(0.016f);
        verify(game).showMainMenu();
        screen.dispose();
    }

    @Test
    void invalidResizeDoesNotBreakScreen() {
        EndScreen screen = new EndScreen(game,true,0f);
        screen.show();
        screen.resize(0,0);
        screen.resize(1920,1080);
        screen.render(0.016f);
        verify(batch,atLeastOnce()).begin();
        screen.dispose();
    }

    @Test
    void difficultyLeaderboardsRemainSeparate() {
        game.setDifficulty(Difficulty.EASY);
        var easy = game.getLeaderboard();
        easy.submit("TestPlayer",100);
        game.setDifficulty(Difficulty.HARD);
        assertTrue(game.getLeaderboard().getEntries().isEmpty());
        assertSame(easy,game.getLeaderboard(Difficulty.EASY));
        assertEquals(100,easy.getEntries().get(0).score());
    }

    @Test
    void nullDifficultyIsRejected() {
        assertThrows(NullPointerException.class,
            () -> game.setDifficulty(null));
    }

    @Test
    void applicationPauseAndResumeReachCurrentScreen() {
        Screen screen = mock(Screen.class);
        game.setScreen(screen);
        game.pause();
        game.resume();
        verify(screen).pause();
        verify(screen).resume();
    }

    @Test
    void applicationInitialisesAndDisposesResources() {

        Gdx.app = org.mockito.Mockito.mock(
                com.badlogic.gdx.Application.class);
        var leaderboardPreferences = org.mockito.Mockito.mock(
                com.badlogic.gdx.Preferences.class,
                org.mockito.Mockito.RETURNS_SELF);
        org.mockito.Mockito.when(
                Gdx.app.getPreferences(
                        org.mockito.ArgumentMatchers.anyString()))
                .thenReturn(leaderboardPreferences);

        Files previousFiles = Gdx.files;
        Audio previousAudio = Gdx.audio;
        Gdx.files = mock(Files.class);
        Gdx.audio = mock(Audio.class);
        when(Gdx.files.internal(anyString()))
            .thenAnswer(i -> new FileHandle((String)i.getArgument(0)));
        Music music = mock(Music.class);
        when(Gdx.audio.newMusic(any())).thenReturn(music);

        try (
            var batches = mockConstruction(SpriteBatch.class);
            var generators = mockConstruction(
                FreeTypeFontGenerator.class,
                (m,c) -> when(m.generateFont(any())).thenReturn(font))
        ) {
            CoreMain app = spy(new CoreMain());
            doNothing().when(app).showMainMenu();
            app.create();
            verify(app).showMainMenu();
            assertSame(font,app.getFont(16));
            assertSame(font,app.getFont(48));
            assertThrows(IllegalArgumentException.class,
                () -> app.getFont(99));
            verify(generators.constructed().get(0)).dispose();
            app.dispose();
            verify(batches.constructed().get(0)).dispose();
            verify(music).dispose();
        } finally {
            Gdx.files = previousFiles;
            Gdx.audio = previousAudio;
        }
    }

    private EndScreen resultScreen() {
        var stats = new uk.ac.york.eng1.goosepatrol.score.RoundStats(
            true,240,9,3,2,5);
        var result = new uk.ac.york.eng1.goosepatrol.score.RoundResult(
            stats,java.util.Set.of(),500,60);
        EndScreen screen = new EndScreen(game,result);
        screen.show();
        return screen;
    }

    private InputProcessor openNickname(EndScreen screen) {
        when(Gdx.input.isKeyJustPressed(Input.Keys.L))
            .thenReturn(true);
        screen.render(0.016f);
        when(Gdx.input.isKeyJustPressed(Input.Keys.L))
            .thenReturn(false);
        var captor = org.mockito.ArgumentCaptor.forClass(
            InputProcessor.class);
        verify(Gdx.input).setInputProcessor(captor.capture());
        return captor.getValue();
    }

    @Test
    void resultDisplaysScoreTimeAndAchievements() {
        EndScreen screen = resultScreen();
        screen.render(0.016f);
        for(String text : java.util.List.of(
            "Score: 500","Time Played: 01:00",
            "Achievements: None")) {
            verify(font).draw(eq(batch),eq(text),
                anyFloat(),anyFloat(),anyFloat(),
                anyInt(),anyBoolean());
        }
        screen.dispose();
    }

    @Test
    void nicknameSubmissionUpdatesSessionLeaderboard() {
        EndScreen screen = resultScreen();
        InputProcessor processor = openNickname(screen);
        for(char c : "TestPlayer".toCharArray())
            processor.keyTyped(c);

        when(Gdx.input.isKeyJustPressed(Input.Keys.ENTER))
            .thenReturn(true);
        screen.render(0.016f);

        var entries = game.getLeaderboard().getEntries();
        assertEquals(1,entries.size());
        assertEquals("TestPlayer",entries.get(0).name());
        assertEquals(500,entries.get(0).score());

        when(Gdx.input.isKeyJustPressed(Input.Keys.ENTER))
            .thenReturn(false);
        when(Gdx.input.isKeyJustPressed(Input.Keys.L))
            .thenReturn(true);
        screen.render(0.016f);
        assertEquals(1,game.getLeaderboard().getEntries().size());
        verify(Gdx.input,times(2))
            .setInputProcessor(any());
        screen.dispose();
    }

    @Test
    void nicknameCancellationDoesNotStoreScore() {
        EndScreen screen = resultScreen();
        InputProcessor previous = mock(InputProcessor.class);
        when(Gdx.input.getInputProcessor()).thenReturn(previous);
        InputProcessor processor = openNickname(screen);
        processor.keyTyped('A');

        when(Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE))
            .thenReturn(true);
        screen.render(0.016f);

        assertTrue(game.getLeaderboard().getEntries().isEmpty());
        verify(Gdx.input).setInputProcessor(previous);
        screen.dispose();
    }

    @Test
    void nicknameInputLimitsLengthAndSupportsBackspace() {
        EndScreen screen = resultScreen();
        InputProcessor processor = openNickname(screen);
        processor.keyTyped((char)8);
        for(int i=0;i<25;i++) processor.keyTyped('A');
        processor.keyTyped((char)8);
        processor.keyTyped('B');
        processor.keyTyped((char)1);

        when(Gdx.input.isKeyJustPressed(Input.Keys.ENTER))
            .thenReturn(true);
        screen.render(0.016f);

        assertEquals("A".repeat(19)+"B",
            game.getLeaderboard().getEntries().get(0).name());
        screen.dispose();
    }

    @Test
    void emptyNicknameDoesNotCreateEntry() {
        EndScreen screen = resultScreen();
        InputProcessor processor = openNickname(screen);
        when(Gdx.input.isKeyJustPressed(Input.Keys.ENTER))
            .thenReturn(true);
        screen.render(0.016f);
        assertTrue(game.getLeaderboard().getEntries().isEmpty());
        screen.hide();
        screen.dispose();
    }

    @Test
    void hidingNicknameDialogRestoresPreviousInput() {
        EndScreen screen = resultScreen();
        InputProcessor previous = mock(InputProcessor.class);
        when(Gdx.input.getInputProcessor()).thenReturn(previous);
        openNickname(screen);
        screen.hide();
        verify(Gdx.input).setInputProcessor(previous);
        assertTrue(game.getLeaderboard().getEntries().isEmpty());
        screen.dispose();
    }
}
