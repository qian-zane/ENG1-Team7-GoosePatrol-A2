package uk.ac.york.eng1.goosepatrol.audio;

/** A2: Session-level music and sound preferences. */
public final class AudioSettings {

    private float musicVolume = 0.2f;
    private float soundVolume = 0.15f;
    private boolean muted;

    private static float clamp(float value) {
        if (!Float.isFinite(value)) {
            throw new IllegalArgumentException("Invalid volume");
        }
        return Math.max(0f, Math.min(1f, value));
    }

    public void setMusicVolume(float value) {
        musicVolume = clamp(value);
    }

    public void setSoundVolume(float value) {
        soundVolume = clamp(value);
    }

    public float getMusicVolume() {
        return musicVolume;
    }

    public float getSoundVolume() {
        return soundVolume;
    }

    /**
     * Reports whether audio is currently muted.
     *
     * @return current mute state
     */
    public boolean isMuted() {
        return muted;
    }

    public void toggleMute() {
        muted = !muted;
    }

    /**
     * Returns the effective music volume.
     *
     * @return music volume after mute handling
     */
    public float effectiveMusicVolume() {
        return muted ? 0f : musicVolume;
    }

    /**
     * Returns the effective sound-effects volume.
     *
     * @return sound volume after mute handling
     */
    public float effectiveSoundVolume() {
        return muted ? 0f : soundVolume;
    }
}
