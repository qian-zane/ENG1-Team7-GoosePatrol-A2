package uk.ac.york.eng1.goosepatrol.score;

import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.achievement.Achievement;
import uk.ac.york.eng1.goosepatrol.achievement.AchievementManager;
import uk.ac.york.eng1.goosepatrol.leaderboard.Leaderboard;
import uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardEntry;

import java.util.EnumSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class RoundBoundaryTest {

    private final ScoreCalculator calculator =
            new ScoreCalculator();

    private final AchievementManager manager =
            new AchievementManager();

    @Test
    void acceptsMaximumRemainingTime() {
        RoundStats stats =
                new RoundStats(true, 300, 0, 0, 0, 0);

        assertEquals(4000, calculator.calculate(stats, 0));
    }

    @Test
    void rejectsNegativeRemainingTime() {
        assertThrows(IllegalArgumentException.class,
                () -> new RoundStats(false, -1, 0, 0, 0, 0));
    }

    @Test
    void preventsIntegerOverflow() {
        RoundStats stats = new RoundStats(
                true, 300, Integer.MAX_VALUE,
                Integer.MAX_VALUE, Integer.MAX_VALUE, 0);

        assertEquals(Integer.MAX_VALUE,
                calculator.calculate(stats, Integer.MAX_VALUE));
    }

    @Test
    void losingRoundRetainsProgressPoints() {
        RoundStats stats =
                new RoundStats(false, 0, 2, 1, 1, 3);

        assertEquals(210, calculator.calculate(stats, 0));
    }

    @Test
    void speedRunnerNotUnlockedAt179Seconds() {
        RoundStats stats =
                new RoundStats(true, 179, 9, 3, 0, 0);

        assertFalse(manager.evaluate(stats, 5, 0)
                .contains(Achievement.SPEED_RUNNER));
    }

    @Test
    void losingRoundCannotUnlockSpeedRunner() {
        RoundStats stats =
                new RoundStats(false, 200, 0, 0, 0, 0);

        assertFalse(manager.evaluate(stats, 5, 2)
                .contains(Achievement.SPEED_RUNNER));
    }

    @Test
    void twoRemainingGeeseDoesNotUnlockSoClose() {
        RoundStats stats =
                new RoundStats(false, 0, 7, 2, 0, 0);

        assertFalse(manager.evaluate(stats, 5, 2)
                .contains(Achievement.SO_CLOSE));
    }

    @Test
    void repeatedEvaluationProducesSameAchievements() {
        RoundStats stats =
                new RoundStats(true, 180, 9, 3, 5, 10);

        assertEquals(manager.evaluate(stats, 5, 0),
                manager.evaluate(stats, 5, 0));
    }

    @Test
    void calculatesExactIntegratedRoundScore() {
        RoundStats stats =
                new RoundStats(true, 180, 9, 3, 5, 10);

        RoundResult result =
                RoundResult.calculate(stats, 5, 0);

        assertEquals(4125, result.score());
        assertEquals(Set.of(
                Achievement.EVENT_EXPLORER,
                Achievement.SPEED_RUNNER),
                result.achievements());
    }

    @Test
    void roundResultCopiesOriginalAchievementSet() {
        RoundStats stats =
                new RoundStats(true, 180, 9, 3, 5, 10);

        Set<Achievement> original =
                EnumSet.of(Achievement.SPEED_RUNNER);

        RoundResult result =
                new RoundResult(stats, original, 300);

        original.clear();

        assertEquals(Set.of(Achievement.SPEED_RUNNER),
                result.achievements());
    }

    @Test
    void equalFifthPlaceScoreDoesNotDisplaceExistingEntry() {
        Leaderboard board = new Leaderboard();

        for (int i = 1; i <= 5; i++) {
            board.submit("Player" + i, i * 100);
        }

        assertFalse(board.qualifies(100));
        assertFalse(board.submit("NewPlayer", 100));
        assertEquals("Player1",
                board.getEntries().get(4).name());
    }

    @Test
    void acceptsZeroScoreAndTwentyCharacterName() {
        Leaderboard board = new Leaderboard();
        String name = "A".repeat(20);

        assertTrue(board.submit(name, 0));
        assertEquals(new LeaderboardEntry(name, 0),
                board.getEntries().get(0));
    }
}
