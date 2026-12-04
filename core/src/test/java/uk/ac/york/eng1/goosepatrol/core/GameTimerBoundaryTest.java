package uk.ac.york.eng1.goosepatrol.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTimerBoundaryTest {

    @Test
    void repeatedPauseAndResume() {
        var timer = new GameTimer(30f);
        timer.isPaused = false;
        timer.update(5f);
        timer.isPaused = true;
        timer.update(100f);
        timer.isPaused = false;
        timer.update(5f);
        assertEquals(20f, timer.getRemaining());
    }

    @Test
    void expiredTimerRemainsAtZero() {
        var timer = new GameTimer(1f);
        timer.isPaused = false;
        timer.update(2f);
        timer.update(100f);
        assertEquals(0f, timer.getRemaining());
    }

    @Test
    void negativeDeltaRejected() {
        var timer = new GameTimer();
        timer.isPaused = false;
        assertThrows(IllegalArgumentException.class,
                () -> timer.update(-1f));
    }

    @Test
    void nonFiniteDeltaRejected() {
        var timer = new GameTimer();
        timer.isPaused = false;
        assertThrows(IllegalArgumentException.class,
                () -> timer.update(Float.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> timer.update(Float.POSITIVE_INFINITY));
    }

    @Test
    void resetAfterExpiry() {
        var timer = new GameTimer(10f);
        timer.isPaused = false;
        timer.update(10f);
        timer.reset();
        assertFalse(timer.isFinished());
        assertEquals(10f, timer.getRemaining());
    }

    @Test
    void expiredTimerDisplaysZero() {
        var timer = new GameTimer(1f);
        timer.isPaused = false;
        timer.update(2f);
        assertEquals("Time Remaining: 0:00", timer.format());
    }
}
