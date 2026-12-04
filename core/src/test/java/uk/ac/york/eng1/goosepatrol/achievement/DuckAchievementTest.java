package uk.ac.york.eng1.goosepatrol.achievement;

import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.score.*;

import static org.junit.jupiter.api.Assertions.*;

class DuckAchievementTest {

    private final RoundStats stats =
            new RoundStats(true, 100, 10, 3, 1, 5);

    @Test
    void discoveryUnlocksAchievement() {
        var result = RoundResult.calculate(
                stats, 5, 0, true);

        assertTrue(result.achievements()
                .contains(Achievement.DUCK_DISCOVERER));
    }

    @Test
    void undiscoveredDuckDoesNotUnlockAchievement() {
        var result = RoundResult.calculate(
                stats, 5, 0, false);

        assertFalse(result.achievements()
                .contains(Achievement.DUCK_DISCOVERER));
    }

    @Test
    void discoveryAddsExactly250Points() {
        var normal = RoundResult.calculate(
                stats, 5, 0, false);

        var discovered = RoundResult.calculate(
                stats, 5, 0, true);

        assertEquals(250,
                discovered.score() - normal.score());
    }

    @Test
    void legacyCalculationRemainsCompatible() {
        assertEquals(
                RoundResult.calculate(stats, 5, 0),
                RoundResult.calculate(stats, 5, 0, false));
    }

    @Test
    void discoveryCanBeRewardedAfterDefeat() {
        var lost = new RoundStats(
                false, 0, 5, 1, 1, 5);

        var result = RoundResult.calculate(
                lost, 5, 5, true);

        assertTrue(result.achievements()
                .contains(Achievement.DUCK_DISCOVERER));
    }
}
