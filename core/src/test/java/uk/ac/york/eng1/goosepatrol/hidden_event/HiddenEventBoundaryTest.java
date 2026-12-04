package uk.ac.york.eng1.goosepatrol.hidden_event;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HiddenEventBoundaryTest {

    @Test
    void startsInactive() {
        assertFalse(new HiddenEvent(100, 200).getIsActivated());
    }

    @Test
    void activationChangesState() {
        HiddenEvent event = new HiddenEvent(100, 200);
        event.activate();
        assertTrue(event.getIsActivated());
    }

    @Test
    void repeatedActivationPreservesState() {
        HiddenEvent event = new HiddenEvent(100, 200);
        event.activate();
        event.activate();
        assertTrue(event.getIsActivated());
    }

    @Test
    void storesEventCoordinates() {
        HiddenEvent event = new HiddenEvent(100, 200);
        assertArrayEquals(new float[]{100, 200},
                event.getPos(), 0.001f);
    }

    @Test
    void returnedCoordinatesCannotModifyEvent() {
        HiddenEvent event = new HiddenEvent(100, 200);
        float[] position = event.getPos();
        position[0] = 999;
        position[1] = 999;

        assertArrayEquals(new float[]{100, 200},
                event.getPos(), 0.001f);
    }

    @Test
    void activationRadiusIsConsistent() {
        assertEquals(150f,
                new HiddenEvent(0, 0).getActivationRadius());
    }
}
