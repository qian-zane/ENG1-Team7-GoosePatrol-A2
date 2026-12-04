package uk.ac.york.eng1.goosepatrol.mechanics;

/** A2: Timed, avoidable goose attack with a warning phase. */
public final class GooseAttack {

    public static final float WINDUP = 0.6f;
    public static final float RANGE = 12f;
    public static final int DAMAGE = 10;


    private final uk.ac.york.eng1.goosepatrol.core.Difficulty difficulty;

    public GooseAttack() {
        this(uk.ac.york.eng1.goosepatrol.core.Difficulty.NORMAL);
    }

    public GooseAttack(
            uk.ac.york.eng1.goosepatrol.core.Difficulty difficulty) {
        this.difficulty = java.util.Objects.requireNonNull(difficulty);
    }

    private float elapsed;
    private boolean warning;

    public boolean update(float delta, boolean inRange,
                          boolean enabled, PlayerVitals vitals) {

        if (!enabled || !inRange || vitals.isDead()) {
            reset();
            return false;
        }

        if (!warning) {
            warning = true;
            elapsed = 0f;
            return false;
        }

        elapsed += delta;

        if (elapsed >= difficulty.windup) {
            reset();
            return vitals.takeDamage(difficulty.attackDamage);
        }

        return false;
    }

    public boolean isWarning() {
        return warning;
    }

    public float getProgress() {
        return Math.min(1f, elapsed / difficulty.windup);
    }

    public void reset() {
        elapsed = 0f;
        warning = false;
    }

    public static boolean withinRange(
            float ax, float ay, float aw, float ah,
            float bx, float by, float bw, float bh) {

        float dx = Math.max(0f,
                Math.max(ax - (bx + bw), bx - (ax + aw)));

        float dy = Math.max(0f,
                Math.max(ay - (by + bh), by - (ay + ah)));

        return dx * dx + dy * dy <= RANGE * RANGE;
    }
}
