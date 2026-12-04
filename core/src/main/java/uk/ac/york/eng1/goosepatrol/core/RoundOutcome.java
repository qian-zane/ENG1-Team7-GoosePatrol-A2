package uk.ac.york.eng1.goosepatrol.core;

/**
 * A2: Determines round outcomes independently of rendering.
 */
public enum RoundOutcome {
    CONTINUE,
    VICTORY,
    OUT_OF_HEALTH,
    TIME_EXPIRED;

    public static RoundOutcome evaluate(
            boolean dead,
            boolean timeExpired,
            int currentWave,
            int totalWaves,
            int remainingGeese) {

        if (dead) {
            return OUT_OF_HEALTH;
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
