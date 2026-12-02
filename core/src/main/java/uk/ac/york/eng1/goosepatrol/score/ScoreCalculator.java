package uk.ac.york.eng1.goosepatrol.score;

/**
 * Calculates a round score independently of rendering.
 * A2: introduced to support FR_SCORE.
 */
public final class ScoreCalculator {

    private static final int WIN_BONUS = 1000;
    private static final int TIME_POINTS = 10;
    private static final int GOOSE_POINTS = 50;
    private static final int WAVE_POINTS = 100;
    private static final int EVENT_POINTS = 25;
    private static final int ITEM_COST = 5;

    public int calculate(RoundStats stats, int achievementBonus) {
        if (achievementBonus < 0) {
            throw new IllegalArgumentException(
                    "Achievement bonus cannot be negative");
        }

        long score = stats.won()
                ? WIN_BONUS + (long) stats.remainingSeconds() * TIME_POINTS
                : 0;

        score += (long) stats.geeseSatisfied() * GOOSE_POINTS;
        score += (long) stats.wavesCompleted() * WAVE_POINTS;
        score += (long) stats.eventsTriggered() * EVENT_POINTS;
        score -= (long) stats.itemsUsed() * ITEM_COST;
        score += achievementBonus;

        return (int) Math.min(Integer.MAX_VALUE, Math.max(0L, score));
    }
}
