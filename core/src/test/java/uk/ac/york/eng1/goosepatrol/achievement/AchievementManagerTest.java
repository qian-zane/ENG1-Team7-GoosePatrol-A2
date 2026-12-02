package uk.ac.york.eng1.goosepatrol.achievement;

import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.score.RoundStats;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class AchievementManagerTest {

    private final AchievementManager manager =
            new AchievementManager();

    @Test
    void unlocksExplorerWhenAllEventsTriggered() {
        RoundStats stats =
                new RoundStats(true, 100, 9, 3, 5, 10);

        assertTrue(manager.evaluate(stats, 5, 0)
                .contains(Achievement.EVENT_EXPLORER));
    }

    @Test
    void doesNotUnlockExplorerForIncompleteEvents() {
        RoundStats stats =
                new RoundStats(true, 100, 9, 3, 4, 10);

        assertFalse(manager.evaluate(stats, 5, 0)
                .contains(Achievement.EVENT_EXPLORER));
    }

    @Test
    void zeroEventsDoesNotUnlockExplorer() {
        RoundStats stats =
                new RoundStats(false, 0, 0, 0, 0, 0);

        assertFalse(manager.evaluate(stats, 0, 2)
                .contains(Achievement.EVENT_EXPLORER));
    }

    @Test
    void unlocksCloseLoss() {
        RoundStats stats =
                new RoundStats(false, 0, 8, 2, 2, 10);

        assertTrue(manager.evaluate(stats, 5, 1)
                .contains(Achievement.SO_CLOSE));
    }

    @Test
    void unlocksFastVictoryAtBoundary() {
        RoundStats stats =
                new RoundStats(true, 180, 9, 3, 2, 10);

        assertTrue(manager.evaluate(stats, 5, 0)
                .contains(Achievement.SPEED_RUNNER));
    }

    @Test
    void calculatesCombinedBonus() {
        assertEquals(500, manager.calculateBonus(Set.of(
                Achievement.EVENT_EXPLORER,
                Achievement.SPEED_RUNNER)));
    }

    @Test
    void rejectsInvalidInputs() {
        RoundStats stats =
                new RoundStats(false, 0, 0, 0, 0, 0);

        assertThrows(IllegalArgumentException.class,
                () -> manager.evaluate(stats, -1, 0));
    }
}
