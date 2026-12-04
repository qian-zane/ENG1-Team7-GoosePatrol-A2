package uk.ac.york.eng1.goosepatrol.ui;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DisplayBoundaryTest {

    @Test
    void radarProjectsOrigin() {
        assertEquals(0f, TacticalOverlay.project(0, 1600, 200));
    }

    @Test
    void radarProjectsCentre() {
        assertEquals(100f,
                TacticalOverlay.project(800, 1600, 200), 0.001f);
    }

    @Test
    void radarProjectsFarBoundary() {
        assertEquals(200f,
                TacticalOverlay.project(1600, 1600, 200));
    }

    @Test
    void radarClampsNegativePosition() {
        assertEquals(0f,
                TacticalOverlay.project(-50, 1600, 200));
    }

    @Test
    void radarClampsPositionBeyondWorld() {
        assertEquals(200f,
                TacticalOverlay.project(1800, 1600, 200));
    }

    @Test
    void radarRejectsZeroWorldSize() {
        assertThrows(IllegalArgumentException.class,
                () -> TacticalOverlay.project(10, 0, 200));
    }

    @Test
    void radarRejectsNegativeWorldSize() {
        assertThrows(IllegalArgumentException.class,
                () -> TacticalOverlay.project(10, -1, 200));
    }

    @Test
    void radarRejectsNegativeDisplaySize() {
        assertThrows(IllegalArgumentException.class,
                () -> TacticalOverlay.project(10, 1600, -1));
    }

    @Test
    void radarSupportsCollapsedDisplay() {
        assertEquals(0f,
                TacticalOverlay.project(800, 1600, 0));
    }

    @Test
    void scaleRemainsPositiveForMinimisedWindow() {
        assertTrue(UiScale.calculate(0, 720) > 0);
        assertTrue(UiScale.calculate(1280, 0) > 0);
    }
}
