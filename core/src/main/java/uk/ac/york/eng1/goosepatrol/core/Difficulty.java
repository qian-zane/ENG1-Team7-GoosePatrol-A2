package uk.ac.york.eng1.goosepatrol.core;

/** A2: Centralised difficulty and gameplay balance settings. */
public enum Difficulty {
    EASY(0.90f, 5, 10, 0.9f, 10f, 6),
    NORMAL(1.10f, 10, 20, 0.6f, 6f, 10),
    HARD(1.35f, 15, 25, 0.45f, 4f, 15);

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
