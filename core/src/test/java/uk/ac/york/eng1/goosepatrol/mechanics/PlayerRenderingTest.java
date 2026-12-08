package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.math.Matrix4;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PlayerRenderingTest {
    private PolygonRegion region(Texture texture) {
        return new PolygonRegion(
            new TextureRegion(texture,0,0,32,32),
            new float[]{0,0,32,0,32,32,0,32},
            new short[]{0,1,2,2,3,0});
    }

    @Test void visualScaleDoesNotChangeCollisionBounds() {
        Texture texture=mock(Texture.class);
        when(texture.getWidth()).thenReturn(64);
        when(texture.getHeight()).thenReturn(32);

        try(var batches=mockConstruction(PolygonSpriteBatch.class)) {
            Player p=new Player(region(texture));
            p.setBounds(100,200,32,32);
            p.draw(new Matrix4());

            var batch=batches.constructed().get(0);
            verify(batch).draw(any(TextureRegion.class),
                eq(93.6f),eq(200f),eq(44.8f),eq(44.8f));
            assertEquals(32f,p.getBoundingRectangle().width,0.001f);
            assertEquals(32f,p.getBoundingRectangle().height,0.001f);

            p.dispose();
            verify(batch).dispose();
        }
    }

    @Test void walkingSelectsSecondFrameAndFlipsLeft() {
        Texture texture=mock(Texture.class);
        when(texture.getWidth()).thenReturn(64);
        when(texture.getHeight()).thenReturn(32);

        try(var batches=mockConstruction(PolygonSpriteBatch.class)) {
            Player p=new Player(region(texture));
            p.setBounds(100,200,32,32);
            p.updateAnimation(0.15f,-2,0,false);
            p.draw(new Matrix4());

            var frame=org.mockito.ArgumentCaptor
                .forClass(TextureRegion.class);
            var batch=batches.constructed().get(0);
            verify(batch).draw(frame.capture(),
                anyFloat(),eq(200f),eq(-44.8f),eq(44.8f));
            assertEquals(32,frame.getValue().getRegionX());
            p.dispose();
        }
    }

    @Test void singleFrameTextureFallsBackSafely() {
        Texture texture=mock(Texture.class);
        when(texture.getWidth()).thenReturn(32);
        when(texture.getHeight()).thenReturn(32);

        try(var batches=mockConstruction(PolygonSpriteBatch.class)) {
            Player p=new Player(region(texture));
            p.updateAnimation(0.15f,2,0,false);
            p.draw(new Matrix4());

            var frame=org.mockito.ArgumentCaptor
                .forClass(TextureRegion.class);
            verify(batches.constructed().get(0)).draw(
                frame.capture(),anyFloat(),anyFloat(),
                anyFloat(),anyFloat());
            assertEquals(0,frame.getValue().getRegionX());
            p.dispose();
        }
    }
}
