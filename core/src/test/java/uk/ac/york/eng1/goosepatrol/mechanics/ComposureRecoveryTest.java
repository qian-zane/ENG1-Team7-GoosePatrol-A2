package uk.ac.york.eng1.goosepatrol.mechanics;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ComposureRecoveryTest {

    @Test
    void restoresHealth() {
        PlayerVitals vitals = new PlayerVitals();
        vitals.applyPressure(40);
        vitals.restoreComposure(25);
        assertEquals(85, vitals.getComposure());
    }

    @Test
    void cannotExceedMaximum() {
        PlayerVitals vitals = new PlayerVitals();
        vitals.applyPressure(10);
        vitals.restoreComposure(50);
        assertEquals(100, vitals.getComposure());
    }

    @Test
    void cannotReviveDeadPlayer() {
        PlayerVitals vitals = new PlayerVitals();
        vitals.applyPressure(100);
        vitals.restoreComposure(50);
        assertTrue(vitals.isOverwhelmed());
    }

    @Test
    void rejectsInvalidHealing() {
        PlayerVitals vitals = new PlayerVitals();
        assertThrows(IllegalArgumentException.class,
                () -> vitals.restoreComposure(0));
        assertThrows(IllegalArgumentException.class,
                () -> vitals.restoreComposure(-10));
    }

    @Test
    void handlesLargeHealingAmount() {
        PlayerVitals vitals = new PlayerVitals();
        vitals.applyPressure(10);
        vitals.restoreComposure(Integer.MAX_VALUE);
        assertEquals(100, vitals.getComposure());
    }
}
