package uk.ac.york.eng1.goosepatrol.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoundPlayTimeTest {

    @Test
    void excludesPausedTime() {
        GameTimer timer = new GameTimer();
        timer.update(10f);
        timer.isPaused = false;
        timer.update(20f);
        timer.isPaused = true;
        timer.update(30f);
        timer.isPaused = false;
        timer.update(5f);
        assertEquals(25.0, timer.getElapsedSeconds(), 0.001);
    }

    @Test
    void timeAdjustmentsDoNotChangeElapsedTime() {
        GameTimer timer = new GameTimer();
        timer.isPaused = false;
        timer.update(30f);
        timer.addTime(20f);
        timer.addTime(-10f);
        assertEquals(30.0, timer.getElapsedSeconds(), 0.001);
    }

    @Test
    void resetClearsElapsedTime() {
        GameTimer timer = new GameTimer();
        timer.isPaused = false;
        timer.update(30f);
        timer.reset();
        assertEquals(0.0, timer.getElapsedSeconds(), 0.001);
    }

    @Test
    void doesNotCountBeyondExpiry() {
        GameTimer timer = new GameTimer(5f);
        timer.isPaused = false;
        timer.update(10f);
        timer.update(10f);
        assertEquals(5.0, timer.getElapsedSeconds(), 0.001);
    }
}
