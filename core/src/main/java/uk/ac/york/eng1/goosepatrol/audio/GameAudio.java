package uk.ac.york.eng1.goosepatrol.audio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

/** A2: Owns the shared looping background music. */
public final class GameAudio {

    private final AudioSettings settings =
            new AudioSettings();

    private Music music;

    private static GameAudio active;

    private final java.util.Map<String,
            com.badlogic.gdx.audio.Sound> sounds =
                    new java.util.HashMap<>();

    private final java.util.Map<String, Long> lastPlayed =
            new java.util.HashMap<>();

    public static void playSound(String path, float volume) {
        if (active == null) return;

        float actual = Math.max(0f, Math.min(1f,
                volume * active.settings.effectiveSoundVolume()));

        if (actual <= 0f) return;

        long now = System.nanoTime();

        long interval = path.endsWith("eat.wav")
                ? 180_000_000L : 120_000_000L;

        Long previous = active.lastPlayed.get(path);

        if (previous != null && now - previous < interval) {
            return;
        }

        active.lastPlayed.put(path, now);


        active.sounds.computeIfAbsent(path,
                key -> Gdx.audio.newSound(
                        Gdx.files.internal(key))).play(actual);
    }


    public void initialise() {
        active = this;
        music = Gdx.audio.newMusic(
                Gdx.files.internal("audio/background.wav"));
        music.setLooping(true);
        refresh();
        music.play();
    }

    public AudioSettings getSettings() {
        return settings;
    }

    public void refresh() {
        if (settings.isMuted()
                || settings.getSoundVolume() == 0f) {
            for (var sound : sounds.values()) {
                sound.stop();
            }
        }

        if (music != null) {
            music.setVolume(
                    settings.effectiveMusicVolume());
        }
    }

    public void pause() {
        if (music != null) music.pause();
    }

    public void resume() {
        if (music != null) music.play();
    }

    public void dispose() {
        for (var sound : sounds.values()) {
            sound.dispose();
        }
        sounds.clear();
        if (active == this) active = null;

        if (music != null) {
            music.dispose();
            music = null;
        }
    }
}
