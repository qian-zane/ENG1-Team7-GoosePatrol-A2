package uk.ac.york.eng1.goosepatrol.audio;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AudioSettingsBoundaryTest {

    @Test
    void musicVolumeClampsToValidRange() {
        var settings = new AudioSettings();
        settings.setMusicVolume(-1f);
        assertEquals(0f, settings.getMusicVolume());
        settings.setMusicVolume(2f);
        assertEquals(1f, settings.getMusicVolume());
    }

    @Test
    void soundVolumeClampsToValidRange() {
        var settings = new AudioSettings();
        settings.setSoundVolume(-1f);
        assertEquals(0f, settings.getSoundVolume());
        settings.setSoundVolume(2f);
        assertEquals(1f, settings.getSoundVolume());
    }

    @Test
    void mutePreservesUserPreferences() {
        var settings = new AudioSettings();
        settings.setMusicVolume(0.4f);
        settings.setSoundVolume(0.7f);
        settings.toggleMute();
        assertEquals(0f, settings.effectiveMusicVolume());
        assertEquals(0f, settings.effectiveSoundVolume());
        settings.toggleMute();
        assertEquals(0.4f, settings.effectiveMusicVolume());
        assertEquals(0.7f, settings.effectiveSoundVolume());
    }

    @Test
    void invalidVolumesRejected() {
        var settings = new AudioSettings();
        assertThrows(IllegalArgumentException.class,
                () -> settings.setMusicVolume(Float.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> settings.setSoundVolume(Float.POSITIVE_INFINITY));
    }

    @Test
    void changingVolumeWhileMutedRemainsSilent() {
        var settings = new AudioSettings();
        settings.toggleMute();
        settings.setSoundVolume(0.8f);
        assertEquals(0f, settings.effectiveSoundVolume());
        settings.toggleMute();
        assertEquals(0.8f, settings.effectiveSoundVolume());
    }
}
