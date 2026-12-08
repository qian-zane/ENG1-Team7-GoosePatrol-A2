package uk.ac.york.eng1.goosepatrol.core;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import org.junit.jupiter.api.*;
import org.mockito.MockedConstruction;
import uk.ac.york.eng1.goosepatrol.audio.GameAudio;
import uk.ac.york.eng1.goosepatrol.ui.PauseMenu;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MenuInteractionTest {

    static {
        com.badlogic.gdx.utils.GdxNativesLoader.load();
    }

    private Input oldInput;
    private Graphics oldGraphics;
    private GL20 oldGl, oldGl20;
    private Application oldApp;
    private Input input;
    private CoreMain game;
    private GameAudio audio;
    private MockedConstruction<ShapeRenderer> shapes;
    private MockedConstruction<Pixmap> pixmaps;
    private MockedConstruction<Texture> textures;

    @BeforeEach
    void setup() {
        oldInput = Gdx.input;
        oldGraphics = Gdx.graphics;
        oldGl = Gdx.gl;
        oldGl20 = Gdx.gl20;
        oldApp = Gdx.app;

        input = mock(Input.class);
        Gdx.input = input;
        Gdx.graphics = mock(Graphics.class);
        when(Gdx.graphics.getWidth()).thenReturn(1280);
        when(Gdx.graphics.getHeight()).thenReturn(720);
        Gdx.gl = mock(GL20.class);
        Gdx.gl20 = Gdx.gl;
        Gdx.app = mock(Application.class);

        shapes = mockConstruction(ShapeRenderer.class);
        pixmaps = mockConstruction(Pixmap.class);
        textures = mockConstruction(Texture.class);

        game = mock(CoreMain.class);
        audio = new GameAudio();
        when(game.getAudio()).thenReturn(audio);
        when(game.getDifficulty()).thenReturn(Difficulty.NORMAL);
        when(game.getBatch()).thenReturn(mock(SpriteBatch.class));
        when(game.getFont(anyInt())).thenReturn(mock(BitmapFont.class));

        for (Difficulty d : Difficulty.values()) {
            when(game.getLeaderboard(d)).thenReturn(
                new uk.ac.york.eng1.goosepatrol.leaderboard.Leaderboard());
        }
    }

    @AfterEach
    void cleanup() {
        textures.close();
        pixmaps.close();
        shapes.close();
        Gdx.input = oldInput;
        Gdx.graphics = oldGraphics;
        Gdx.gl = oldGl;
        Gdx.gl20 = oldGl20;
        Gdx.app = oldApp;
    }

    private void press(int key) {
        reset(input);
        when(input.isKeyJustPressed(key)).thenReturn(true);
    }

    private void step(MainMenuScreen menu, int key) {
        press(key);
        menu.render(0f);
    }

    private MainMenuScreen main() {
        MainMenuScreen menu = new MainMenuScreen(game);
        menu.show();
        return menu;
    }

    @Test
    void mainMenuStartsEasyRound() {
        var menu = main();
        step(menu, Input.Keys.ENTER);
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        verify(game, never()).startNewGame();
        verify(game, never()).startTutorial();
        step(menu, Input.Keys.ENTER);
        verify(game).setDifficulty(Difficulty.EASY);
        verify(game).startNewGame();
        menu.dispose();
    }

    @Test
    void playOpensTutorialChoiceWithoutStartingRound() {
        var menu = main();
        step(menu, Input.Keys.ENTER);
        verify(game, never()).startTutorial();
        verify(game, never()).startNewGame();
        verify(game, never()).setDifficulty(any(Difficulty.class));
        menu.dispose();
    }

    @Test
    void playCanStartInteractiveTutorial() {
        var menu = main();
        step(menu, Input.Keys.ENTER);
        step(menu, Input.Keys.ENTER);
        verify(game).startTutorial();
        verify(game, never()).startNewGame();
        menu.dispose();
    }

    @Test
    void tutorialChoiceEscapeReturnsToMainMenu() {
        var menu = main();
        step(menu, Input.Keys.ENTER);
        step(menu, Input.Keys.ESCAPE);
        step(menu, Input.Keys.UP);
        step(menu, Input.Keys.ENTER);
        verify(Gdx.app).exit();
        verify(game, never()).startTutorial();
        verify(game, never()).startNewGame();
        menu.dispose();
    }

    @Test
    void helpCanReplayInteractiveTutorial() {
        var menu = main();
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        step(menu, Input.Keys.ENTER);
        verify(game).startTutorial();
        verify(game, never()).startNewGame();
        menu.dispose();
    }

    @Test
    void difficultyMenuSelectsHard() {
        var menu = new MainMenuScreen(game, true);
        menu.show();
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        verify(game).setDifficulty(Difficulty.HARD);
        verify(game).startNewGame();
        menu.dispose();
    }

    @Test
    void mainMenuExitWrapsSelection() {
        var menu = main();
        step(menu, Input.Keys.UP);
        step(menu, Input.Keys.ENTER);
        verify(Gdx.app).exit();
        verify(game, never()).startNewGame();
        menu.dispose();
    }

    @Test
    void mainMenuHelpReturnsWithoutStartingGame() {
        var menu = main();
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        verify(game, never()).startTutorial();
        verify(game, never()).startNewGame();
        menu.dispose();
    }

    @Test
    void mainMenuSettingsAdjustMusicAndMute() {
        var menu = main();
        for (int i = 0; i < 3; i++)
            step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        float before = audio.getSettings().getMusicVolume();
        step(menu, Input.Keys.ENTER);
        assertNotEquals(before, audio.getSettings().getMusicVolume());
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        assertTrue(audio.getSettings().isMuted());
        step(menu, Input.Keys.ESCAPE);
        verify(game, never()).startNewGame();
        menu.dispose();
    }

    @Test
    void leaderboardCyclesDifficulty() {
        var menu = main();
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        verify(game).getLeaderboard(Difficulty.NORMAL);
        step(menu, Input.Keys.ENTER);
        verify(game).getLeaderboard(Difficulty.HARD);
        step(menu, Input.Keys.ENTER);
        verify(game).getLeaderboard(Difficulty.EASY);
        menu.dispose();
    }

    private PauseMenu.Action step(PauseMenu menu, int key) {
        press(key);
        return menu.update(game);
    }

    @Test
    void pauseMenuResumesWithKeyboard() {
        var menu = new PauseMenu();
        assertEquals(PauseMenu.Action.RESUME,
            step(menu, Input.Keys.SPACE));
        assertEquals(PauseMenu.Action.RESUME,
            step(menu, Input.Keys.ESCAPE));
        menu.dispose();
    }

    @Test
    void restartRequiresExplicitConfirmation() {
        var menu = new PauseMenu();
        step(menu, Input.Keys.DOWN);
        assertEquals(PauseMenu.Action.NONE,
            step(menu, Input.Keys.ENTER));
        step(menu, Input.Keys.UP);
        assertEquals(PauseMenu.Action.RESTART,
            step(menu, Input.Keys.ENTER));
        menu.dispose();
    }

    @Test
    void restartConfirmationDefaultsToCancel() {
        var menu = new PauseMenu();
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        assertEquals(PauseMenu.Action.NONE,
            step(menu, Input.Keys.ENTER));
        assertEquals(PauseMenu.Action.RESUME,
            step(menu, Input.Keys.ENTER));
        menu.dispose();
    }

    @Test
    void pauseHelpAndAudioPages() {
        var menu = new PauseMenu();
        for (int i = 0; i < 3; i++)
            step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        menu.draw(game, game.getBatch(), true);
        step(menu, Input.Keys.ESCAPE);

        for (int i = 0; i < 4; i++)
            step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);

        float before = audio.getSettings().getMusicVolume();
        step(menu, Input.Keys.RIGHT);
        assertEquals(before + 0.05f,
            audio.getSettings().getMusicVolume(), 0.001f);

        for (int i = 0; i < 3; i++)
            step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        assertTrue(audio.getSettings().isMuted());

        menu.draw(game, game.getBatch(), true);
        step(menu, Input.Keys.ESCAPE);
        menu.draw(game, game.getBatch(), false);
        menu.dispose();
    }


    private PauseMenu openPauseAudio() {
        var menu = new PauseMenu();
        for (int i = 0; i < 4; i++)
            step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        return menu;
    }

    @Test
    void pauseAudioKeyboardAdjustsSoundVolume() {
        var menu = openPauseAudio();
        step(menu, Input.Keys.S);
        float before = audio.getSettings().getSoundVolume();
        step(menu, Input.Keys.A);
        assertEquals(Math.max(0f, before - 0.05f),
            audio.getSettings().getSoundVolume(), 0.001f);
        step(menu, Input.Keys.D);
        assertEquals(before,
            audio.getSettings().getSoundVolume(), 0.001f);
        menu.dispose();
    }

    @Test
    void pauseAudioCanPreviewAndReturn() {
        var menu = openPauseAudio();
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.DOWN);
        assertEquals(PauseMenu.Action.NONE,
            step(menu, Input.Keys.ENTER));
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        assertEquals(PauseMenu.Action.RESUME,
            step(menu, Input.Keys.ENTER));
        menu.dispose();
    }

    @Test
    void pauseAudioSelectionWrapsToBack() {
        var menu = openPauseAudio();
        step(menu, Input.Keys.W);
        step(menu, Input.Keys.ENTER);
        assertEquals(PauseMenu.Action.RESUME,
            step(menu, Input.Keys.SPACE));
        menu.dispose();
    }

    @Test
    void pauseHelpEnterReturnsToMainPage() {
        var menu = new PauseMenu();
        for (int i = 0; i < 3; i++)
            step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        step(menu, Input.Keys.ENTER);
        assertEquals(PauseMenu.Action.RESUME,
            step(menu, Input.Keys.ENTER));
        menu.dispose();
    }

    @Test
    void pauseConfirmationCanBeCancelledWithEscape() {
        var menu = new PauseMenu();
        step(menu, Input.Keys.DOWN);
        step(menu, Input.Keys.ENTER);
        menu.draw(game, game.getBatch(), true);
        assertEquals(PauseMenu.Action.NONE,
            step(menu, Input.Keys.ESCAPE));
        assertEquals(PauseMenu.Action.RESUME,
            step(menu, Input.Keys.ENTER));
        menu.dispose();
    }

    @Test
    void pauseAudioMouseAdjustsMusicAndSound() {
        var menu = openPauseAudio();
        float w = uk.ac.york.eng1.goosepatrol.ui.UiScale.width();
        float h = uk.ac.york.eng1.goosepatrol.ui.UiScale.height();
        float scale = Math.min(1f, h / 560f);
        float width = Math.min(380f, w - 40f);
        float left = (w - width) / 2f;

        for (int i = 0; i < 2; i++) {
            reset(input);
            int x = Math.round((left + width * 0.25f) * 1280f / w);
            float y = h / 2f + (70f - i * 100f) * scale;
            int sy = Math.round((h - y) * 720f / h);
            when(input.getX()).thenReturn(x);
            when(input.getY()).thenReturn(sy);
            when(input.isButtonJustPressed(Input.Buttons.LEFT))
                .thenReturn(true);
            when(input.isButtonPressed(Input.Buttons.LEFT))
                .thenReturn(true);

            menu.update(game);

            float value = i == 0
                ? audio.getSettings().getMusicVolume()
                : audio.getSettings().getSoundVolume();

            assertEquals(0.25f, value, 0.01f);

            reset(input);
            menu.update(game);
        }
        menu.dispose();
    }



    @Test
    void difficultyMenuSelectsHardWithWasd() {
        var menu = new MainMenuScreen(game, true);
        menu.show();
        step(menu, Input.Keys.S);
        step(menu, Input.Keys.S);
        step(menu, Input.Keys.ENTER);
        verify(game).setDifficulty(Difficulty.HARD);
        verify(game).startNewGame();
        menu.dispose();
    }
}
