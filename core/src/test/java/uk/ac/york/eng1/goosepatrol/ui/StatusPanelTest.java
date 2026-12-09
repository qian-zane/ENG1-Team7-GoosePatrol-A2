package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import org.junit.jupiter.api.*;
import org.mockito.MockedConstruction;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StatusPanelTest {
    private SpriteBatch batch;
    private BitmapFont font;
    private StatusPanel panel;
    private MockedConstruction<Pixmap> pixmaps;
    private MockedConstruction<Texture> textures;

    @BeforeEach
    void setup() {
        batch=mock(SpriteBatch.class);
        font=mock(BitmapFont.class);
        pixmaps=mockConstruction(Pixmap.class);
        textures=mockConstruction(Texture.class);
        panel=new StatusPanel();
    }

    @AfterEach
    void cleanup() {
        panel.dispose();
        verify(textures.constructed().get(0)).dispose();
        textures.close();
        pixmaps.close();
    }

    @Test
    void barClampsNegativeAndExcessiveValues() {
        panel.bar(batch,10,20,100,8,-1,Color.GREEN);
        verify(batch).draw(any(Texture.class),
            eq(10f),eq(20f),eq(0f),eq(8f));
        clearInvocations(batch);

        panel.bar(batch,10,20,100,8,2,Color.GREEN);
        verify(batch,times(2)).draw(any(Texture.class),
            eq(10f),eq(20f),eq(100f),eq(8f));
    }

    @Test
    void playerStatusShowsComposureStaminaAndTime() {
        PlayerVitals vitals=mock(PlayerVitals.class);
        when(vitals.getComposure()).thenReturn(75);
        when(vitals.getStamina()).thenReturn(50f);

        panel.drawPlayer(batch,font,vitals,720,125,4,2);
        verify(font).draw(eq(batch),eq("CALM"),
            anyFloat(),anyFloat());
        verify(font).draw(eq(batch),eq("75/100"),
            anyFloat(),anyFloat());
        verify(font).draw(eq(batch),eq("50/100"),
            anyFloat(),anyFloat());
        verify(font).draw(eq(batch),eq("02:05"),
            anyFloat(),anyFloat());
    }

    @Test
    void countersDisplayActualItemAndEventTotals() {
        panel.drawCounters(batch,font,1280,720,7,3);
        verify(font).draw(eq(batch),eq("Items 7  Events 3"),
            anyFloat(),anyFloat());
    }

    @Test
    void wavesDisplayProgressAndRemainingGeese() {
        panel.drawWaves(batch,font,1280,720,2,3,4);
        verify(font).draw(eq(batch),eq("Wave 2/3"),
            anyFloat(),anyFloat());
        verify(font).draw(eq(batch),eq("Geese: 4"),
            anyFloat(),anyFloat());
        verify(batch,times(4)).draw(any(Texture.class),
            anyFloat(),anyFloat(),anyFloat(),anyFloat());
    }

    @Test
    void effectDisplaysIconAndRoundedRemainingTime() {
        Texture icon=mock(Texture.class);
        panel.drawEffect(batch,font,icon,"Freeze",2.1f,4,10,20);
        verify(batch).draw(icon,16f,27f,30f,30f);
        verify(font).draw(batch,"Freeze 3s",52f,56f);

        clearInvocations(batch,font);
        panel.drawEffect(batch,font,null,"Freeze",0,0,10,20);
        verify(font).draw(batch,"Freeze 0s",52f,56f);
        verify(batch,never()).draw(eq(icon),
            anyFloat(),anyFloat(),anyFloat(),anyFloat());
    }

    @Test
    void composureWarningThresholds() {
        assertEquals(0,StatusPanel.composureWarningLevel(100));
        assertEquals(0,StatusPanel.composureWarningLevel(31));
        assertEquals(1,StatusPanel.composureWarningLevel(30));
        assertEquals(1,StatusPanel.composureWarningLevel(16));
        assertEquals(2,StatusPanel.composureWarningLevel(15));
        assertEquals(2,StatusPanel.composureWarningLevel(0));
    }

    @Test
    void composureWarningClearsAfterRecovery() {
        PlayerVitals vitals = new PlayerVitals();

        vitals.applyGoosePressure(90);
        assertEquals(2,StatusPanel.composureWarningLevel(
                vitals.getComposure()));

        vitals.restoreComposure(15);
        assertEquals(1,StatusPanel.composureWarningLevel(
                vitals.getComposure()));

        vitals.restoreComposure(10);
        assertEquals(0,StatusPanel.composureWarningLevel(
                vitals.getComposure()));
    }


    @Test
    void lowComposureDisplaysCautionMessage() {
        var vitals=mock(PlayerVitals.class);
        when(vitals.getComposure()).thenReturn(25);
        panel.drawPlayer(batch,font,vitals,720,125,4,2);
        verify(font).draw(eq(batch),eq("Low calm! Move away"),
                anyFloat(),anyFloat());
    }

    @Test
    void criticalComposureDisplaysDangerMessageAndBorder() {
        var previous=com.badlogic.gdx.Gdx.graphics;
        try {
            com.badlogic.gdx.Gdx.graphics=
                mock(com.badlogic.gdx.Graphics.class);
            when(com.badlogic.gdx.Gdx.graphics.getWidth())
                .thenReturn(1280);
            when(com.badlogic.gdx.Gdx.graphics.getHeight())
                .thenReturn(720);

            var vitals=mock(PlayerVitals.class);
            when(vitals.getComposure()).thenReturn(10);
            panel.drawPlayer(batch,font,vitals,720,125,4,2);

            verify(font).draw(eq(batch),eq("DANGER! Move away!"),
                    anyFloat(),anyFloat());

            verify(batch,atLeastOnce()).draw(
                    any(Texture.class),eq(0f),eq(0f),
                    anyFloat(),eq(5f));

            clearInvocations(font);
            when(vitals.getComposure()).thenReturn(80);
            panel.drawPlayer(batch,font,vitals,720,125,4,2);

            verify(font,never()).draw(
                    eq(batch),eq("DANGER! Move away!"),
                    anyFloat(),anyFloat());
        } finally {
            com.badlogic.gdx.Gdx.graphics=previous;
        }
    }

}
