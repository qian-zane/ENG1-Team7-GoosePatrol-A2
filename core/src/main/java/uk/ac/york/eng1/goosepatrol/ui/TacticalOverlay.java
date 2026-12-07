package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Rectangle;

/** Displays tactical information about the game world. */
public final class TacticalOverlay {

    private final Texture pixel;

    public TacticalOverlay() {
        Pixmap p = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        p.setColor(Color.WHITE);
        p.fill();
        pixel = new Texture(p);
        p.dispose();
    }

    private void rect(SpriteBatch batch, float x, float y,
                      float w, float h, Color color) {
        batch.setColor(color);
        batch.draw(pixel, x, y, w, h);
        batch.setColor(Color.WHITE);
    }

    private void line(SpriteBatch batch,
                      float x1, float y1,
                      float x2, float y2,
                      float thickness, Color color) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float length = (float) Math.sqrt(dx * dx + dy * dy);
        float angle = (float) Math.toDegrees(Math.atan2(dy, dx));

        batch.setColor(color);
        batch.draw(pixel, x1, y1 - thickness / 2,
                0, thickness / 2,
                length, thickness, 1, 1, angle,
                0, 0, 1, 1, false, false);
        batch.setColor(Color.WHITE);
    }

    /** Displays feeding progress above a boss goose. */
    /** Displays feeding progress above a normal goose. */
    public void drawFeedingProgress(
            SpriteBatch batch, Rectangle bounds, float progress) {

        float width = Math.max(26f, bounds.width);
        float x = bounds.x + (bounds.width - width) / 2f;
        float y = bounds.y + bounds.height + 23f;
        float level = Math.max(0f, Math.min(1f, progress));

        rect(batch, x - 1, y - 1, width + 2, 7, Color.BLACK);
        rect(batch, x, y, width, 5, Color.DARK_GRAY);
        rect(batch, x, y, width * level, 5, Color.LIME);
    }

    public void drawBossProgress(
            SpriteBatch batch, BitmapFont font,
            Rectangle bounds, float progress) {

        float width = Math.max(48f, bounds.width);
        float x = bounds.x + (bounds.width - width) / 2f;
        float y = bounds.y + bounds.height + 23f;
        float level = Math.max(0f, Math.min(1f, progress));

        rect(batch, x - 1, y - 1, width + 2, 8, Color.GOLD);
        rect(batch, x, y, width, 6, Color.DARK_GRAY);
        rect(batch, x, y, width * level, 6, Color.LIME);

        font.setColor(Color.GOLD);
        font.draw(batch, "BOSS", x, y + 24f,
                width, com.badlogic.gdx.utils.Align.center, false);
        font.setColor(Color.WHITE);
    }


    public void drawChargeWarning(
            SpriteBatch batch, float x, float y,
            float dx, float dy, float length) {

        Color red = new Color(1f, 0.25f, 0.2f, 0.75f);

        float endX = x + dx * length;
        float endY = y + dy * length;

        for (int i = 0; i < 8; i++) {
            float a = i / 8f;
            float b = a + 0.075f;

            line(batch,
                    x + dx * length * a,
                    y + dy * length * a,
                    x + dx * length * b,
                    y + dy * length * b,
                    4f, red);
        }

        line(batch, endX, endY,
                endX - dx * 20f - dy * 12f,
                endY - dy * 20f + dx * 12f,
                4f, red);

        line(batch, endX, endY,
                endX - dx * 20f + dy * 12f,
                endY - dy * 20f - dx * 12f,
                4f, red);
    }

    public static float project(
            float position, float worldSize,
            float displaySize) {
        if (worldSize <= 0 || displaySize < 0) {
            throw new IllegalArgumentException("Invalid dimensions");
        }
        return Math.max(0f, Math.min(displaySize,
                position / worldSize * displaySize));
    }

    public void drawMap(
            SpriteBatch batch, BitmapFont font,
            float x, float y, float w, float h,
            float worldWidth, float worldHeight,
            Rectangle player,
            java.util.List<Rectangle> geese,
            java.util.List<Rectangle> pickups) {

        rect(batch, x - 4, y - 4, w + 8, h + 8,
                new Color(0.06f, 0.09f, 0.08f, 0.95f));

        rect(batch, x, y, w, h,
                new Color(0.22f, 0.34f, 0.24f, 1f));

        for (int i = 1; i < 4; i++) {
            rect(batch, x + w * i / 4f, y, 1, h,
                    new Color(1, 1, 1, 0.12f));
            rect(batch, x, y + h * i / 4f, w, 1,
                    new Color(1, 1, 1, 0.12f));
        }

        for (Rectangle r : pickups) {
            marker(batch, r, x, y, w, h,
                    worldWidth, worldHeight, 5, Color.GOLD);
        }

        for (Rectangle r : geese) {
            marker(batch, r, x, y, w, h,
                    worldWidth, worldHeight, 5, Color.RED);
        }

        marker(batch, player, x, y, w, h,
                worldWidth, worldHeight, 7, Color.CYAN);

        font.setColor(Color.WHITE);
        font.draw(batch, "RADAR [TAB]", x, y + h + 19);
        font.setColor(Color.CYAN);
        font.draw(batch, "You", x, y - 4);
        font.setColor(Color.RED);
        font.draw(batch, "Geese", x + 40, y - 4);
        font.setColor(Color.GOLD);
        font.draw(batch, "Items", x + 100, y - 4);
        font.setColor(Color.WHITE);
    }

    private void marker(
            SpriteBatch batch, Rectangle r,
            float x, float y, float w, float h,
            float worldWidth, float worldHeight,
            float size, Color color) {

        float px = project(r.x + r.width / 2,
                worldWidth, w - size);
        float py = project(r.y + r.height / 2,
                worldHeight, h - size);

        rect(batch, x + px, y + py, size, size, color);
    }

    public void dispose() {
        pixel.dispose();
    }
}
