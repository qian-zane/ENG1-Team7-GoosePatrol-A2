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
 * A2: Displays round results and an optional persistent local leaderboard.
 */
public class EndScreen implements Screen {

    private final CoreMain game;
    private final boolean won;
    private final RoundResult roundResult;
    private final String reason;
    private final OrthographicCamera camera =
            new OrthographicCamera();

    private boolean submitted;

    private final com.badlogic.gdx.graphics.glutils.ShapeRenderer buttons =
            new com.badlogic.gdx.graphics.glutils.ShapeRenderer();

    private com.badlogic.gdx.math.Rectangle buttonBounds(int index) {
        float w = camera.viewportWidth;
        float h = camera.viewportHeight;
        float bw = Math.min(220f, (w - 60f) / 3f);
        return new com.badlogic.gdx.math.Rectangle(
                (w - bw * 3 - 24f) / 2f + index * (bw + 12f),
                h * 0.025f, bw, 34f);
    }

    private int hoveredButton() {
        var mouse = camera.unproject(new com.badlogic.gdx.math.Vector3(
                Gdx.input.getX(), Gdx.input.getY(), 0));
        for (int i = 0; i < 3; i++) {
            if (buttonBounds(i).contains(mouse.x, mouse.y)) return i;
        }
        return -1;
    }
    private boolean enteringName;
    private String nickname = "";
    private com.badlogic.gdx.InputProcessor previousInput;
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

    private void closeNameInput() {
        enteringName = false;
        Gdx.input.setInputProcessor(previousInput);
        previousInput = null;
    }

    private void submitNickname() {
        try {
            submitted = game.getLeaderboard()
                    .submit(nickname.strip(), roundResult.score());

            message = submitted
                    ? "Score submitted!"
                    : "Score did not qualify.";

            closeNameInput();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            message = ex.getMessage();
        }
    }

    private void requestName() {
        if (!canSubmit() || enteringName) return;

        enteringName = true;
        nickname = "";
        message = "";
        previousInput = Gdx.input.getInputProcessor();

        Gdx.input.setInputProcessor(
                new com.badlogic.gdx.InputAdapter() {
            @Override
            public boolean keyTyped(char c) {
                if (c == 8) {
                    if (!nickname.isEmpty()) {
                        nickname = nickname.substring(
                                0, nickname.length() - 1);
                    }
                } else if (c >= 32 && c <= 126
                        && nickname.length() < 20) {
                    nickname += c;
                }
                return true;
            }
        });
    }

    @Override
    public void render(float delta) {
        if (enteringName) {
            if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
                closeNameInput();
            } else if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                submitNickname();
            }
            draw();
            return;
        }

        uk.ac.york.eng1.goosepatrol.ui.FullscreenToggle.update();

        if (!enteringName &&
                Gdx.input.isKeyJustPressed(Input.Keys.M)) {
            game.showMainMenu();
            return;
        }

        if (!enteringName &&
                Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
            switch (hoveredButton()) {
                case 0 -> requestName();
                case 1 -> {
                    game.startNewGame();
                    return;
                }
                case 2 -> {
                    game.showMainMenu();
                    return;
                }
                default -> {}
            }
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

        buttons.setProjectionMatrix(camera.combined);
        buttons.begin(
                com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType.Filled);
        for (int i = 0; i < 3; i++) {
            var r = buttonBounds(i);
            buttons.setColor(i == 0 && !canSubmit()
                    ? Color.DARK_GRAY
                    : i == hoveredButton() ? Color.GOLD
                    : new Color(0.18f, 0.35f, 0.28f, 1f));
            buttons.rect(r.x, r.y, r.width, r.height);
        }
        buttons.end();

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

            game.getFont(16).draw(batch,
                    "Time Played: " + roundResult.formattedPlayTime(),
                    0, h * 0.745f, w, Align.center, false);

            var stats = roundResult.stats();

            game.getFont(16).draw(batch,
                    "Geese fed: " + stats.geeseSatisfied()
                    + "   |   Waves: " + stats.wavesCompleted()
                    + "/" + game.getDifficulty().totalWaves(),
                    10, h * 0.695f, w - 20,
                    Align.center, true);

            game.getFont(16).draw(batch,
                    "Items used: " + stats.itemsUsed()
                    + "   |   Events: " + stats.eventsTriggered()
                    + "   |   Time left: " + stats.remainingSeconds() + "s",
                    10, h * 0.655f, w - 20,
                    Align.center, true);

            String achievements =
                    roundResult.achievements().isEmpty()
                    ? "None"
                    : roundResult.achievements().toString()
                        .replace("_", " ");

            game.getFont(16).draw(batch,
                    "Achievements: " + achievements,
                    20, h * 0.615f, w - 40,
                    Align.center, true);
        }

        game.getFont(24).setColor(Color.GOLD);

        game.getFont(24).draw(batch,
                game.getDifficulty().name() + " - TOP 5",
                0, h * 0.55f, w, Align.center, false);

        game.getFont(24).setColor(Color.WHITE);

        var entries = game.getLeaderboard().getEntries();

        for (int i = 0; i < 5; i++) {
            float y = h * (0.49f - i * 0.05f);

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
                0, h * 0.22f, w, Align.center, false);

        game.getFont(16).draw(batch, message,
                0, h * 0.16f, w, Align.center, false);

        game.getFont(16).draw(batch,
                "Use a nickname. Scores are saved locally on this device.",
                10, h * 0.125f, w - 20, Align.center, true);



        String[] labels = {"Submit [L]", "Play again [R]", "Main menu [M]"};
        for (int i = 0; i < 3; i++) {
            var r = buttonBounds(i);
            game.getFont(16).setColor(
                    i == hoveredButton() && (i != 0 || canSubmit())
                    ? Color.BLACK : Color.WHITE);
            game.getFont(16).draw(batch, labels[i],
                    r.x, r.y + 24f, r.width, Align.center, false);
        }
        game.getFont(16).setColor(Color.WHITE);

        batch.end();

        if (enteringName) {
            drawNicknameDialog(batch, w, h);
        }
    }

    private void drawNicknameDialog(
            SpriteBatch batch, float w, float h) {

        float panelWidth = Math.min(560f, w - 40f);
        float x = (w - panelWidth) / 2f;
        float y = h / 2f - 120f;

        buttons.setProjectionMatrix(camera.combined);
        buttons.begin(
                com.badlogic.gdx.graphics.glutils.ShapeRenderer.ShapeType.Filled);

        buttons.setColor(0.04f, 0.07f, 0.06f, 1f);
        buttons.rect(x, y, panelWidth, 240f);

        buttons.setColor(Color.GOLD);
        buttons.rect(x + 25, y + 98, panelWidth - 50, 48);

        buttons.setColor(0.12f, 0.19f, 0.16f, 1f);
        buttons.rect(x + 27, y + 100, panelWidth - 54, 44);

        buttons.end();

        batch.begin();

        game.getFont(24).setColor(Color.GOLD);
        game.getFont(24).draw(batch, "ENTER YOUR NICKNAME",
                x, y + 213, panelWidth, Align.center, false);
        game.getFont(24).setColor(Color.WHITE);

        game.getFont(16).draw(batch,
                "Maximum 20 characters",
                x, y + 176, panelWidth, Align.center, false);

        game.getFont(24).draw(batch, nickname + "|",
                x + 35, y + 134);

        game.getFont(16).draw(batch,
                "ENTER: Submit    ESC: Cancel",
                x, y + 73, panelWidth, Align.center, false);

        game.getFont(16).setColor(Color.SALMON);
        game.getFont(16).draw(batch, message,
                x + 10, y + 38, panelWidth - 20,
                Align.center, true);
        game.getFont(16).setColor(Color.WHITE);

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
    @Override public void hide() {
        if (enteringName) closeNameInput();
    }
    @Override public void dispose() { buttons.dispose(); }
}
