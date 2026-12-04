package uk.ac.york.eng1.goosepatrol;

import com.badlogic.gdx.math.Rectangle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WorldBoundsTest {

    private final WorldBounds world =
            new WorldBounds(1600, 1280);

    @Test
    void acceptsRectangleInsideWorld() {
        assertTrue(world.contains(
                new Rectangle(100, 100, 32, 32)));
    }

    @Test
    void acceptsExactWorldBoundary() {
        assertTrue(world.contains(
                new Rectangle(1568, 1248, 32, 32)));
    }

    @Test
    void rejectsNegativeCoordinates() {
        assertFalse(world.contains(
                new Rectangle(-1, 0, 32, 32)));
    }

    @Test
    void rejectsRectangleOutsideRightBoundary() {
        assertFalse(world.contains(
                new Rectangle(1569, 100, 32, 32)));
    }

    @Test
    void rejectsRectangleOutsideTopBoundary() {
        assertFalse(world.contains(
                new Rectangle(100, 1249, 32, 32)));
    }

    @Test
    void rejectsZeroSizedRectangle() {
        assertFalse(world.contains(
                new Rectangle(100, 100, 0, 32)));
    }

    @Test
    void clampsHorizontalMovement() {
        assertEquals(0f, world.clampX(-10, 32));
        assertEquals(1568f, world.clampX(1700, 32));
    }

    @Test
    void clampsVerticalMovement() {
        assertEquals(0f, world.clampY(-10, 32));
        assertEquals(1248f, world.clampY(1400, 32));
    }

    @Test
    void clampsCameraToWorldEdges() {
        assertEquals(400f, world.cameraX(10, 400));
        assertEquals(1200f, world.cameraX(1590, 400));
        assertEquals(320f, world.cameraY(10, 320));
        assertEquals(960f, world.cameraY(1270, 320));
    }

    @Test
    void centersOversizedCamera() {
        assertEquals(800f, world.cameraX(10, 1000));
        assertEquals(640f, world.cameraY(10, 800));
    }

    @Test
    void rejectsInvalidWorldDimensions() {
        assertThrows(IllegalArgumentException.class,
                () -> new WorldBounds(0, 1280));

        assertThrows(IllegalArgumentException.class,
                () -> new WorldBounds(1600, -1));

        assertThrows(IllegalArgumentException.class,
                () -> new WorldBounds(Float.NaN, 1280));
    }

    @Test
    void supportsDifferentMapDimensions() {
        WorldBounds smaller = new WorldBounds(640, 480);

        assertEquals(608f, smaller.clampX(700, 32));
        assertEquals(448f, smaller.clampY(500, 32));
    }
}
