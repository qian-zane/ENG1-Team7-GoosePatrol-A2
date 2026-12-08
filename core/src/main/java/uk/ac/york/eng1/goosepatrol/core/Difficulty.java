package uk.ac.york.eng1.goosepatrol.core;

/** A2: Centralised difficulty and gameplay balance settings. */
public enum Difficulty {
    EASY(0.90f, 5, 10, 0.9f, 10f, 6),
    NORMAL(1.10f, 10, 20, 0.6f, 6f, 10),
    HARD(1.35f, 15, 25, 0.45f, 4f, 15);

    /** Number of waves in this difficulty. */
    public int totalWaves() {
        return switch (this) {
            case EASY -> 3;
            case NORMAL -> 4;
            case HARD -> 5;
        };
    }

    /** Number of geese in a wave, including the final boss. */
    public int geeseInWave(int wave) {
        if (wave < 1 || wave > totalWaves()) {
            throw new IllegalArgumentException("Invalid wave");
        }
        return wave + (this == HARD ? 3 : 2);
    }

    public final float gooseSpeed;
    public final int approachPressure;
    public final int rushPressure;
    public final float windup;
    public final float chargeCooldown;

    /** Feeding actions required to satisfy the boss. */
    public final int bossFeeds;

    Difficulty(float gooseSpeed, int approachPressure,
               int rushPressure, float windup,
               float chargeCooldown, int bossFeeds) {
        this.gooseSpeed = gooseSpeed;
        this.approachPressure = approachPressure;
        this.rushPressure = rushPressure;
        this.windup = windup;
        this.chargeCooldown = chargeCooldown;
        this.bossFeeds = bossFeeds;
    }
}
