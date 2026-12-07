package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Input;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UiScaleCoverageTest {
    Graphics oldGraphics;
    Input oldInput;

    @BeforeEach
    void setup() {
        oldGraphics = Gdx.graphics;
        oldInput = Gdx.input;
        Gdx.graphics = mock(Graphics.class);
        Gdx.input = mock(Input.class);
    }

    @AfterEach
    void restore() {
        Gdx.graphics = oldGraphics;
        Gdx.input = oldInput;
    }

    @ParameterizedTest
    @CsvSource({
        "1280,720,1.3",
        "1920,1080,1.95",
        "640,360,0.65",
        "2560,720,1.3",
        "1280,1440,1.3",
        "0,0,0.01"
    })
    void resolutionScaling(int w,int h,float expected) {
        assertEquals(expected,UiScale.calculate(w,h),0.001f);
    }

    @Test
    void screenAndMouseUseSameCoordinateSystem() {
        when(Gdx.graphics.getWidth()).thenReturn(1280);
        when(Gdx.graphics.getHeight()).thenReturn(720);
        when(Gdx.input.getX()).thenReturn(650);
        when(Gdx.input.getY()).thenReturn(330);

        assertEquals(1.3f,UiScale.scale(),0.001f);
        assertEquals(1280f/1.3f,UiScale.width(),0.001f);
        assertEquals(720f/1.3f,UiScale.height(),0.001f);
        assertEquals(500f,UiScale.mouseX(),0.001f);
        assertEquals(300f,UiScale.mouseY(),0.001f);
    }
}
