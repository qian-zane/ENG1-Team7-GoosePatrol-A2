package uk.ac.york.eng1.goosepatrol.mechanics;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerAnimationTest {
    @Test void startsIdle() {
        assertEquals(0,new PlayerAnimation().frame());
    }

    @Test void movementAdvancesAnimation() {
        var a = new PlayerAnimation();
        a.update(0.15f,2,0,false);
        assertEquals(1,a.frame());
    }

    @Test void stoppingRestoresIdle() {
        var a = new PlayerAnimation();
        a.update(0.15f,2,0,false);
        a.update(0.1f,0,0,false);
        assertEquals(0,a.frame());
    }

    @Test void sprintAdvancesFaster() {
        var a = new PlayerAnimation();
        var b = new PlayerAnimation();
        a.update(0.09f,2,0,false);
        b.update(0.09f,2,0,true);
        assertEquals(0,a.frame());
        assertEquals(1,b.frame());
    }

    @Test void facingFollowsHorizontalMovement() {
        var a = new PlayerAnimation();
        a.update(0.1f,-2,0,false);
        assertTrue(a.facingLeft());
        a.update(0.1f,0,2,false);
        assertTrue(a.facingLeft());
        a.update(0.1f,2,0,false);
        assertFalse(a.facingLeft());
    }

    @Test void blockedMovementDoesNotAnimate() {
        var a = new PlayerAnimation();
        a.update(1f,0,0,true);
        assertEquals(0,a.frame());
    }
}
