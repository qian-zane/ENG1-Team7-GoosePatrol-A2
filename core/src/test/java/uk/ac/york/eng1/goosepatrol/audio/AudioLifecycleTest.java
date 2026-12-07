package uk.ac.york.eng1.goosepatrol.audio;

import com.badlogic.gdx.*;
import com.badlogic.gdx.audio.*;
import com.badlogic.gdx.files.FileHandle;
import org.junit.jupiter.api.*;
import static org.mockito.Mockito.*;

class AudioLifecycleTest {
    Audio oldAudio;
    Files oldFiles;
    GameAudio audio;
    Music music;
    Sound sound;

    @BeforeEach
    void setup() {
        oldAudio = Gdx.audio;
        oldFiles = Gdx.files;
        Gdx.audio = mock(Audio.class);
        Gdx.files = mock(Files.class);
        music = mock(Music.class);
        sound = mock(Sound.class);
        when(Gdx.files.internal(anyString()))
            .thenAnswer(i -> new FileHandle((String)i.getArgument(0)));
        when(Gdx.audio.newMusic(any())).thenReturn(music);
        when(Gdx.audio.newSound(any())).thenReturn(sound);
        audio = new GameAudio();
    }

    @AfterEach
    void cleanup() {
        audio.dispose();
        Gdx.audio = oldAudio;
        Gdx.files = oldFiles;
    }

    @Test
    void initialisationStartsLoopingMusic() {
        audio.initialise();
        verify(music).setLooping(true);
        verify(music).setVolume(0.2f);
        verify(music).play();
    }

    @Test
    void pauseAndResumeControlMusic() {
        audio.initialise();
        clearInvocations(music);
        audio.pause();
        audio.resume();
        verify(music).pause();
        verify(music).play();
    }

    @Test
    void musicVolumeChangesAreApplied() {
        audio.initialise();
        audio.getSettings().setMusicVolume(0.7f);
        audio.refresh();
        verify(music).setVolume(0.7f);
    }

    @Test
    void muteStopsSoundAndSilencesMusic() {
        audio.initialise();
        GameAudio.playSound("audio/eat.wav",1f);
        audio.getSettings().toggleMute();
        audio.refresh();
        verify(sound).stop();
        verify(music).setVolume(0f);
        clearInvocations(sound);
        GameAudio.playSound("audio/honk.wav",1f);
        verifyNoInteractions(sound);
    }

    @Test
    void soundVolumeIsScaled() {
        audio.initialise();
        audio.getSettings().setSoundVolume(0.5f);
        GameAudio.playSound("audio/wave.wav",0.4f);
        verify(sound).play(0.2f);
    }

    @Test
    void zeroVolumeDoesNotLoadSound() {
        audio.initialise();
        audio.getSettings().setSoundVolume(0f);
        GameAudio.playSound("audio/wave.wav",1f);
        verify(Gdx.audio,never()).newSound(any());
    }

    @Test
    void resourcesAreReleased() {
        audio.initialise();
        GameAudio.playSound("audio/win.wav",1f);
        audio.dispose();
        verify(sound).dispose();
        verify(music).dispose();
        clearInvocations(sound,music);
        GameAudio.playSound("audio/wave.wav",1f);
        audio.pause();
        audio.resume();
        verifyNoInteractions(sound,music);
    }

    @Test
    void uninitialisedLifecycleIsSafe() {
        audio.pause();
        audio.resume();
        audio.refresh();
        audio.dispose();
        verifyNoInteractions(music,sound);
    }
}
