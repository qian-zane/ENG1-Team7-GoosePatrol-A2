package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.math.Rectangle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SafeMovementTest {

    @Test
    void movesFreelyWithoutObstacles() {
        var r = SafeMovement.resolve(
                new Rectangle(0, 0, 10, 10),
                100, 50, b -> false);

        assertEquals(100f, r.x, 0.001f);
        assertEquals(50f, r.y, 0.001f);
    }

    @Test
    void cannotTunnelThroughThinWall() {
        var wall = new Rectangle(30, -10, 3, 100);

        var r = SafeMovement.resolve(
                new Rectangle(0, 0, 10, 10),
                100, 0, b -> b.overlaps(wall));

        assertTrue(r.x + r.width <= wall.x);
    }

    @Test
    void canSlideAlongWall() {
        var wall = new Rectangle(10, -100, 5, 200);

        var r = SafeMovement.resolve(
                new Rectangle(0, 0, 10, 10),
                50, 50, b -> b.overlaps(wall));

        assertEquals(0f, r.x, 0.001f);
        assertEquals(50f, r.y, 0.001f);
    }

    @Test
    void fullyBlockedMovementDoesNotChangePosition() {
        var r = SafeMovement.resolve(
                new Rectangle(20, 30, 10, 10),
                100, 100, b -> true);

        assertEquals(20f, r.x);
        assertEquals(30f, r.y);
    }

    @Test
    void respectsWorldBoundary() {
        var r = SafeMovement.resolve(
                new Rectangle(10, 10, 10, 10),
                -100, -100,
                b -> b.x < 0 || b.y < 0);

        assertTrue(r.x >= 0);
        assertTrue(r.y >= 0);
    }

    @Test
    void doesNotModifyOriginalRectangle() {
        var start = new Rectangle(0, 0, 10, 10);

        SafeMovement.resolve(start, 100, 100, b -> false);

        assertEquals(0f, start.x);
        assertEquals(0f, start.y);
    }

    @Test
    void rejectsInvalidMovement() {
        assertThrows(IllegalArgumentException.class,
                () -> SafeMovement.resolve(
                    new Rectangle(0, 0, 10, 10),
                    Float.NaN, 0, b -> false));
    }

    @Test
    void blockedSprintDoesNotConsumeStamina() {
        var vitals = new PlayerVitals();

        vitals.update(2f, true, false, false);

        assertEquals(100f, vitals.getStamina());
        assertFalse(vitals.isSprinting());
    }
}
