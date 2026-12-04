package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.math.Vector2;

/**
 * A2: Resolves simultaneous directional inputs into a
 * normalised movement vector independently of input devices.
 */
public final class MovementDirection {

    private MovementDirection() {}

    public static Vector2 resolve(
            boolean left,
            boolean right,
            boolean up,
            boolean down) {

        float x = (right ? 1f : 0f) - (left ? 1f : 0f);
        float y = (up ? 1f : 0f) - (down ? 1f : 0f);

        return new Vector2(x, y).nor();
    }

    public static Vector2 displacement(
            boolean left,
            boolean right,
            boolean up,
            boolean down,
            float speed,
            float delta) {

        if (!Float.isFinite(speed) || speed < 0
                || !Float.isFinite(delta) || delta < 0) {
            throw new IllegalArgumentException(
                    "Invalid movement speed or delta");
        }

        return resolve(left, right, up, down)
                .scl(speed * delta);
    }
}
