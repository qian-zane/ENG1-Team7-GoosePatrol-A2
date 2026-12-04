package uk.ac.york.eng1.goosepatrol.mechanics;

import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GooseChargeTest {

    private final GooseCharge charge =
            new GooseCharge(new Random(42));

    private final PlayerVitals vitals = new PlayerVitals();

    private void warning() {
        charge.update(10f, true, 0, 0, 100, 0);
    }

    private void charging() {
        warning();
        charge.update(GooseCharge.WARNING_TIME, true, 0, 0, 100, 0);
    }

    @Test
    void startsChasing() {
        assertEquals(GooseCharge.State.CHASE, charge.getState());
    }

    @Test
    void warnsBeforeCharging() {
        warning();
        assertEquals(GooseCharge.State.WARNING, charge.getState());
        assertTrue(charge.wingsOpen());
        assertEquals(100, vitals.getHealth());
    }

    @Test
    void distantPlayerDoesNotTriggerCharge() {
        charge.update(10f, true, 0, 0, 261, 0);
        assertEquals(GooseCharge.State.CHASE, charge.getState());
    }

    @Test
    void directionLocksDuringWarning() {
        warning();
        charge.update(GooseCharge.WARNING_TIME, true, 0, 0, 0, 100);
        assertEquals(1f, charge.getDirectionX());
        assertEquals(0f, charge.getDirectionY());
    }

    @Test
    void warningCannotDamagePlayer() {
        warning();
        assertFalse(charge.tryHit(true, vitals));
    }

    @Test
    void chargeDealsTwentyDamage() {
        charging();
        assertTrue(charge.tryHit(true, vitals));
        assertEquals(80, vitals.getHealth());
    }

    @Test
    void chargeCannotHitTwice() {
        charging();
        charge.tryHit(true, vitals);
        assertFalse(charge.tryHit(true, vitals));
        assertEquals(80, vitals.getHealth());
    }

    @Test
    void missedChargeEntersRecovery() {
        charging();
        assertFalse(charge.tryHit(false, vitals));
        charge.update(GooseCharge.CHARGE_TIME, true, 0, 0, 100, 0);
        assertEquals(GooseCharge.State.RECOVERY, charge.getState());
        assertEquals(100, vitals.getHealth());
    }

    @Test
    void recoveryReturnsToChase() {
        charging();
        charge.update(GooseCharge.CHARGE_TIME, true, 0, 0, 100, 0);
        charge.update(GooseCharge.RECOVERY_TIME, true, 0, 0, 100, 0);
        assertEquals(GooseCharge.State.CHASE, charge.getState());
    }

    @Test
    void freezingCancelsCharge() {
        charging();
        charge.update(0.1f, false, 0, 0, 100, 0);
        assertEquals(GooseCharge.State.CHASE, charge.getState());
        assertFalse(charge.wingsOpen());
    }

    @Test
    void cooldownPreventsImmediateCharge() {
        charging();
        charge.tryHit(true, vitals);
        charge.update(GooseCharge.RECOVERY_TIME, true, 0, 0, 100, 0);
        charge.update(1f, true, 0, 0, 100, 0);
        assertEquals(GooseCharge.State.CHASE, charge.getState());
    }
}
