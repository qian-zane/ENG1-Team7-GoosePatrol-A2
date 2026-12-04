package uk.ac.york.eng1.goosepatrol.audio;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AudioSettingsTest {

    @Test
    void defaultMusicVolume() {
        assertEquals(0.2f,
                new AudioSettings().getMusicVolume());
    }

    @Test
    void defaultSoundVolume() {
        assertEquals(0.15f,
                new AudioSettings().getSoundVolume());
    }

    @Test
    void musicAndSoundAreIndependent() {
        AudioSettings s = new AudioSettings();
        s.setMusicVolume(0.2f);
        assertEquals(0.15f, s.getSoundVolume());
    }

    @Test
    void clampsNegativeMusic() {
        AudioSettings s = new AudioSettings();
        s.setMusicVolume(-1f);
        assertEquals(0f, s.getMusicVolume());
    }

    @Test
    void clampsExcessSound() {
        AudioSettings s = new AudioSettings();
        s.setSoundVolume(2f);
        assertEquals(1f, s.getSoundVolume());
    }

    @Test
    void muteSilencesBothChannels() {
        AudioSettings s = new AudioSettings();
        s.toggleMute();
        assertEquals(0f, s.effectiveMusicVolume());
        assertEquals(0f, s.effectiveSoundVolume());
    }

    @Test
    void unmuteRestoresVolumes() {
        AudioSettings s = new AudioSettings();
        s.setMusicVolume(0.3f);
        s.setSoundVolume(0.6f);
        s.toggleMute();
        s.toggleMute();
        assertEquals(0.3f, s.effectiveMusicVolume());
        assertEquals(0.6f, s.effectiveSoundVolume());
    }

    @Test
    void rejectsInvalidVolume() {
        AudioSettings s = new AudioSettings();
        assertThrows(IllegalArgumentException.class,
                () -> s.setMusicVolume(Float.NaN));
    }
}
