package uk.ac.york.eng1.goosepatrol.score;

/**
 * Immutable snapshot of a completed round.
 * A2: introduced for scoring and achievement evaluation.
 */
public record RoundStats(
        boolean won,
        int remainingSeconds,
        int geeseSatisfied,
        int wavesCompleted,
        int eventsTriggered,
        int itemsUsed
) {
    public RoundStats {
        if (remainingSeconds < 0 || remainingSeconds > 300
                || geeseSatisfied < 0
                || wavesCompleted < 0
                || eventsTriggered < 0
                || itemsUsed < 0) {
            throw new IllegalArgumentException(
                    "Invalid round statistics");
        }
    }
}
