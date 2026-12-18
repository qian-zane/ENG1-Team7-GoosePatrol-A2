// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;
import uk.ac.york.eng1.goosepatrol.core.CoreMain;

/** Provides controls and navigation while gameplay is paused. */
public final class PauseMenu {

    public enum Action {
        NONE, RESUME, RESTART, DIFFICULTY,
        HELP, SETTINGS, MAIN_MENU, QUIT
    }

    private enum Page {
        MAIN, HELP, AUDIO, CONFIRM
    }

    private static final String[] LABELS = {
        "Resume Game",
        "Restart Game",
        "Change Difficulty",
        "How to Play",
        "Audio Settings",
        "Main Menu",
        "Quit Game"
    };

    private static final Action[] ACTIONS = {
        Action.RESUME, Action.RESTART,
        Action.DIFFICULTY, Action.HELP,
        Action.SETTINGS, Action.MAIN_MENU,
        Action.QUIT
    };

    private final Texture pixel;

    private Page page = Page.MAIN;
    private Action pending = Action.NONE;

    private int selected;
    private int dragging = -1;

    public PauseMenu() {
        Pixmap p = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        p.setColor(Color.WHITE);
        p.fill();
        pixel = new Texture(p);
        p.dispose();
    }

    public void reset() {
        page = Page.MAIN;
        pending = Action.NONE;
        selected = 0;
        dragging = -1;
    }

    private float scale() {
        return Math.min(1f, UiScale.height() / 560f);
    }

    private float center() {
        return UiScale.height() / 2f;
    }

    private float buttonWidth() {
        return Math.min(380f, UiScale.width() - 40f);
    }

    private float left() {
        return (UiScale.width() - buttonWidth()) / 2f;
    }

    private float buttonHeight() {
        return 36f * scale();
    }

    private float buttonY(int index) {
        return center() + (108f - index * 44f) * scale();
    }

    private float mouseX() {
        return Gdx.input.getX() * UiScale.width()
                / Gdx.graphics.getWidth();
    }

    private float mouseY() {
        return UiScale.height()
                - Gdx.input.getY() * UiScale.height()
                / Gdx.graphics.getHeight();
    }

    private boolean inside(float x, float y,
                           float width, float height) {
        return mouseX() >= x
                && mouseX() <= x + width
                && mouseY() >= y
                && mouseY() <= y + height;
    }

    private boolean key(int key) {
        if (Gdx.input.isKeyJustPressed(key)) {
            return true;
        }

        return switch (key) {
            case Input.Keys.UP ->
                Gdx.input.isKeyJustPressed(Input.Keys.W);
            case Input.Keys.DOWN ->
                Gdx.input.isKeyJustPressed(Input.Keys.S);
            case Input.Keys.LEFT ->
                Gdx.input.isKeyJustPressed(Input.Keys.A);
            case Input.Keys.RIGHT ->
                Gdx.input.isKeyJustPressed(Input.Keys.D);
            default -> false;
        };
    }

    private boolean click() {
        return Gdx.input.isButtonJustPressed(
                Input.Buttons.LEFT);
    }

    private int hovered(int count) {
        for (int i = 0; i < count; i++) {
            if (inside(left(), buttonY(i),
                    buttonWidth(), buttonHeight())) {
                return i;
            }
        }
        return -1;
    }

    private float sliderY(int index) {
        return center() + (70f - index * 100f) * scale();
    }

    private float sliderValue() {
        float value = (mouseX() - left()) / buttonWidth();
        return Math.max(0f, Math.min(1f, value));
    }

    private void updateAudio(CoreMain game) {
        var audio = game.getAudio();
        var settings = audio.getSettings();

        if (key(Input.Keys.ESCAPE)) {
            reset();
            return;
        }

        if (click()) {
            for (int i = 0; i < 2; i++) {
                if (inside(left(), sliderY(i) - 12f,
                        buttonWidth(), 38f)) {
                    dragging = i;
                    selected = i;
                }
            }

            if (inside(left(), buttonY(5),
                    buttonWidth(), buttonHeight())) {
                settings.toggleMute();
                audio.refresh();
            }

            if (inside(left(), buttonY(6),
                    buttonWidth(), buttonHeight())) {
                reset();
                return;
            }

            if (inside(left(), buttonY(4),
                    buttonWidth(), buttonHeight())) {
                uk.ac.york.eng1.goosepatrol.audio.GameAudio
                        .playSound("audio/eat.wav", 0.6f);
            }
        }

        if (dragging >= 0) {
            if (Gdx.input.isButtonPressed(Input.Buttons.LEFT)) {
                if (dragging == 0) {
                    settings.setMusicVolume(sliderValue());
                } else {
                    settings.setSoundVolume(sliderValue());
                }
                audio.refresh();
            } else {
                dragging = -1;
            }
        }

        if (key(Input.Keys.UP)) {
            selected = (selected + 4) % 5;
        }

        if (key(Input.Keys.DOWN)) {
            selected = (selected + 1) % 5;
        }

        float change = key(Input.Keys.LEFT) ? -0.05f
                : key(Input.Keys.RIGHT) ? 0.05f : 0f;

        if (change != 0f) {
            if (selected == 0) {
                settings.setMusicVolume(
                        settings.getMusicVolume() + change);
            } else if (selected == 1) {
                settings.setSoundVolume(
                        settings.getSoundVolume() + change);
            }
            audio.refresh();
        }

        if (key(Input.Keys.ENTER)) {
            switch (selected) {
                case 2 -> uk.ac.york.eng1.goosepatrol.audio.GameAudio
                        .playSound("audio/eat.wav", 0.6f);
                case 3 -> {
                    settings.toggleMute();
                    audio.refresh();
                }
                case 4 -> reset();
                default -> {}
            }
        }
    }

    public Action update(CoreMain game) {
        if (page == Page.AUDIO) {
            updateAudio(game);
            return Action.NONE;
        }

        if (key(Input.Keys.ESCAPE)) {
            if (page != Page.MAIN) {
                reset();
                return Action.NONE;
            }
            reset();
            return Action.RESUME;
        }

        if (page == Page.MAIN &&
                (key(Input.Keys.SPACE) || key(Input.Keys.P))) {
            reset();
            return Action.RESUME;
        }

        if (page == Page.HELP) {
            if (key(Input.Keys.ENTER)
                    || (click() && inside(left(), buttonY(6),
                    buttonWidth(), buttonHeight()))) {
                reset();
            }
            return Action.NONE;
        }

        int count = page == Page.CONFIRM ? 2 : LABELS.length;

        if (key(Input.Keys.UP)) {
            selected = (selected + count - 1) % count;
        }

        if (key(Input.Keys.DOWN)) {
            selected = (selected + 1) % count;
        }

        int hover = hovered(count);
        boolean clicked = hover >= 0 && click();

        if (clicked) selected = hover;

        if (!clicked && !key(Input.Keys.ENTER)) {
            return Action.NONE;
        }

        if (page == Page.CONFIRM) {
            Action result = selected == 0
                    ? pending : Action.NONE;
            reset();
            return result;
        }

        Action action = ACTIONS[selected];

        switch (action) {
            case RESUME -> {
                reset();
                return Action.RESUME;
            }
            case HELP -> {
                page = Page.HELP;
                selected = 0;
            }
            case SETTINGS -> {
                page = Page.AUDIO;
                selected = 0;
            }
            default -> {
                pending = action;
                page = Page.CONFIRM;
                selected = 1;
            }
        }

        return Action.NONE;
    }

    private void rect(SpriteBatch batch, Color color,
                      float x, float y, float w, float h) {
        batch.setColor(color);
        batch.draw(pixel, x, y, w, h);
        batch.setColor(Color.WHITE);
    }

    private void text(CoreMain game, SpriteBatch batch,
                      int size, String value, float y,
                      Color color) {
        var font = game.getFont(size);
        font.setColor(color);
        font.draw(batch, value, 20f, y,
                UiScale.width() - 40f,
                Align.center, true);
        font.setColor(Color.WHITE);
    }

    private void button(CoreMain game, SpriteBatch batch,
                        String label, int row,
                        boolean active) {

        float y = buttonY(row);

        rect(batch,
                active ? Color.GOLD
                        : new Color(0.25f, 0.40f, 0.32f, 1f),
                left(), y, buttonWidth(), buttonHeight());

        rect(batch,
                new Color(0.09f, 0.22f, 0.16f, 1f),
                left() + 2f, y + 2f,
                buttonWidth() - 4f, buttonHeight() - 4f);

        text(game, batch, 24, label,
                y + buttonHeight() / 2f + 10f,
                active ? Color.GOLD : Color.WHITE);
    }

    private void slider(CoreMain game, SpriteBatch batch,
                        String label, float value, int index) {

        float y = sliderY(index);

        text(game, batch, 24,
                label + ": " + Math.round(value * 100f) + "%",
                y + 45f * scale(),
                selected == index ? Color.GOLD : Color.WHITE);

        rect(batch, new Color(0.20f, 0.30f, 0.25f, 1f),
                left(), y, buttonWidth(), 14f);

        rect(batch, new Color(0.36f, 0.72f, 0.43f, 1f),
                left(), y, buttonWidth() * value, 14f);

        rect(batch, Color.GOLD,
                left() + buttonWidth() * value - 5f,
                y - 5f, 10f, 24f);
    }

    public void draw(CoreMain game, SpriteBatch batch,
                     boolean started) {

        float w = UiScale.width();
        float h = UiScale.height();
        float panelWidth = Math.min(540f, w - 20f);

        rect(batch, new Color(0.02f, 0.05f, 0.04f, 0.78f),
                0, 0, w, h);

        rect(batch, new Color(0.05f, 0.13f, 0.10f, 0.98f),
                (w - panelWidth) / 2f,
                center() - 250f * scale(),
                panelWidth, 500f * scale());

        String title = switch (page) {
            case MAIN -> started ? "GAME PAUSED" : "READY TO PLAY";
            case HELP -> "HOW TO PLAY";
            case AUDIO -> "AUDIO SETTINGS";
            case CONFIRM -> "LEAVE THIS ROUND?";
        };

        text(game, batch, 32, title,
                center() + 225f * scale(), Color.GOLD);

        text(game, batch, 16,
                game.getDifficulty().name() + " DIFFICULTY",
                center() + 181f * scale(), Color.LIGHT_GRAY);

        switch (page) {
            case MAIN -> {
                for (int i = 0; i < LABELS.length; i++) {
                    button(game, batch, LABELS[i], i,
                            i == selected);
                }
            }

            case AUDIO -> {
                var settings = game.getAudio().getSettings();

                slider(game, batch, "Music",
                        settings.getMusicVolume(), 0);

                slider(game, batch, "Sound effects",
                        settings.getSoundVolume(), 1);

                button(game, batch, "Preview sound", 4,
                        selected == 2);

                button(game, batch,
                        settings.isMuted()
                                ? "Unmute audio" : "Mute audio",
                        5, selected == 3);

                button(game, batch, "Back", 6,
                        selected == 4);
            }

            case HELP -> {
                text(game, batch, 16,
                        "WASD / Arrows: Move\n\n"
                        + "SHIFT: Sprint\n\n"
                        + "Q / E or 1-9 / 0: Select item\n\n"
                        + "Left click: Use item\n\n"
                        + "Complete every wave in five minutes.\n\n"
                        + "TAB: Radar. Explore to find supplies and events.",
                        center() + 120f * scale(),
                        Color.WHITE);

                button(game, batch, "Back", 6, true);
            }

            case CONFIRM -> {
                button(game, batch, "Confirm", 0,
                        selected == 0);

                button(game, batch, "Cancel", 1,
                        selected == 1);

                text(game, batch, 16,
                        "Current round progress will be lost.",
                        center() - 20f * scale(),
                        Color.SALMON);
            }
        }

        text(game, batch, 16,
                page == Page.MAIN
                        ? "W/S or Arrows: Select | ENTER: Confirm | ESC: Resume"
                        : page == Page.AUDIO
                        ? "W/S: Select | A/D: Adjust | ENTER: Confirm"
                        : "W/S or Arrows: Select | ENTER: Confirm | ESC: Back",
                center() - 205f * scale(),
                Color.LIGHT_GRAY);
    }

    public void dispose() {
        pixel.dispose();
    }
}
