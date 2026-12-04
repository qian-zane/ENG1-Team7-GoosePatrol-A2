package uk.ac.york.eng1.goosepatrol.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoundOutcomeTest {

    @Test
    void firstWaveContinues() {
        assertEquals(RoundOutcome.CONTINUE,
                RoundOutcome.evaluate(false,false,1,3,2));
    }

    @Test
    void emptyFirstWaveDoesNotWin() {
        assertEquals(RoundOutcome.CONTINUE,
                RoundOutcome.evaluate(false,false,1,3,0));
    }

    @Test
    void emptySecondWaveDoesNotWin() {
        assertEquals(RoundOutcome.CONTINUE,
                RoundOutcome.evaluate(false,false,2,3,0));
    }

    @Test
    void finalWaveWithRemainingGooseContinues() {
        assertEquals(RoundOutcome.CONTINUE,
                RoundOutcome.evaluate(false,false,3,3,1));
    }

    @Test
    void clearingFinalWaveWins() {
        assertEquals(RoundOutcome.VICTORY,
                RoundOutcome.evaluate(false,false,3,3,0));
    }

    @Test
    void deathOverridesVictory() {
        assertEquals(RoundOutcome.OUT_OF_HEALTH,
                RoundOutcome.evaluate(true,false,3,3,0));
    }

    @Test
    void deathOverridesTimeout() {
        assertEquals(RoundOutcome.OUT_OF_HEALTH,
                RoundOutcome.evaluate(true,true,3,3,0));
    }

    @Test
    void timeoutPreventsVictory() {
        assertEquals(RoundOutcome.TIME_EXPIRED,
                RoundOutcome.evaluate(false,true,3,3,0));
    }

    @Test
    void timeoutDuringFirstWaveLoses() {
        assertEquals(RoundOutcome.TIME_EXPIRED,
                RoundOutcome.evaluate(false,true,1,3,2));
    }

    @Test
    void victoryIsFinished() {
        assertTrue(RoundOutcome.VICTORY.isFinished());
        assertTrue(RoundOutcome.VICTORY.isVictory());
    }

    @Test
    void deathIsFinishedButNotVictory() {
        assertTrue(RoundOutcome.OUT_OF_HEALTH.isFinished());
        assertFalse(RoundOutcome.OUT_OF_HEALTH.isVictory());
    }

    @Test
    void timeoutIsFinishedButNotVictory() {
        assertTrue(RoundOutcome.TIME_EXPIRED.isFinished());
        assertFalse(RoundOutcome.TIME_EXPIRED.isVictory());
    }

    @Test
    void continuingRoundIsNotFinished() {
        assertFalse(RoundOutcome.CONTINUE.isFinished());
        assertFalse(RoundOutcome.CONTINUE.isVictory());
    }
}
