package uk.ac.york.eng1.goosepatrol.score;

import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.achievement.Achievement;

import static org.junit.jupiter.api.Assertions.*;

class RoundResultTest {

    @Test
    void includesAchievementBonusInFinalScore() {
        RoundStats stats =
                new RoundStats(true, 180, 9, 3, 5, 10);

        RoundResult result =
                RoundResult.calculate(stats, 5, 0);

        assertTrue(result.achievements().contains(
                Achievement.EVENT_EXPLORER));

        assertTrue(result.achievements().contains(
                Achievement.SPEED_RUNNER));

        assertEquals(
                new ScoreCalculator().calculate(stats, 500),
                result.score());
    }

    @Test
    void calculatesCloseLossAchievement() {
        RoundStats stats =
                new RoundStats(false, 0, 8, 2, 1, 10);

        RoundResult result =
                RoundResult.calculate(stats, 5, 1);

        assertTrue(result.achievements().contains(
                Achievement.SO_CLOSE));
    }

    @Test
    void protectsAchievementCollection() {
        RoundStats stats =
                new RoundStats(true, 180, 9, 3, 5, 10);

        RoundResult result =
                RoundResult.calculate(stats, 5, 0);

        assertThrows(
                UnsupportedOperationException.class,
                () -> result.achievements().clear());
    }
}
