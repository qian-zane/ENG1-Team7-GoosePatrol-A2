package uk.ac.york.eng1.goosepatrol.score;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ScoreCalculatorTest {

    private final ScoreCalculator calculator = new ScoreCalculator();

    @Test
    void calculatesWinningScore() {
        RoundStats stats = new RoundStats(
                true, 120, 20, 3, 5, 15);

        assertEquals(3750, calculator.calculate(stats, 200));
    }

    @Test
    void lossDoesNotReceiveVictoryOrTimeBonus() {
        RoundStats stats = new RoundStats(
                false, 120, 0, 0, 0, 0);

        assertEquals(0, calculator.calculate(stats, 0));
    }

    @Test
    void scoreCannotBeNegative() {
        RoundStats stats = new RoundStats(
                false, 0, 0, 0, 0, 100);

        assertEquals(0, calculator.calculate(stats, 0));
    }

    @Test
    void fasterVictoryReceivesHigherScore() {
        RoundStats fast = new RoundStats(
                true, 200, 20, 3, 2, 10);

        RoundStats slow = new RoundStats(
                true, 100, 20, 3, 2, 10);

        assertTrue(calculator.calculate(fast, 0)
                > calculator.calculate(slow, 0));
    }

    @Test
    void efficientItemUseReceivesHigherScore() {
        RoundStats efficient = new RoundStats(
                true, 100, 20, 3, 2, 5);

        RoundStats inefficient = new RoundStats(
                true, 100, 20, 3, 2, 20);

        assertTrue(calculator.calculate(efficient, 0)
                > calculator.calculate(inefficient, 0));
    }

    @Test
    void rejectsInvalidStatistics() {
        assertThrows(IllegalArgumentException.class,
                () -> new RoundStats(true, 301, 0, 0, 0, 0));

        assertThrows(IllegalArgumentException.class,
                () -> new RoundStats(false, 0, -1, 0, 0, 0));
    }

    @Test
    void rejectsNegativeAchievementBonus() {
        RoundStats stats = new RoundStats(
                true, 100, 10, 1, 0, 5);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(stats, -1));
    }
}
