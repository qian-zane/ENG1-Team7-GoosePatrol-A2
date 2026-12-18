package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.PixmapIO;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** A2: Captures gameplay evidence on demand. */
public final class ScreenshotCapture {

    private ScreenshotCapture() {}

    public static void update() {
        if (!Gdx.input.isKeyJustPressed(Input.Keys.F12)) {
            return;
        }

        String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern(
                        "yyyy-MM-dd_HH-mm-ss-SSS"));

        FileHandle file = Gdx.files.local(
                "screenshots/goose-patrol_" + timestamp + ".png");

        file.parent().mkdirs();

        Pixmap pixmap = null;

        try {
            pixmap = Pixmap.createFromFrameBuffer(
                    0, 0,
                    Gdx.graphics.getBackBufferWidth(),
                    Gdx.graphics.getBackBufferHeight());

            PixmapIO.writePNG(file, pixmap, 6, true);

            Gdx.app.log("Screenshot",
                    file.file().getAbsolutePath());

        } catch (Exception e) {
            Gdx.app.error("Screenshot", "Capture failed", e);
        } finally {
            if (pixmap != null) {
                pixmap.dispose();
            }
        }
    }
}
