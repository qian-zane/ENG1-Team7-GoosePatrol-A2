package uk.ac.york.eng1.goosepatrol.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TimerAdjustmentTest {

    @Test
    void positiveAdjustmentAddsTime() {
        var timer = new GameTimer(100f);
        timer.addTime(20f);
        assertEquals(120f, timer.getRemaining());
    }

    @Test
    void negativeAdjustmentCannotGoBelowZero() {
        var timer = new GameTimer(10f);
        timer.addTime(-20f);

        assertEquals(0f, timer.getRemaining());
        assertTrue(timer.isFinished());
    }

    @Test
    void rejectsNaN() {
        var timer = new GameTimer();

        assertThrows(IllegalArgumentException.class,
                () -> timer.addTime(Float.NaN));
    }

    @Test
    void rejectsInfinity() {
        var timer = new GameTimer();

        assertThrows(IllegalArgumentException.class,
                () -> timer.addTime(Float.POSITIVE_INFINITY));
    }

    @Test
    void invalidAdjustmentPreservesRemainingTime() {
        var timer = new GameTimer(100f);

        assertThrows(IllegalArgumentException.class,
                () -> timer.addTime(Float.NEGATIVE_INFINITY));

        assertEquals(100f, timer.getRemaining());
    }

    @Test
    void rejectsOverflow() {
        var timer = new GameTimer(Float.MAX_VALUE);

        assertThrows(IllegalArgumentException.class,
                () -> timer.addTime(Float.MAX_VALUE));
    }
}
