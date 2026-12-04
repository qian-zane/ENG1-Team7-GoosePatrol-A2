package uk.ac.york.eng1.goosepatrol.mechanics;

import org.junit.jupiter.api.Test;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class PressureBalanceTest {

    @Test
    void chargeTriggersAtNewBoundary() {
        var charge = new GooseCharge(new Random(1));
        charge.update(20f, true, 0, 0, 260, 0);
        assertEquals(GooseCharge.State.WARNING,
                charge.getState());
    }

    @Test
    void chargeRejectsOutsideNewBoundary() {
        var charge = new GooseCharge(new Random(1));
        charge.update(20f, true, 0, 0, 261, 0);
        assertEquals(GooseCharge.State.CHASE,
                charge.getState());
    }

    @Test
    void warningCannotEndPrematurely() {
        var charge = new GooseCharge(new Random(1));
        charge.update(20f, true, 0, 0, 100, 0);
        charge.update(0.99f, true, 0, 0, 100, 0);
        assertEquals(GooseCharge.State.WARNING,
                charge.getState());
    }

    @Test
    void chargeRemainsActiveForExtendedDuration() {
        var charge = new GooseCharge(new Random(1));
        charge.update(20f, true, 0, 0, 100, 0);
        charge.update(1f, true, 0, 0, 100, 0);
        charge.update(0.7f, true, 0, 0, 100, 0);
        assertEquals(GooseCharge.State.CHARGE,
                charge.getState());
    }

    @Test
    void normalAttackIncludesNewBoundary() {
        assertTrue(GoosePressure.withinRange(
                0, 0, 32, 32, 56, 0, 32, 32));
    }

    @Test
    void normalAttackRejectsBeyondNewBoundary() {
        assertFalse(GoosePressure.withinRange(
                0, 0, 32, 32, 57, 0, 32, 32));
    }

    @Test
    void sprintDoublesMovementSpeed() {
        var vitals = new PlayerVitals();
        vitals.update(0.5f, true, true, false);
        assertEquals(2f, vitals.getSpeedMultiplier());
    }

    @Test
    void releasingSprintRestoresNormalSpeed() {
        var vitals = new PlayerVitals();
        vitals.update(0.5f, true, true, false);
        vitals.update(0.1f, false, true, false);
        assertEquals(1f, vitals.getSpeedMultiplier());
    }
}
