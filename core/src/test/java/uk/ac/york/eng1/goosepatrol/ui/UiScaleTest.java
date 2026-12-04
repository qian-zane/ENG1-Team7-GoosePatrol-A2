package uk.ac.york.eng1.goosepatrol.ui;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UiScaleTest {

    @Test
    void standardResolution() {
        assertEquals(1f * 1.30f, UiScale.calculate(1280, 720), 0.0001f);
    }

    @Test
    void fullHdResolution() {
        assertEquals(1.5f * 1.30f, UiScale.calculate(1920, 1080), 0.0001f);
    }

    @Test
    void quadHdResolution() {
        assertEquals(2f * 1.30f, UiScale.calculate(2560, 1440), 0.0001f);
    }

    @Test
    void ultraHdResolution() {
        assertEquals(3f * 1.30f, UiScale.calculate(3840, 2160), 0.0001f);
    }

    @Test
    void smallWindow() {
        assertEquals(0.5f * 1.30f, UiScale.calculate(640, 360), 0.0001f);
    }

    @Test
    void ultrawideUsesHeightConstraint() {
        assertEquals(2f * 1.30f, UiScale.calculate(3440, 1440), 0.0001f);
    }

    @Test
    void narrowWindowUsesWidthConstraint() {
        assertEquals(0.5f * 1.30f, UiScale.calculate(640, 720), 0.0001f);
    }

    @Test
    void zeroDimensionsAvoidDivisionByZero() {
        assertTrue(UiScale.calculate(0, 0) > 0f);
    }
}
