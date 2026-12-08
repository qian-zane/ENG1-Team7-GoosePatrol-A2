package uk.ac.york.eng1.goosepatrol;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.GdxNativesLoader;
import uk.ac.york.eng1.goosepatrol.audio.GameAudio;
import org.junit.jupiter.api.*;
import static org.mockito.Mockito.*;

class HUDCoverageTest {
    @Test
    void hudDisplaysWarningsAndDisposesResources() {
        GdxNativesLoader.load();
        Graphics previous = Gdx.graphics;
        Gdx.graphics = mock(Graphics.class);
        when(Gdx.graphics.getWidth()).thenReturn(1280);
        when(Gdx.graphics.getHeight()).thenReturn(720);

        try (
            var fonts = mockConstruction(BitmapFont.class);
            var shapes = mockConstruction(ShapeRenderer.class);
            var audio = mockStatic(GameAudio.class)
        ) {
            HUD hud = new HUD();
            SpriteBatch batch = mock(SpriteBatch.class);
            BitmapFont font = fonts.constructed().get(0);

            hud.draw(batch,100f,false,0,0);
            hud.draw(batch,30f,true,1,1);
            hud.draw(batch,29f,false,1,1);

            audio.verify(() -> GameAudio.playSound(
                "audio/honk.wav",1f),times(1));
            audio.verify(() -> GameAudio.playSound(
                "audio/eat.wav",1f),times(1));
            audio.verify(() -> GameAudio.playSound(
                "audio/event.wav",1f),times(1));

            verify(font).draw(eq(batch),eq("PAUSED"),
                anyFloat(),anyFloat());
            verify(font,times(2)).draw(eq(batch),eq("HURRY!"),
                anyFloat(),anyFloat());

            hud.draw(batch,40f,false,1,1);
            hud.draw(batch,20f,false,1,1);
            audio.verify(() -> GameAudio.playSound(
                "audio/honk.wav",1f),times(2));

            hud.resize(1280,720);
            hud.drawFeedBar(new OrthographicCamera(),100f,200f,0.5f);

            ShapeRenderer renderer = shapes.constructed().get(0);
            verify(renderer).rect(100f,240f,80f,12f);
            verify(renderer).rect(100f,240f,40f,12f);

            hud.playWin();
            hud.playLose();
            hud.playWave();

            audio.verify(() -> GameAudio.playSound("audio/win.wav",1f));
            audio.verify(() -> GameAudio.playSound("audio/lose.wav",1f));
            audio.verify(() -> GameAudio.playSound("audio/wave.wav",1f));

            hud.dispose();
            verify(font).dispose();
            verify(renderer).dispose();
        } finally {
            Gdx.graphics = previous;
        }
    }
}
