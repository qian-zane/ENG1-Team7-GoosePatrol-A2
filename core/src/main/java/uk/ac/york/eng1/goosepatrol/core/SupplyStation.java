// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.core;

/** Active-play resupply interaction with interruption and cooldown. */
public final class SupplyStation {
    public static final float HOLD_SECONDS = 3f;
    public static final float COOLDOWN_SECONDS = 20f;
    public static final float RANGE = 80f;
    public static final int OATS = 5;
    public static final int BREAD = 2;

    private float progress;
    private float cooldown;

    public boolean update(float delta, boolean held,
            boolean nearby, boolean moving, boolean attacked) {
        cooldown = Math.max(0f, cooldown - delta);

        if (cooldown > 0f || !held || !nearby
                || moving || attacked) {
            progress = 0f;
            return false;
        }

        progress += delta;

        if (progress >= HOLD_SECONDS) {
            progress = 0f;
            cooldown = COOLDOWN_SECONDS;
            return true;
        }
        return false;
    }

    public void cancel() {
        progress = 0f;
    }

    public float progress() {
        return progress / HOLD_SECONDS;
    }

    public float cooldown() {
        return cooldown;
    }
}
