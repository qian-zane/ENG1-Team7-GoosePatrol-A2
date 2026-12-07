package uk.ac.york.eng1.goosepatrol.mechanics;

/** A2: Player composure, sprint stamina and pressure cooldown. */
public final class PlayerVitals {

    public static final int MAX_COMPOSURE = 100;
    public static final float MAX_STAMINA = 100f;
    public static final float SPRINT_MULTIPLIER = 2.0f;

    private int composure = MAX_COMPOSURE;
    private float stamina = MAX_STAMINA;
    private float pressureCooldown;
    private float hitFlash;
    private float recoveryDelay;
    private boolean exhausted;
    private boolean sprinting;

    public void update(float delta, boolean sprintRequested,
                       boolean moving, boolean paused) {
        if (paused || isOverwhelmed()) return;

        if (!Float.isFinite(delta) || delta < 0f) {
            throw new IllegalArgumentException("Invalid delta");
        }

        pressureCooldown = Math.max(0f, pressureCooldown - delta);
        hitFlash = Math.max(0f, hitFlash - delta);

        sprinting = sprintRequested && moving
                && !exhausted && stamina > 0f;

        if (sprinting) {
            stamina = Math.max(0f, stamina - 25f * delta);
            recoveryDelay = 1f;

            if (stamina == 0f) {
                exhausted = true;
                sprinting = false;
            }
        } else {
            float recoveryTime =
                    Math.max(0f, delta - recoveryDelay);

            recoveryDelay =
                    Math.max(0f, recoveryDelay - delta);

            stamina = Math.min(MAX_STAMINA,
                    stamina + recoveryTime * 20f);

            if (stamina >= 25f) {
                exhausted = false;
            }
        }
    }

    public boolean applyPressure(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid pressure amount");
        }

        if (pressureCooldown > 0f || isOverwhelmed()) return false;

        return applyGoosePressure(amount);
    }

    /** Applies pressure from an independently timed goose attack. */
    public boolean applyGoosePressure(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid pressure amount");
        }
        if (isOverwhelmed()) return false;

        composure = Math.max(0, composure - amount);
        pressureCooldown = 1.5f;
        hitFlash = 0.3f;

        if (isOverwhelmed()) sprinting = false;

        return true;
    }

    /** A2: Restores composure without exceeding maximum composure. */
    public void restoreComposure(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid healing amount");
        }

        if (!isOverwhelmed()) {
            composure += Math.min(amount, MAX_COMPOSURE - composure);
        }
    }

    public int getComposure() {
        return composure;
    }

    public float getStamina() {
        return stamina;
    }

    public boolean isOverwhelmed() {
        return composure == 0;
    }

    public boolean isSprinting() {
        return sprinting;
    }

    public boolean isExhausted() {
        return exhausted;
    }

    public float getHitFlash() {
        return hitFlash;
    }


    /** Checks sprint availability before resolving movement. */
    public boolean canSprint() {
        return !isOverwhelmed() && !exhausted && stamina > 0f;
    }

    public float getSpeedMultiplier() {
        return sprinting ? SPRINT_MULTIPLIER : 1f;
    }

    public void reset() {
        composure = MAX_COMPOSURE;
        stamina = MAX_STAMINA;
        pressureCooldown = 0f;
        hitFlash = 0f;
        recoveryDelay = 0f;
        exhausted = false;
        sprinting = false;
    }
}
