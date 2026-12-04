package uk.ac.york.eng1.goosepatrol.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTimerTest {

    @Test
    void defaultDurationIsFiveMinutes() {
        assertEquals(300f, new GameTimer().getRemaining());
    }

    @Test
    void startsPaused() {
        assertTrue(new GameTimer().isPaused);
    }

    @Test
    void pausedTimerDoesNotAdvance() {
        var t = new GameTimer();
        t.update(10f);
        assertEquals(300f, t.getRemaining());
    }

    @Test
    void runningTimerCountsDown() {
        var t = new GameTimer();
        t.isPaused = false;
        t.update(10f);
        assertEquals(290f, t.getRemaining());
    }

    @Test
    void timerNeverBecomesNegative() {
        var t = new GameTimer(5f);
        t.isPaused = false;
        t.update(10f);
        assertEquals(0f, t.getRemaining());
    }

    @Test
    void exactExpiryFinishesRound() {
        var t = new GameTimer(5f);
        t.isPaused = false;
        t.update(5f);
        assertTrue(t.isFinished());
    }

    @Test
    void resetRestoresDuration() {
        var t = new GameTimer(20f);
        t.isPaused = false;
        t.update(15f);
        t.reset();
        assertEquals(20f, t.getRemaining());
    }

    @Test
    void additionalTimeIsApplied() {
        var t = new GameTimer(20f);
        t.addTime(5f);
        assertEquals(25f, t.getRemaining());
    }

    @Test
    void zeroDurationRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new GameTimer(0f));
    }

    @Test
    void nonFiniteDurationRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new GameTimer(Float.NaN));
    }

    @Test
    void secondsAreZeroPadded() {
        assertEquals("Time Remaining: 1:05",
                new GameTimer(65f).format());
    }

    @Test
    void fractionalSecondDoesNotDisplayPrematureZero() {
        assertEquals("Time Remaining: 0:01",
                new GameTimer(0.5f).format());
    }
}
