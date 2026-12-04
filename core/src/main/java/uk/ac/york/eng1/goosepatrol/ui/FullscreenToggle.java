package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

/** A2: Fullscreen switching with window-size restoration. */
public final class FullscreenToggle {

    private static int windowWidth = 1280;
    private static int windowHeight = 720;

    private FullscreenToggle() {}

    public static void update() {
        if (!Gdx.input.isKeyJustPressed(Input.Keys.F11)) {
            return;
        }

        toggle();
    }

    public static void toggle() {
        if (Gdx.graphics.isFullscreen()) {
            Gdx.graphics.setWindowedMode(
                    windowWidth, windowHeight);
        } else {
            windowWidth = Gdx.graphics.getWidth();
            windowHeight = Gdx.graphics.getHeight();

            Gdx.graphics.setFullscreenMode(
                    Gdx.graphics.getDisplayMode());
        }
    }
}
