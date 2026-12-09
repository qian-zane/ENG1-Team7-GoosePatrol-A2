package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.GdxNativesLoader;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TacticalOverlayRegressionTest {

    static { GdxNativesLoader.load(); }

    @Test void projectionPreservesRelativePosition() {
        assertEquals(60f,TacticalOverlay.project(800,1600,120),0.001f);
        assertEquals(48f,TacticalOverlay.project(640,1280,96),0.001f);
    }

    @Test void projectionClampsOutsideWorld() {
        assertEquals(0f,TacticalOverlay.project(-50,1600,120));
        assertEquals(120f,TacticalOverlay.project(1700,1600,120));
    }

    @Test void invalidDimensionsAreRejected() {
        assertThrows(IllegalArgumentException.class,
            () -> TacticalOverlay.project(10,0,120));
        assertThrows(IllegalArgumentException.class,
            () -> TacticalOverlay.project(10,-1,120));
        assertThrows(IllegalArgumentException.class,
            () -> TacticalOverlay.project(10,1600,-1));
    }

    @Test void obstacleProjectionPreservesGeometry() {
        Rectangle r=TacticalOverlay.projectBounds(
            new Rectangle(400,320,800,640),
            1600,1280,120,96);
        assertEquals(30f,r.x,0.001f);
        assertEquals(24f,r.y,0.001f);
        assertEquals(60f,r.width,0.001f);
        assertEquals(48f,r.height,0.001f);
    }

    @Test void obstacleProjectionClipsWorldEdges() {
        Rectangle r=TacticalOverlay.projectBounds(
            new Rectangle(1520,1200,160,160),
            1600,1280,120,96);
        assertEquals(114f,r.x,0.001f);
        assertEquals(90f,r.y,0.001f);
        assertEquals(6f,r.width,0.001f);
        assertEquals(6f,r.height,0.001f);
    }

    @Test void radarDrawsObstacleAtProjectedLocation() {
        try(var textures=mockConstruction(Texture.class)) {
            var overlay=new TacticalOverlay();
            var batch=mock(SpriteBatch.class);
            var font=mock(BitmapFont.class);
            overlay.drawMap(batch,font,20,220,120,96,1600,1280,
                new Rectangle(800,640,32,32),
                List.of(),List.of(),
                List.of(new Rectangle(400,320,800,640)),null,0);

            verify(batch).draw(textures.constructed().get(0),
                50f,244f,60f,48f);
            overlay.dispose();
            verify(textures.constructed().get(0)).dispose();
        }
    }

    @Test void radarMarkersRemainInsideBoundary() {
        try(var textures=mockConstruction(Texture.class)) {
            var overlay=new TacticalOverlay();
            var batch=mock(SpriteBatch.class);
            var font=mock(BitmapFont.class);
            overlay.drawMap(batch,font,20,220,120,96,1600,1280,
                new Rectangle(-100,-100,32,32),
                List.of(new Rectangle(1700,1400,38,44)),
                List.of(new Rectangle(-100,-100,32,32)));

            Texture pixel=textures.constructed().get(0);
            verify(batch).draw(pixel,20f,220f,7f,7f);
            verify(batch).draw(pixel,135f,311f,5f,5f);
            verify(batch).draw(pixel,20f,220f,5f,5f);
            overlay.dispose();
        }
    }

    @Test void availableSupplyDisplaysReadyStatus() {
        try(var textures=mockConstruction(Texture.class)) {
            var overlay=new TacticalOverlay();
            var batch=mock(SpriteBatch.class);
            var font=mock(BitmapFont.class);
            overlay.drawMap(batch,font,20,220,120,96,1600,1280,
                new Rectangle(800,640,32,32),
                List.of(),List.of(),List.of(),
                new Rectangle(96,1100,48,40),0);

            verify(font).draw(batch,"Supply: ready",20f,195f);
            overlay.dispose();
        }
    }

    @Test void supplyCooldownRoundsUpRemainingSeconds() {
        try(var textures=mockConstruction(Texture.class)) {
            var overlay=new TacticalOverlay();
            var batch=mock(SpriteBatch.class);
            var font=mock(BitmapFont.class);
            overlay.drawMap(batch,font,20,220,120,96,1600,1280,
                new Rectangle(800,640,32,32),
                List.of(),List.of(),List.of(),
                new Rectangle(96,1100,48,40),4.2f);

            verify(font).draw(batch,"Supply: 5s",20f,195f);
            overlay.dispose();
        }
    }

    @Test void absentSupplyDoesNotDisplayCooldown() {
        try(var textures=mockConstruction(Texture.class)) {
            var overlay=new TacticalOverlay();
            var batch=mock(SpriteBatch.class);
            var font=mock(BitmapFont.class);
            overlay.drawMap(batch,font,20,220,120,96,1600,1280,
                new Rectangle(800,640,32,32),
                List.of(),List.of());

            verify(font,never()).draw(eq(batch),
                startsWith("Supply:"),anyFloat(),anyFloat());
            overlay.dispose();
        }
    }

    @Test void chargeWarningDrawsDashedArrow() {
        try(var textures=mockConstruction(Texture.class)) {
            var overlay=new TacticalOverlay();
            var batch=mock(SpriteBatch.class);
            overlay.drawChargeWarning(batch,100,100,1,0,200);

            verify(batch,times(10)).draw(
                eq(textures.constructed().get(0)),
                anyFloat(),anyFloat(),anyFloat(),anyFloat(),
                anyFloat(),anyFloat(),anyFloat(),anyFloat(),
                anyFloat(),anyInt(),anyInt(),anyInt(),anyInt(),
                anyBoolean(),anyBoolean());

            verify(batch,times(10)).setColor(Color.WHITE);
            overlay.dispose();
        }
    }

    @Test void outOfRangeTargetDisplaysWarning() {
        try(var textures=mockConstruction(Texture.class)) {
            var overlay=new TacticalOverlay();
            var batch=mock(SpriteBatch.class);
            var font=mock(BitmapFont.class);
            overlay.drawTargeting(batch,font,
                100,100,400,100,220,70,false);

            verify(font).draw(batch,"Move closer",350f,125f,
                100f,com.badlogic.gdx.utils.Align.center,false);
            verify(font).setColor(Color.WHITE);
            overlay.dispose();
        }
    }

    @Test void validTargetDoesNotDisplayWarning() {
        try(var textures=mockConstruction(Texture.class)) {
            var overlay=new TacticalOverlay();
            var batch=mock(SpriteBatch.class);
            var font=mock(BitmapFont.class);
            overlay.drawTargeting(batch,font,
                100,100,150,100,220,70,true);

            verifyNoInteractions(font);
            overlay.dispose();
        }
    }

    @Test void feedingProgressCannotExceedFullWidth() {
        try(var textures=mockConstruction(Texture.class)) {
            var overlay=new TacticalOverlay();
            var batch=mock(SpriteBatch.class);
            overlay.drawFeedingProgress(batch,
                new Rectangle(100,100,38,44),2f);

            verify(batch,times(2)).draw(
                textures.constructed().get(0),100f,167f,38f,5f);
            overlay.dispose();
        }
    }

    @Test void negativeFeedingProgressClampsToZero() {
        try(var textures=mockConstruction(Texture.class)) {
            var overlay=new TacticalOverlay();
            var batch=mock(SpriteBatch.class);
            overlay.drawFeedingProgress(batch,
                new Rectangle(100,100,38,44),-1f);

            verify(batch).draw(
                textures.constructed().get(0),100f,167f,0f,5f);
            overlay.dispose();
        }
    }
}
