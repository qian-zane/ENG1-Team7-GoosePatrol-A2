package uk.ac.york.eng1.goosepatrol.mechanics;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerMovementBoostTest {

    @Test
    void boostIncreasesSpeed() {
        var movement = new PlayerMovement();
        movement.boost(true);
        assertEquals(240f, movement.getPlayerVelocity(), 0.001f);
        assertTrue(movement.getIsBoosted());
    }

    @Test
    void repeatedBoostDoesNotStack() {
        var movement = new PlayerMovement();
        movement.boost(true);
        movement.boost(true);
        assertEquals(240f, movement.getPlayerVelocity(), 0.001f);
    }

    @Test
    void removingBoostRestoresSpeed() {
        var movement = new PlayerMovement();
        movement.boost(true);
        movement.boost(false);
        assertEquals(160f, movement.getPlayerVelocity(), 0.001f);
        assertFalse(movement.getIsBoosted());
    }

    @Test
    void repeatedDisableDoesNotReduceSpeed() {
        var movement = new PlayerMovement();
        movement.boost(false);
        movement.boost(false);
        assertEquals(160f, movement.getPlayerVelocity(), 0.001f);
    }

    @Test
    void customSpeedIsPreservedAfterBoost() {
        var movement = new PlayerMovement(200f, false);
        movement.boost(true);
        movement.boost(false);
        assertEquals(200f, movement.getPlayerVelocity(), 0.001f);
    }
}
