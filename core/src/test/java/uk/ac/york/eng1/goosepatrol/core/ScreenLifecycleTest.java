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
}
