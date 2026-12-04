package uk.ac.york.eng1.goosepatrol;

import com.badlogic.gdx.math.Rectangle;

/**
 * A2: Defines the playable world dimensions and boundary rules.
 */
public final class WorldBounds {

    private final float width;
    private final float height;

    public WorldBounds(float width, float height) {
        if (!Float.isFinite(width) || !Float.isFinite(height)
                || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Invalid world dimensions");
        }

        this.width = width;
        this.height = height;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public boolean contains(Rectangle bounds) {
        return bounds != null
                && bounds.width > 0
                && bounds.height > 0
                && bounds.x >= 0
                && bounds.y >= 0
                && bounds.x + bounds.width <= width
                && bounds.y + bounds.height <= height;
    }

    public float clampX(float x, float objectWidth) {
        return Math.max(0f, Math.min(x, width - objectWidth));
    }

    public float clampY(float y, float objectHeight) {
        return Math.max(0f, Math.min(y, height - objectHeight));
    }

    public float cameraX(float center, float halfViewport) {
        if (halfViewport * 2 >= width) {
            return width / 2f;
        }

        return Math.max(halfViewport,
                Math.min(center, width - halfViewport));
    }

    public float cameraY(float center, float halfViewport) {
        if (halfViewport * 2 >= height) {
            return height / 2f;
        }

        return Math.max(halfViewport,
                Math.min(center, height - halfViewport));
    }
}
