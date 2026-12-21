package uk.ac.york.eng1.goosepatrol.core;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator.FreeTypeFontParameter;

import java.util.HashMap;
import uk.ac.york.eng1.goosepatrol.leaderboard.Leaderboard;
import uk.ac.york.eng1.goosepatrol.score.RoundResult;
import java.util.Map;

/**
 * Application-level class: owns shared resources and switches screens.
 */
public class CoreMain extends Game {


    private Difficulty difficulty = Difficulty.NORMAL;

    /**
     * Returns the currently selected gameplay difficulty.
     *
     * @return current difficulty
     */
    public Difficulty getDifficulty() {
        return difficulty;
    }

    /**
     * Updates the difficulty selected for gameplay.
     *
     * @param difficulty selected difficulty
     */
    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = java.util.Objects.requireNonNull(difficulty);
    }

    private final uk.ac.york.eng1.goosepatrol.audio.GameAudio audio =
            new uk.ac.york.eng1.goosepatrol.audio.GameAudio();

    public uk.ac.york.eng1.goosepatrol.audio.GameAudio getAudio() {
        return audio;
    }

    private SpriteBatch batch;

    // A2: rankings restored from local storage at startup.
    private uk.ac.york.eng1.goosepatrol.leaderboard
            .DifficultyLeaderboards leaderboards =
            new uk.ac.york.eng1.goosepatrol.leaderboard
                    .DifficultyLeaderboards();

    public Leaderboard getLeaderboard() {
        return leaderboards.get(difficulty);
    }
    private final Map<Integer, BitmapFont> fonts = new HashMap<>();

    private BitmapFont createFont(FreeTypeFontGenerator generator, int size) {
        FreeTypeFontParameter parameter = new FreeTypeFontParameter();
        parameter.size = size;
        parameter.minFilter = com.badlogic.gdx.graphics.Texture.TextureFilter.Nearest;
        parameter.magFilter = com.badlogic.gdx.graphics.Texture.TextureFilter.Nearest;
        BitmapFont font = generator.generateFont(parameter);
        font.setUseIntegerPositions(true);
        return font;
    }

    /**
     * Creates the shared resources, then starts the first round.
     */
    @Override
    public void create() {
        //Generates the base sprite batch
        this.batch = new SpriteBatch();
        //Generator for fonts
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("font/font.ttf"));
        //Fonts stored in hashmap with keys 16, 24, 32, 48 corresponding to font sizes
        fonts.put(16, createFont(generator, 16));
        fonts.put(24, createFont(generator, 24));
        fonts.put(32, createFont(generator, 32));
        fonts.put(48, createFont(generator, 48));
        generator.dispose();

        var preferences = Gdx.app.getPreferences(
                uk.ac.york.eng1.goosepatrol.leaderboard
                        .LeaderboardStorage.STORE_NAME);

        if (preferences != null) {
            leaderboards =
                    new uk.ac.york.eng1.goosepatrol.leaderboard
                            .DifficultyLeaderboards(
                            new uk.ac.york.eng1.goosepatrol.leaderboard
                                    .LeaderboardStorage(preferences));
        }

        audio.initialise();
        showMainMenu();
    }

    @Override
    public void pause() {
        audio.pause();
        super.pause();
    }

    @Override
    public void resume() {
        super.resume();
        audio.resume();
    }

    // NOTE: no render() override. Game.render() calls the current screen's render(delta).

    /**
     * Releases shared resources.
     */
    @Override
    public void dispose() {
        audio.dispose();
        if (getScreen() != null) {
            getScreen().dispose();
        }
        //Disposes of the sprite batch
        this.batch.dispose();
        //Disposes of each font iteratively (O(n))
        for (BitmapFont font : this.fonts.values()) {
            font.dispose();
        }

    }

    /** Starts a fresh round (also used for restart). Round begins PAUSED. */
    public Leaderboard getLeaderboard(Difficulty difficulty) {
        return leaderboards.get(difficulty);
    }

    /**
     * Opens the difficulty selection screen.
     */
    public void showDifficultyMenu() {
        switchScreen(new MainMenuScreen(this, true));
    }

    /**
     * Transitions to the main menu.
     */
    public void showMainMenu() {
        switchScreen(new MainMenuScreen(this));
    }

    /**
     * Starts the introductory training round.
     */
    public void startTutorial() {
        switchScreen(new GameScreen(this, true));
    }

    /**
     * Starts a new gameplay round.
     */
    public void startNewGame() {
        //Calls switchScreen method to the starting (pause) screen
        switchScreen(new GameScreen(this));
    }

    /** Called by GameScreen when the round ends. */
    // A2: Pass the completed result to the end screen.
    public void showEndScreen(RoundResult result, String reason) {
        switchScreen(new EndScreen(this, result, reason));
    }

    public void showEndScreen(RoundResult result) {
        switchScreen(new EndScreen(this, result));
    }

    public void showEndScreen(boolean won, float timeRemaining) {
        //Creates an instance of EndScreen and switches the screen to it
        EndScreen endScreen = new EndScreen(this, won, timeRemaining);
        switchScreen(endScreen);
    }

    /** Sets the new screen and disposes the old one. */
    private void switchScreen(com.badlogic.gdx.Screen next) {
        /* Sets the current screen to a local variable
        before switching to the new screen and disposing
        the old one */
        com.badlogic.gdx.Screen currentScreen = getScreen();
        setScreen(next);
        if (currentScreen != null) {
            currentScreen.dispose();
        }
    }

    /**
     * Get method for sprite batch
     * @return Sprite Batch (this.batch)
     */
    public SpriteBatch getBatch() { return this.batch; }

    public BitmapFont getFont(int size) {
        BitmapFont font = this.fonts.get(size);
        if (font == null) {
            throw new IllegalArgumentException("This font size does not exist in the project\n16, 24, 32, 48 only");
        } else {
            return font;
        }
    }

}
