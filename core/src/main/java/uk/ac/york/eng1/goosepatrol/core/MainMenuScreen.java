package uk.ac.york.eng1.goosepatrol.core;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import uk.ac.york.eng1.goosepatrol.ui.FullscreenToggle;
import uk.ac.york.eng1.goosepatrol.ui.ScreenshotCapture;

/** A2: Main menu, difficulty selection, help and rankings. */
public final class MainMenuScreen extends ScreenAdapter {

    private enum Page {
        WELCOME, MAIN, DIFFICULTY, LEADERBOARD, HELP, SETTINGS
    }

    private final CoreMain game;
    private final OrthographicCamera camera =
            new OrthographicCamera();
    private final ShapeRenderer shapes = new ShapeRenderer();

    private Page page = Page.MAIN;
    private int selected;
    private static final String ONBOARDING_STORE =
            "goose-patrol-onboarding-v1";

    private boolean firstVisit() {
        var prefs = Gdx.app.getPreferences(ONBOARDING_STORE);
        return prefs != null
                && !prefs.getBoolean("welcomeSeen", false);
    }

    private void acknowledgeWelcome() {
        var prefs = Gdx.app.getPreferences(ONBOARDING_STORE);
        if (prefs != null) {
            prefs.putBoolean("welcomeSeen", true);
            prefs.flush();
        }
    }
    private int rankingDifficulty = 1;

    private float width;
    private float height;

    public MainMenuScreen(CoreMain game) {
        this.game = game;
    }

    @Override
    public void show() {
        resize(Gdx.graphics.getWidth(),
                Gdx.graphics.getHeight());
    }

    public MainMenuScreen(CoreMain game, boolean chooseDifficulty) {
        this(game);
        if (chooseDifficulty) {
            open(Page.DIFFICULTY);
        }
    }

    private String[] options() {
        return switch (page) {
            case WELCOME -> new String[] {
                "Start Tutorial", "Skip Tutorial"
            };
            case MAIN -> new String[] {
                "Play", "Leaderboard",
                "How to Play", "Settings", "Exit"
            };
            case DIFFICULTY -> new String[] {
                "Easy", "Normal", "Hard", "Back"
            };
            case LEADERBOARD -> new String[] {
                "Change difficulty", "Back"
            };
            case HELP -> new String[] {"Interactive Tutorial", "Back"};
            case SETTINGS -> new String[] {
                "Music: " + Math.round(game.getAudio()
                        .getSettings().getMusicVolume() * 100) + "%",
                "Sound effects: " + Math.round(game.getAudio()
                        .getSettings().getSoundVolume() * 100) + "%",
                game.getAudio().getSettings().isMuted()
                        ? "Unmute audio" : "Mute audio",
                "Toggle fullscreen", "Back"
            };
        };
    }

    private void open(Page next) {
        page = next;
        selected = 0;
    }

    private float buttonWidth() {
        return Math.min(420f, width - 40f);
    }

    private float buttonY(int index) {
        float top = switch (page) {
            case WELCOME -> height * 0.43f;
            case MAIN, DIFFICULTY, SETTINGS -> height * 0.65f;
            case LEADERBOARD, HELP -> height * 0.23f;
        };
        return top - index * 54f;
    }

    private int hovered() {
        Vector3 mouse = camera.unproject(new Vector3(
                Gdx.input.getX(), Gdx.input.getY(), 0));

        float left = (width - buttonWidth()) / 2f;

        for (int i = 0; i < options().length; i++) {
            float y = buttonY(i);
            if (mouse.x >= left &&
                    mouse.x <= left + buttonWidth() &&
                    mouse.y >= y &&
                    mouse.y <= y + 44f) {
                return i;
            }
        }
        return -1;
    }

    private float nextVolume(float current) {
        return ((Math.round(current * 10f) + 1) % 11) / 10f;
    }

    private boolean activate() {
        switch (page) {
            case WELCOME -> {
                if (selected == 0) {
                    game.startTutorial();
                    return true;
                }
                open(Page.DIFFICULTY);
            }
            case MAIN -> {
                switch (selected) {
                    case 0 -> open(Page.WELCOME);
                    case 1 -> open(Page.LEADERBOARD);
                    case 2 -> open(Page.HELP);
                    case 3 -> open(Page.SETTINGS);
                    case 4 -> {
                        Gdx.app.exit();
                        return true;
                    }
                }
            }
            case DIFFICULTY -> {
                if (selected == 3) {
                    open(Page.MAIN);
                } else {
                    game.setDifficulty(
                            Difficulty.values()[selected]);
                    game.startNewGame();
                    return true;
                }
            }
            case LEADERBOARD -> {
                if (selected == 0) {
                    rankingDifficulty =
                            (rankingDifficulty + 1) % 3;
                } else {
                    open(Page.MAIN);
                }
            }
            case HELP -> {
                if (selected == 0) {
                    game.startTutorial();
                    return true;
                }
                open(Page.MAIN);
            }
            case SETTINGS -> {
                var audio = game.getAudio();
                var settings = audio.getSettings();

                switch (selected) {
                    case 0 -> settings.setMusicVolume(
                            nextVolume(settings.getMusicVolume()));
                    case 1 -> settings.setSoundVolume(
                            nextVolume(settings.getSoundVolume()));
                    case 2 -> settings.toggleMute();
                    case 3 -> FullscreenToggle.toggle();
                    case 4 -> open(Page.MAIN);
                }

                audio.refresh();
            }
        }
        return false;
    }

    @Override
    public void render(float delta) {
        FullscreenToggle.update();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            open(Page.MAIN);
        }

        int count = options().length;

        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)
                || Gdx.input.isKeyJustPressed(Input.Keys.S)) {
            selected = (selected + 1) % count;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)
                || Gdx.input.isKeyJustPressed(Input.Keys.W)) {
            selected = (selected + count - 1) % count;
        }

        int hover = hovered();

        boolean clicked = hover >= 0 &&
                Gdx.input.isButtonJustPressed(
                        Input.Buttons.LEFT);

        if (clicked) selected = hover;

        if (clicked ||
                Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            if (activate()) return;
        }

        draw();
        ScreenshotCapture.update();
    }

    private void text(SpriteBatch batch, int size,
                      String value, float y, Color color) {

        var font = game.getFont(size);
        font.setColor(color);
        font.draw(batch, value, 20f, y,
                width - 40f, Align.center, true);
        font.setColor(Color.WHITE);
    }

    private void draw() {
        ScreenUtils.clear(0.06f, 0.13f, 0.12f, 1f);

        shapes.setProjectionMatrix(camera.combined);
        shapes.begin(ShapeRenderer.ShapeType.Filled);

        shapes.setColor(0.10f, 0.22f, 0.18f, 1f);
        shapes.rect(0, height * 0.76f,
                width, height * 0.24f);

        float left = (width - buttonWidth()) / 2f;

        for (int i = 0; i < options().length; i++) {
            float y = buttonY(i);

            shapes.setColor(i == selected
                    ? Color.GOLD
                    : new Color(0.22f, 0.35f, 0.29f, 1f));

            shapes.rect(left, y, buttonWidth(), 44f);

            shapes.setColor(i == selected
                    ? new Color(0.25f, 0.34f, 0.20f, 1f)
                    : new Color(0.12f, 0.23f, 0.19f, 1f));

            shapes.rect(left + 2, y + 2,
                    buttonWidth() - 4, 40f);
        }

        shapes.end();

        SpriteBatch batch = game.getBatch();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();

        text(batch, 48, "GOOSE PATROL",
                height * 0.94f, Color.GOLD);

        String subtitle = switch (page) {
            case WELCOME -> "Ready to Play?";
            case MAIN -> "University of York";
            case DIFFICULTY -> "Choose your challenge";
            case LEADERBOARD -> "Local leaderboard";
            case HELP -> "How to play";
            case SETTINGS -> "Settings";
        };

        text(batch, 24, subtitle,
                height * 0.84f, Color.WHITE);

        String[] labels = options();

        for (int i = 0; i < labels.length; i++) {
            text(batch, 24, labels[i],
                    buttonY(i) + 34f,
                    i == selected ? Color.GOLD : Color.WHITE);
        }

        if (page == Page.WELCOME) {
            text(batch, 24, "Choose how to begin.",
                    height * 0.70f, Color.GOLD);
            text(batch, 16,
                    "Learn the controls or start your patrol.",
                    height * 0.63f, Color.WHITE);
            text(batch, 16,
                    "Practice at your own pace. No time limit.",
                    height * 0.58f, Color.LIGHT_GRAY);
            text(batch, 16,
                    "You can replay the tutorial from How to Play.",
                    height * 0.20f, Color.LIGHT_GRAY);
        }

        if (page == Page.LEADERBOARD) {
            Difficulty difficulty =
                    Difficulty.values()[rankingDifficulty];

            text(batch, 24, difficulty.name(),
                    height * 0.72f, Color.GOLD);

            var entries = game.getLeaderboard(difficulty)
                    .getEntries();

            for (int i = 0; i < 5; i++) {
                String row = i < entries.size()
                        ? (i + 1) + ". "
                            + entries.get(i).name()
                            + "     " + entries.get(i).score()
                        : (i + 1) + ". ---";

                text(batch, 16, row,
                        height * 0.65f - i * 34f,
                        Color.WHITE);
            }
        }

        if (page == Page.HELP) {
            String[] instructions = {
                "WASD / Arrow keys: Move | SHIFT: Sprint",
                "Q / E or 1-9 / 0: Select item",
                "Left mouse: Use selected item",
                "TAB: Radar | Hold R for 3s at supplies",
                "SPACE: Start / Resume | P / ESC: Pause",
                "F3: Performance | F11: Fullscreen",
                "F12: Save screenshot | Mac: Hold Fn if needed",
                "Feed the geese and complete all waves."
            };

            for (int i = 0; i < instructions.length; i++) {
                text(batch, 16, instructions[i],
                        height * 0.72f - i * 30f,
                        Color.WHITE);
            }
        }

        text(batch, 16,
                "Mouse or W/S or UP/DOWN + ENTER   |   F11: Fullscreen",
                35f, Color.LIGHT_GRAY);

        text(batch, 16, "v" + GameVersion.VERSION,
                16f, Color.LIGHT_GRAY);

        batch.end();
    }

    @Override
    public void resize(int w, int h) {
        if (w <= 0 || h <= 0) return;

        float scale = Math.min(w / 960f, h / 640f);
        width = w / scale;
        height = h / scale;

        camera.setToOrtho(false, width, height);
        camera.update();
    }

    @Override
    public void dispose() {
        shapes.dispose();
    }
}
