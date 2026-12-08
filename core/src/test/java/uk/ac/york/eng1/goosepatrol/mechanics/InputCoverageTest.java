package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.PolygonSprite;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import uk.ac.york.eng1.goosepatrol.item.Inventory;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InputCoverageTest {
    Graphics oldGraphics;
    Input oldInput;
    PolygonSprite sprite;
    Inventory inventory;

    @BeforeEach
    void setup() {
        oldGraphics = Gdx.graphics;
        oldInput = Gdx.input;
        Gdx.graphics = mock(Graphics.class);
        Gdx.input = mock(Input.class);
        when(Gdx.graphics.getDeltaTime()).thenReturn(0.5f);
        sprite = mock(PolygonSprite.class);
        inventory = new Inventory(List.of());
    }

    @AfterEach
    void restore() {
        Gdx.graphics = oldGraphics;
        Gdx.input = oldInput;
    }

    @ParameterizedTest
    @CsvSource({
        "LEFT,-80,0",
        "RIGHT,80,0",
        "UP,0,80",
        "DOWN,0,-80",
        "NW,-56.56854,56.56854",
        "NE,56.56854,56.56854",
        "SE,56.56854,-56.56854",
        "SW,-56.56854,-56.56854"
    })
    void movementUsesNormalisedDistance(
            String direction, float x, float y) {
        var m = new PlayerMovement();
        switch (direction) {
            case "LEFT" -> m.moveLeft(sprite,160f);
            case "RIGHT" -> m.moveRight(sprite,160f);
            case "UP" -> m.moveUp(sprite,160f);
            case "DOWN" -> m.moveDown(sprite,160f);
            case "NW" -> m.moveNW(sprite,160f);
            case "NE" -> m.moveNE(sprite,160f);
            case "SE" -> m.moveSE(sprite,160f);
            case "SW" -> m.moveSW(sprite,160f);
        }

        if (x != 0) verify(sprite).translateX(
            floatThat(v -> Math.abs(v-x)<0.001f));
        else verify(sprite,never()).translateX(anyFloat());

        if (y != 0) verify(sprite).translateY(
            floatThat(v -> Math.abs(v-y)<0.001f));
        else verify(sprite,never()).translateY(anyFloat());
    }

    @Test
    void boostDoesNotStack() {
        var m = new PlayerMovement(160f,false);
        m.boost(true);
        m.boost(true);
        assertTrue(m.getIsBoosted());
        assertEquals(240f,m.getPlayerVelocity(),0.001f);
        m.boost(false);
        m.boost(false);
        assertFalse(m.getIsBoosted());
        assertEquals(160f,m.getPlayerVelocity(),0.001f);
    }

    @Test
    void pauseDelegatesToScreen() {
        Screen screen = mock(Screen.class);
        new PlayerMovement().pauseKey(screen);
        verify(screen).pause();
    }

    @Test
    void oppositeDirectionsCancel() {
        when(Gdx.input.isKeyPressed(Input.Keys.A)).thenReturn(true);
        when(Gdx.input.isKeyPressed(Input.Keys.D)).thenReturn(true);
        new KeyboardInput().update(sprite,inventory);
        verify(sprite).translateX(0f);
        verify(sprite).translateY(0f);
    }

    @Test
    void diagonalKeyboardMovementIsNormalised() {
        when(Gdx.input.isKeyPressed(Input.Keys.W)).thenReturn(true);
        when(Gdx.input.isKeyPressed(Input.Keys.D)).thenReturn(true);
        new KeyboardInput().update(sprite,inventory);
        verify(sprite).translateX(
            floatThat(v -> Math.abs(v-56.56854f)<0.001f));
        verify(sprite).translateY(
            floatThat(v -> Math.abs(v-56.56854f)<0.001f));
    }

    @ParameterizedTest
    @CsvSource({
        "A,LEFT","LEFT,LEFT",
        "D,RIGHT","RIGHT,RIGHT",
        "W,UP","UP,UP",
        "S,DOWN","DOWN,DOWN"
    })
    void keyboardAliases(String key,String direction) {
        var m = mock(PlayerMovement.class);
        when(m.getPlayerVelocity()).thenReturn(160f);
        var keyboard = new KeyboardInput(m);
        int code = resolveKey(key);
        when(Gdx.input.isKeyPressed(code)).thenReturn(true);
        assertTrue(keyboard.processInput(code,sprite,inventory));
        switch(direction) {
            case "LEFT" -> verify(m).moveLeft(sprite,160f);
            case "RIGHT" -> verify(m).moveRight(sprite,160f);
            case "UP" -> verify(m).moveUp(sprite,160f);
            case "DOWN" -> verify(m).moveDown(sprite,160f);
        }
    }

    @Test
    void inactiveKeyDoesNotMovePlayer() {
        assertFalse(new KeyboardInput().processInput(
            Input.Keys.A,sprite,inventory));
        verifyNoInteractions(sprite);
    }

    @Test
    void controlsCanBeReplaced() {
        var k = new KeyboardInput();
        var m = new PlayerMovement();
        k.setControls(m);
        assertSame(m,k.getControls());
        m.setPlayerVelocity(200f);
        assertEquals(200f,k.getControls().getPlayerVelocity());
    }

    @Test
    void cancelInputPreservesPosition() {
        when(Gdx.input.isKeyJustPressed(Input.Keys.A))
            .thenReturn(true);
        when(sprite.getX()).thenReturn(12f);
        when(sprite.getY()).thenReturn(34f);
        var k = new KeyboardInput();
        assertTrue(k.cancelInput(Input.Keys.A,sprite));
        verify(sprite).setPosition(12f,34f);
        assertFalse(k.cancelInput(Input.Keys.D,sprite));
    }

    private static int resolveKey(String name) {
        return switch (name) {
            case "LEFT" -> com.badlogic.gdx.Input.Keys.LEFT;
            case "RIGHT" -> com.badlogic.gdx.Input.Keys.RIGHT;
            case "UP" -> com.badlogic.gdx.Input.Keys.UP;
            case "DOWN" -> com.badlogic.gdx.Input.Keys.DOWN;
            default -> com.badlogic.gdx.Input.Keys.valueOf(name);
        };
    }

    @Test
    void distantCastDoesNotConsumeItem() {
        var camera = mock(com.badlogic.gdx.graphics.Camera.class);
        when(Gdx.input.isButtonJustPressed(Input.Buttons.LEFT))
                .thenReturn(true);
        when(Gdx.input.getX()).thenReturn(221);
        when(Gdx.input.getY()).thenReturn(0);

        var input = new uk.ac.york.eng1.goosepatrol.item.ItemInput(
                inventory, camera);

        int before = inventory.getSelected().getUses();

        input.update(false, 0f, 0f);

        var feedback = input.pollFeedback();
        assertNotNull(feedback);
        assertFalse(feedback.successful());
        assertEquals("out of range", feedback.message());
        assertEquals(before, inventory.getSelected().getUses());
        assertEquals(0, inventory.getUsed());
    }

    @Test
    void inventoryClickDoesNotCastItem() {
        var camera = mock(com.badlogic.gdx.graphics.Camera.class);
        when(Gdx.input.isButtonJustPressed(Input.Buttons.LEFT))
                .thenReturn(true);

        var input = new uk.ac.york.eng1.goosepatrol.item.ItemInput(
                inventory, camera);

        int before = inventory.getSelected().getUses();

        input.update(true, 0f, 0f);

        assertNull(input.pollFeedback());
        assertEquals(before, inventory.getSelected().getUses());
        assertEquals(0, inventory.getUsed());
    }

}
