package uk.ac.york.eng1.goosepatrol.ui;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TacticalOverlayTest {

    @Test
    void originMapsToOrigin() {
        assertEquals(0f,
                TacticalOverlay.project(0, 1600, 150));
    }

    @Test
    void centreMapsToCentre() {
        assertEquals(75f,
                TacticalOverlay.project(800, 1600, 150));
    }

    @Test
    void worldEdgeMapsToRadarEdge() {
        assertEquals(150f,
                TacticalOverlay.project(1600, 1600, 150));
    }

    @Test
    void negativePositionIsClamped() {
        assertEquals(0f,
                TacticalOverlay.project(-100, 1600, 150));
    }

    @Test
    void excessivePositionIsClamped() {
        assertEquals(150f,
                TacticalOverlay.project(2000, 1600, 150));
    }

    @Test
    void verticalProjectionUsesWorldHeight() {
        assertEquals(60f,
                TacticalOverlay.project(640, 1280, 120));
    }

    @Test
    void invalidWorldSizeIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> TacticalOverlay.project(10, 0, 150));
    }

    @Test
    void negativeDisplaySizeIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> TacticalOverlay.project(10, 1600, -1));
    }
}
