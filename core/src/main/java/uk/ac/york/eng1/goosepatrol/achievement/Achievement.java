package uk.ac.york.eng1.goosepatrol.achievement;

/** A2: supported round achievements and score rewards. */
public enum Achievement {
    EVENT_EXPLORER(200),
    SO_CLOSE(100),
    SPEED_RUNNER(300),
    DUCK_DISCOVERER(250),
    SECRET_GARDEN_CONQUEROR(500);

    private final int bonus;

    Achievement(int bonus) {
        this.bonus = bonus;
    }

    /**
     * Returns the score bonus associated with this achievement.
     *
     * @return achievement score bonus
     */
    public int getBonus() {
        return bonus;
    }
}
