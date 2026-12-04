package uk.ac.york.eng1.goosepatrol;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

/**
 * A2: Finds valid pickup positions without rendering dependencies.
 */
public final class SpawnPositionFinder {

    private final WorldBounds world;
    private final CollisionManager collision;
    private final Random random;

    public SpawnPositionFinder(
            WorldBounds world,
            CollisionManager collision,
            Random random) {

        this.world = Objects.requireNonNull(world);
        this.collision = Objects.requireNonNull(collision);
        this.random = Objects.requireNonNull(random);
    }

    public boolean isValid(
            Rectangle candidate,
            List<Rectangle> occupied) {

        Objects.requireNonNull(occupied);

        if (!world.contains(candidate)
                || collision.collidesWith(candidate)) {
            return false;
        }

        for (Rectangle area : occupied) {
            if (area.overlaps(candidate)) {
                return false;
            }
        }

        return true;
    }

    public Optional<Vector2> find(
            float width,
            float height,
            List<Rectangle> occupied,
            int maxAttempts) {

        Objects.requireNonNull(occupied);

        if (!Float.isFinite(width)
                || !Float.isFinite(height)
                || width <= 0
                || height <= 0
                || maxAttempts <= 0) {
            throw new IllegalArgumentException("Invalid spawn parameters");
        }

        if (width > world.getWidth()
                || height > world.getHeight()) {
            return Optional.empty();
        }

        for (int i = 0; i < maxAttempts; i++) {
            float x = random.nextFloat()
                    * (world.getWidth() - width);

            float y = random.nextFloat()
                    * (world.getHeight() - height);

            Rectangle candidate = new Rectangle(
                    x, y, width, height);

            if (isValid(candidate, occupied)) {
                return Optional.of(new Vector2(x, y));
            }
        }

        return Optional.empty();
    }
}
