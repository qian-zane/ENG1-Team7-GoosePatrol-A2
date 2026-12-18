// A2: Modified inherited source; original A1 code retained in Git history.
package uk.ac.york.eng1.goosepatrol.core;

/** 5-minute countdown, advanced by frame delta so it freezes when not updated. */
public class GameTimer {

    public static final float DEFAULT_DURATION = 5f * 60f;
    public float duration = DEFAULT_DURATION;
    public float timeRemaining = DEFAULT_DURATION;
    public boolean isPaused = true;
    private double elapsedSeconds;

    public double getElapsedSeconds() {
        return elapsedSeconds;
    }

    public GameTimer() {
        this(DEFAULT_DURATION);
    }

    public GameTimer(float durationSeconds) {
        if (!Float.isFinite(durationSeconds) || durationSeconds <= 0) {
            throw new IllegalArgumentException("Duration must be positive and finite");
        } else {
            this.timeRemaining = this.duration = durationSeconds;

        }
    }

    /** Counts down by delta. Only called while RUNNING. */
    public void update(float delta) {
        if (this.isPaused) {
            return;
        }
        if (!Float.isFinite(delta) || delta < 0f) {
            throw new IllegalArgumentException("Invalid delta");
        }
        elapsedSeconds += Math.min(delta, Math.max(0f, timeRemaining));
        this.timeRemaining = Math.max(0f, this.timeRemaining - delta);
    }

    /** Resets to the full duration. */
    public void reset() {
        this.timeRemaining = this.duration;
        elapsedSeconds = 0;
    }

    public void addTime(float timeAdded) {
        if (!Float.isFinite(timeAdded)) {
            throw new IllegalArgumentException("Invalid time adjustment");
        }

        float adjusted = this.timeRemaining + timeAdded;

        if (!Float.isFinite(adjusted)) {
            throw new IllegalArgumentException("Time adjustment overflow");
        }

        this.timeRemaining = Math.max(0f, adjusted);
    }

    public boolean isFinished() {
        return this.timeRemaining <= 0;
    }

    public float getRemaining() {
        return this.timeRemaining;
    }

    /** Remaining time as "m:ss" for the HUD. */
    public String format() {
        int seconds = (int) Math.ceil(Math.max(0f, timeRemaining));
        return String.format(java.util.Locale.ROOT,
                "Time Remaining: %d:%02d", seconds / 60, seconds % 60);
    }
}
