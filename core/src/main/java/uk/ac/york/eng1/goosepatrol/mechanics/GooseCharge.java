package uk.ac.york.eng1.goosepatrol.mechanics;

import java.util.Random;

/** A2: Telegraph, charge and recovery behaviour. */
public final class GooseCharge {

    public enum State {
        CHASE, WARNING, CHARGE, RECOVERY
    }

    public static final float TRIGGER_RANGE = 260f;
    public static final float WARNING_TIME = 1.0f;
    public static final float CHARGE_TIME = 0.8f;
    public static final float RECOVERY_TIME = 1.2f;
    public static final float SPEED_MULTIPLIER = 3.5f;
    public static final int PRESSURE = 20;


    private final uk.ac.york.eng1.goosepatrol.core.Difficulty difficulty;
    private final Random random;
    private State state = State.CHASE;

    private float elapsed;
    private float cooldown;
    private float directionX;
    private float directionY;
    private boolean pressureApplied;
    private boolean boss;

    public void setBoss(boolean boss) {
        this.boss = boss;
    }

    public GooseCharge(Random random) {

        this(random,
            uk.ac.york.eng1.goosepatrol.core.Difficulty.NORMAL);
    }

    public GooseCharge(Random random,
            uk.ac.york.eng1.goosepatrol.core.Difficulty difficulty) {
        this.difficulty = java.util.Objects.requireNonNull(difficulty);
        this.random = random;
        cooldown = nextCooldown();
    }

    private float nextCooldown() {
        return difficulty.chargeCooldown + random.nextFloat() * 4f;
    }

    public void update(float delta, boolean enabled,
                       float gooseX, float gooseY,
                       float playerX, float playerY) {

        if (!enabled) {
            cancel();
            return;
        }

        elapsed += delta;

        switch (state) {
            case CHASE -> {
                cooldown = Math.max(0f, cooldown - delta);

                float dx = playerX - gooseX;
                float dy = playerY - gooseY;
                float distance =
                        (float) Math.sqrt(dx * dx + dy * dy);

                if (cooldown <= 0f && distance > 0f
                        && distance <= TRIGGER_RANGE) {

                    directionX = dx / distance;
                    directionY = dy / distance;
                    pressureApplied = false;
                    transition(State.WARNING);
                }
            }

            case WARNING -> {
                if (elapsed >= WARNING_TIME) {
                    transition(State.CHARGE);
                }
            }

            case CHARGE -> {
                if (elapsed >= CHARGE_TIME) {
                    transition(State.RECOVERY);
                }
            }

            case RECOVERY -> {
                if (elapsed >= RECOVERY_TIME) {
                    cooldown = nextCooldown();
                    transition(State.CHASE);
                }
            }
        }
    }

    private void transition(State next) {
        state = next;
        elapsed = 0f;
    }

    public boolean tryApplyPressure(boolean inRange, PlayerVitals vitals) {
        if (state != State.CHARGE || pressureApplied || !inRange) {
            return false;
        }

        pressureApplied = true;
        boolean pressured = vitals.applyGoosePressure(difficulty.rushPressure * (boss ? 2 : 1));
        transition(State.RECOVERY);
        return pressured;
    }

    public void cancel() {
        if (state != State.CHASE) {
            cooldown = nextCooldown();
            transition(State.CHASE);
        }
    }

    public State getState() {
        return state;
    }

    public float getDirectionX() {
        return directionX;
    }

    public float getDirectionY() {
        return directionY;
    }

    public boolean wingsOpen() {
        return state == State.WARNING || state == State.CHARGE;
    }
}
