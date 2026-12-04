package uk.ac.york.eng1.goosepatrol.core;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import uk.ac.york.eng1.goosepatrol.score.RoundResult;

/**
 * A2: Displays round results and an optional session-only leaderboard.
 */
public class EndScreen implements Screen {

    private final CoreMain game;
    private final boolean won;
    private final RoundResult roundResult;
    private final String reason;
    private final OrthographicCamera camera =
            new OrthographicCamera();

    private boolean submitted;
    private boolean enteringName;
    private String message = "";

    public EndScreen(CoreMain game, RoundResult result) {
        this(game, result,
                result.stats().won() ? "YOU WIN!" : "TIME IS UP!");
    }

    public EndScreen(CoreMain game, RoundResult result,
                     String reason) {
        this.game = game;
        this.roundResult = result;
        this.won = result.stats().won();
        this.reason = reason;
    }

    public EndScreen(CoreMain game, boolean won,
                     float timeRemaining) {
        this.game = game;
        this.won = won;
        this.roundResult = null;
        this.reason = won ? "YOU WIN!" : "TIME IS UP!";
    }

    @Override
    public void show() {
        uk.ac.york.eng1.goosepatrol.audio.GameAudio.playSound(
                won ? "audio/win.wav" : "audio/lose.wav",
                0.8f);

        resize(Gdx.graphics.getWidth(),
                Gdx.graphics.getHeight());
    }

    private boolean canSubmit() {
        return roundResult != null
                && !submitted
                && game.getLeaderboard()
                    .qualifies(roundResult.score());
    }

    private void requestName() {
        if (!canSubmit() || enteringName) return;

        enteringName = true;

        Gdx.input.getTextInput(new Input.TextInputListener() {
            @Override
            public void input(String text) {
                Gdx.app.postRunnable(() -> {
                    enteringName = false;

                    if (game.getScreen() != EndScreen.this
                            || !canSubmit()) return;

                    try {
                        submitted = game.getLeaderboard()
                                .submit(text, roundResult.score());

                        message = submitted
                                ? "Score submitted!"
                                : "Score did not qualify.";
                    } catch (IllegalArgumentException ex) {
                        message = ex.getMessage();
                    }
                });
            }

            @Override
            public void canceled() {
                Gdx.app.postRunnable(() ->
                        enteringName = false);
            }
        }, "Leaderboard nickname", "",
                "Nickname only, maximum 20 characters");
    }

    @Override
    public void render(float delta) {
        uk.ac.york.eng1.goosepatrol.ui.FullscreenToggle.update();

        if (!enteringName &&
                Gdx.input.isKeyJustPressed(Input.Keys.M)) {
            game.showMainMenu();
            return;
        }

        if (!enteringName) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.L)) {
                requestName();
            }

            if (!enteringName &&
                    (Gdx.input.isKeyJustPressed(Input.Keys.R)
                    || Gdx.input.isKeyJustPressed(Input.Keys.ENTER))) {
                game.startNewGame();
                return;
            }
        }

        draw();

        uk.ac.york.eng1.goosepatrol.ui.ScreenshotCapture.update();
    }

    private void draw() {
        ScreenUtils.clear(0.10f, 0.14f, 0.17f, 1f);

        SpriteBatch batch = game.getBatch();
        batch.setProjectionMatrix(camera.combined);

        float w = camera.viewportWidth;
        float h = camera.viewportHeight;

        batch.begin();

        game.getFont(48).setColor(
                won ? Color.GREEN : Color.SALMON);

        game.getFont(48).draw(batch, reason,
                0, h * 0.94f, w, Align.center, false);

        game.getFont(48).setColor(Color.WHITE);

        if (roundResult != null) {
            game.getFont(32).draw(batch,
                    "Score: " + roundResult.score(),
                    0, h * 0.81f, w, Align.center, false);

            String achievements =
                    roundResult.achievements().isEmpty()
                    ? "None"
                    : roundResult.achievements().toString()
                        .replace("_", " ");

            game.getFont(16).draw(batch,
                    "Achievements: " + achievements,
                    20, h * 0.72f, w - 40,
                    Align.center, true);
        }

        game.getFont(24).setColor(Color.GOLD);

        game.getFont(24).draw(batch,
                game.getDifficulty().name() + " - TOP 5",
                0, h * 0.61f, w, Align.center, false);

        game.getFont(24).setColor(Color.WHITE);

        var entries = game.getLeaderboard().getEntries();

        for (int i = 0; i < 5; i++) {
            float y = h * (0.53f - i * 0.055f);

            String row = i < entries.size()
                    ? (i + 1) + ".  "
                        + entries.get(i).name()
                        + "     " + entries.get(i).score()
                    : (i + 1) + ".  ---";

            game.getFont(16).draw(batch, row,
                    0, y, w, Align.center, false);
        }

        String action = canSubmit()
                ? "Press L to submit your score"
                : submitted ? "Score submitted"
                : "No qualifying score to submit";

        game.getFont(16).draw(batch, action,
                0, h * 0.21f, w, Align.center, false);

        game.getFont(16).draw(batch, message,
                0, h * 0.16f, w, Align.center, false);

        game.getFont(16).draw(batch,
                "Use a nickname. Scores are kept for this session only.",
                10, h * 0.11f, w - 20, Align.center, true);

        game.getFont(16).draw(batch,
                "R / ENTER: Play again    M: Main menu",
                0, h * 0.055f, w, Align.center, false);

        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        if (width <= 0 || height <= 0) return;

        float scale = Math.min(
                width / 960f, height / 640f);

        camera.setToOrtho(false,
                width / scale, height / scale);

        camera.update();
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() {}
}
