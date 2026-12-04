package uk.ac.york.eng1.goosepatrol.core;

/**
 * A2: Determines round outcomes independently of rendering.
 */
public enum RoundOutcome {
    CONTINUE,
    VICTORY,
    OVERWHELMED,
    TIME_EXPIRED;

    public static RoundOutcome evaluate(
            boolean overwhelmed,
            boolean timeExpired,
            int currentWave,
            int totalWaves,
            int remainingGeese) {

        if (overwhelmed) {
            return OVERWHELMED;
        }

        if (timeExpired) {
            return TIME_EXPIRED;
        }

        if (currentWave >= totalWaves
                && remainingGeese == 0) {
            return VICTORY;
        }

        return CONTINUE;
    }

    public boolean isFinished() {
        return this != CONTINUE;
    }

    public boolean isVictory() {
        return this == VICTORY;
    }
}
