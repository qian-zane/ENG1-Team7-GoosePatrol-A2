package uk.ac.york.eng1.goosepatrol.mechanics;

/** A2: Player health, sprint stamina and damage cooldown. */
public final class PlayerVitals {

    public static final int MAX_HEALTH = 100;
    public static final float MAX_STAMINA = 100f;
    public static final float SPRINT_MULTIPLIER = 2.0f;

    private int health = MAX_HEALTH;
    private float stamina = MAX_STAMINA;
    private float damageCooldown;
    private float hitFlash;
    private float recoveryDelay;
    private boolean exhausted;
    private boolean sprinting;

    public void update(float delta, boolean sprintRequested,
                       boolean moving, boolean paused) {
        if (paused || isDead()) return;

        if (!Float.isFinite(delta) || delta < 0f) {
            throw new IllegalArgumentException("Invalid delta");
        }

        damageCooldown = Math.max(0f, damageCooldown - delta);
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

    public boolean takeDamage(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid damage");
        }

        if (damageCooldown > 0f || isDead()) return false;

        health = Math.max(0, health - amount);
        damageCooldown = 1.5f;
        hitFlash = 0.3f;

        if (isDead()) sprinting = false;

        return true;
    }

    /** A2: Restores health without exceeding maximum HP. */
    public void heal(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid healing amount");
        }

        if (!isDead()) {
            health += Math.min(amount, MAX_HEALTH - health);
        }
    }

    public int getHealth() {
        return health;
    }

    public float getStamina() {
        return stamina;
    }

    public boolean isDead() {
        return health == 0;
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
        return !isDead() && !exhausted && stamina > 0f;
    }

    public float getSpeedMultiplier() {
        return sprinting ? SPRINT_MULTIPLIER : 1f;
    }

    public void reset() {
        health = MAX_HEALTH;
        stamina = MAX_STAMINA;
        damageCooldown = 0f;
        hitFlash = 0f;
        recoveryDelay = 0f;
        exhausted = false;
        sprinting = false;
    }
}
