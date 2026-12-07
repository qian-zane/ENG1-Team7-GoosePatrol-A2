package uk.ac.york.eng1.goosepatrol.score;

import java.util.Set;
import uk.ac.york.eng1.goosepatrol.achievement.Achievement;
import uk.ac.york.eng1.goosepatrol.achievement.AchievementManager;

/**
 * A2: Immutable result of a completed game round.
 */
public record RoundResult(
        RoundStats stats,
        Set<Achievement> achievements,
        int score,
        double elapsedSeconds) {

    public RoundResult(RoundStats stats,
                       Set<Achievement> achievements,
                       int score) {
        this(stats, achievements, score, 0);
    }

    public String formattedPlayTime() {
        long seconds = (long) elapsedSeconds;
        return String.format(java.util.Locale.ROOT,
                "%02d:%02d", seconds / 60, seconds % 60);
    }

    public RoundResult {
        achievements = Set.copyOf(achievements);

        if (stats == null || score < 0
                || !Double.isFinite(elapsedSeconds)
                || elapsedSeconds < 0) {
            throw new IllegalArgumentException(
                    "Invalid round result");
        }
    }

    public static RoundResult calculate(
            RoundStats stats,
            int totalEvents,
            int geeseRemaining) {
        return calculate(stats, totalEvents,
                geeseRemaining, false);
    }

    public static RoundResult calculate(
            RoundStats stats,
            int totalEvents,
            int geeseRemaining,
            boolean duckDiscovered) {

        AchievementManager manager =
                new AchievementManager();

        Set<Achievement> achievements =
                manager.evaluate(
                        stats, totalEvents, geeseRemaining, duckDiscovered);

        int bonus = manager.calculateBonus(achievements);

        int score = new ScoreCalculator()
                .calculate(stats, bonus);

        return new RoundResult(
                stats, achievements, score);
    }
}
