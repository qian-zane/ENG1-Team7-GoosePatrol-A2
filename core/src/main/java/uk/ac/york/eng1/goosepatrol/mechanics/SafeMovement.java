package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.math.Rectangle;
import java.util.function.Predicate;

/** A2: Resolves movement in small collision-checked steps. */
public final class SafeMovement {

    private static final float MAX_STEP = 2f;

    private SafeMovement() {}

    public static Rectangle resolve(
            Rectangle start,
            float dx,
            float dy,
            Predicate<Rectangle> blocked) {

        if (!Float.isFinite(dx) || !Float.isFinite(dy)) {
            throw new IllegalArgumentException("Invalid movement");
        }

        Rectangle result = new Rectangle(start);
        Rectangle candidate = new Rectangle(start);

        int steps = Math.max(1, (int) Math.ceil(
                Math.max(Math.abs(dx), Math.abs(dy)) / MAX_STEP));

        float stepX = dx / steps;
        float stepY = dy / steps;

        for (int i = 0; i < steps; i++) {

            candidate.set(result);
            candidate.x += stepX;

            if (!blocked.test(candidate)) {
                result.x = candidate.x;
            }

            candidate.set(result);
            candidate.y += stepY;

            if (!blocked.test(candidate)) {
                result.y = candidate.y;
            }
        }

        return result;
    }
}
