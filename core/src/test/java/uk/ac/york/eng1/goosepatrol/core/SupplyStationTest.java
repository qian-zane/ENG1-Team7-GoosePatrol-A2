package uk.ac.york.eng1.goosepatrol.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SupplyStationTest {

    @Test void requiresThreeSeconds() {
        var s = new SupplyStation();
        assertFalse(s.update(2f,true,true,false,false));
        assertTrue(s.update(1f,true,true,false,false));
        assertEquals(20f,s.cooldown());
    }

    @Test void releasingKeyInterrupts() {
        var s = new SupplyStation();
        s.update(2f,true,true,false,false);
        s.update(0.1f,false,true,false,false);
        assertEquals(0f,s.progress());
    }

    @Test void movementInterrupts() {
        var s = new SupplyStation();
        s.update(2f,true,true,false,false);
        assertFalse(s.update(1f,true,true,true,false));
        assertEquals(0f,s.progress());
    }

    @Test void attackInterrupts() {
        var s = new SupplyStation();
        s.update(2f,true,true,false,false);
        assertFalse(s.update(1f,true,true,false,true));
        assertEquals(0f,s.progress());
    }

    @Test void leavingRangeInterrupts() {
        var s = new SupplyStation();
        s.update(2f,true,true,false,false);
        assertFalse(s.update(1f,true,false,false,false));
        assertEquals(0f,s.progress());
    }

    @Test void cooldownPreventsImmediateResupply() {
        var s = new SupplyStation();
        assertTrue(s.update(3f,true,true,false,false));
        assertFalse(s.update(3f,true,true,false,false));
        assertEquals(17f,s.cooldown());
    }

    @Test void resupplyAvailableAfterCooldown() {
        var s = new SupplyStation();
        s.update(3f,true,true,false,false);
        s.update(20f,false,true,false,false);
        assertTrue(s.update(3f,true,true,false,false));
    }

    @Test void pauseCancelsPartialInteraction() {
        var s = new SupplyStation();
        s.update(2f,true,true,false,false);
        s.cancel();
        assertEquals(0f,s.progress());
    }

    @Test void progressIsNormalizedAndResetsAfterResupply() {
        var s=new SupplyStation();
        assertFalse(s.update(1.5f,true,true,false,false));
        assertEquals(0.5f,s.progress(),0.001f);
        assertTrue(s.update(1.5f,true,true,false,false));
        assertEquals(0f,s.progress(),0.001f);
        assertEquals(20f,s.cooldown(),0.001f);
    }

}
