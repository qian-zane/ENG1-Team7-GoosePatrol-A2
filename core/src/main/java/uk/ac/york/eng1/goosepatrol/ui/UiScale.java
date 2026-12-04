package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.Gdx;

/** A2: Resolution-independent HUD coordinates. */
public final class UiScale {

    private UiScale() {}

    public static float calculate(int width, int height) {
        return Math.max(0.01f,
                1.30f * Math.min(width / 1280f, height / 720f));
    }

    public static float scale() {
        return calculate(
                Gdx.graphics.getWidth(),
                Gdx.graphics.getHeight());
    }

    public static float width() {
        return Gdx.graphics.getWidth() / scale();
    }

    public static float height() {
        return Gdx.graphics.getHeight() / scale();
    }

    public static float mouseX() {
        return Gdx.input.getX() / scale();
    }

    public static float mouseY() {
        return (Gdx.graphics.getHeight()
                - Gdx.input.getY()) / scale();
    }
}
