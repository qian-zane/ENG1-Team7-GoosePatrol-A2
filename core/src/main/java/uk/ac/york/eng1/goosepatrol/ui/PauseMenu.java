package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Align;
import uk.ac.york.eng1.goosepatrol.core.CoreMain;

public final class PauseMenu {

    public enum Action {
        NONE, RESUME, RESTART, DIFFICULTY,
        HELP, MAIN_MENU, QUIT
    }

    private static final String[] LABELS = {
        "Resume Game",
        "Restart Game",
        "Change Difficulty",
        "How to Play",
        "Main Menu",
        "Quit Game"
    };

    private static final Action[] ACTIONS = {
        Action.RESUME, Action.RESTART,
        Action.DIFFICULTY, Action.HELP,
        Action.MAIN_MENU, Action.QUIT
    };

    private final Texture pixel;
    private int selected;
    private boolean help;
    private Action pending = Action.NONE;

    public PauseMenu() {
        Pixmap p = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        p.setColor(Color.WHITE);
        p.fill();
        pixel = new Texture(p);
        p.dispose();
    }

    public void reset() {
        selected = 0;
        help = false;
        pending = Action.NONE;
    }

    private float buttonWidth() {
        return Math.min(380f, UiScale.width() - 40f);
    }

    private float buttonY(int index) {
        return UiScale.height() / 2f + 100f - index * 46f;
    }

    private int hovered(int count) {
        float x = Gdx.input.getX() * UiScale.width()
                / Gdx.graphics.getWidth();

        float y = UiScale.height()
                - Gdx.input.getY() * UiScale.height()
                / Gdx.graphics.getHeight();

        float left = (UiScale.width() - buttonWidth()) / 2f;

        for (int i = 0; i < count; i++) {
            if (x >= left && x <= left + buttonWidth()
                    && y >= buttonY(i)
                    && y <= buttonY(i) + 38f) {
                return i;
            }
        }

        return -1;
    }

    public Action update() {
        boolean back = Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE);

        if (back && (help || pending != Action.NONE)) {
            reset();
            return Action.NONE;
        }

        if (back
                || Gdx.input.isKeyJustPressed(Input.Keys.SPACE)
                || Gdx.input.isKeyJustPressed(Input.Keys.P)) {
            reset();
            return Action.RESUME;
        }

        int count = help ? 1 : pending != Action.NONE ? 2 : LABELS.length;

        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
            selected = (selected + count - 1) % count;
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)) {
            selected = (selected + 1) % count;
        }

        int hover = hovered(count);

        boolean clicked = hover >= 0 &&
                Gdx.input.isButtonJustPressed(Input.Buttons.LEFT);

        if (clicked) selected = hover;

        if (!clicked &&
                !Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            return Action.NONE;
        }

        if (help) {
            reset();
            return Action.NONE;
        }

        if (pending != Action.NONE) {
            Action result = selected == 0 ? pending : Action.NONE;
            reset();
            return result;
        }

        Action action = ACTIONS[selected];

        if (action == Action.RESUME) {
            reset();
            return action;
        }

        if (action == Action.HELP) {
            help = true;
            selected = 0;
            return Action.NONE;
        }

        pending = action;
        selected = 1;
        return Action.NONE;
    }

    private void text(CoreMain game, SpriteBatch batch,
                      int size, String text, float y, Color color) {
        var font = game.getFont(size);
        font.setColor(color);
        font.draw(batch, text, 20f, y,
                UiScale.width() - 40f, Align.center, true);
        font.setColor(Color.WHITE);
    }

    public void draw(CoreMain game, SpriteBatch batch,
                     boolean started) {
        float w = UiScale.width();
        float h = UiScale.height();

        batch.setColor(0.02f, 0.05f, 0.04f, 0.78f);
        batch.draw(pixel, 0, 0, w, h);

        float panelWidth = Math.min(520f, w - 20f);

        batch.setColor(0.07f, 0.14f, 0.11f, 0.97f);
        batch.draw(pixel, (w - panelWidth) / 2f,
                h / 2f - 190f, panelWidth, 400f);

        batch.setColor(Color.WHITE);

        String title = help ? "HOW TO PLAY"
                : pending != Action.NONE ? "LEAVE THIS ROUND?"
                : started ? "GAME PAUSED" : "READY TO PLAY";

        text(game, batch, 32, title,
                h / 2f + 185f, Color.GOLD);

        text(game, batch, 16,
                game.getDifficulty().name() + " DIFFICULTY",
                h / 2f + 145f, Color.LIGHT_GRAY);

        String[] labels = help
                ? new String[]{"Back"}
                : pending != Action.NONE
                    ? new String[]{"Confirm", "Cancel"}
                    : LABELS;

        for (int i = 0; i < labels.length; i++) {
            float x = (w - buttonWidth()) / 2f;
            float y = buttonY(i);

            batch.setColor(i == selected
                    ? Color.GOLD
                    : new Color(0.25f, 0.38f, 0.31f, 1f));

            batch.draw(pixel, x, y, buttonWidth(), 38f);

            batch.setColor(0.10f, 0.21f, 0.16f, 1f);
            batch.draw(pixel, x + 2, y + 2,
                    buttonWidth() - 4, 34f);

            batch.setColor(Color.WHITE);

            text(game, batch, 24, labels[i],
                    y + 29f,
                    i == selected ? Color.GOLD : Color.WHITE);
        }

        if (help) {
            text(game, batch, 16,
                    "WASD / Arrows: Move\n"
                    + "SHIFT: Sprint\n"
                    + "Q / E or 1-9 / 0: Select item\n"
                    + "Left click: Use item\n"
                    + "Feed all three waves within five minutes.\n"
                    + "Explore to find supplies and hidden events.",
                    h / 2f + 75f, Color.WHITE);
        }

        if (pending != Action.NONE) {
            text(game, batch, 16,
                    "Current round progress will be lost.",
                    h / 2f - 10f, Color.SALMON);
        }

        text(game, batch, 16,
                "ESC / SPACE: Resume",
                h / 2f - 155f, Color.LIGHT_GRAY);

        batch.setColor(Color.WHITE);
    }

    public void dispose() {
        pixel.dispose();
    }
}
