package uk.ac.york.eng1.goosepatrol.mechanics;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerVitalsTest {

    @Test
    void startsFull() {
        var v = new PlayerVitals();
        assertEquals(100, v.getComposure());
        assertEquals(100f, v.getStamina());
    }

    @Test
    void attackReducesHealth() {
        var v = new PlayerVitals();
        assertTrue(v.applyPressure(10));
        assertEquals(90, v.getComposure());
        assertTrue(v.getHitFlash() > 0);
    }

    @Test
    void cooldownPreventsRepeatedDamage() {
        var v = new PlayerVitals();
        v.applyPressure(10);
        assertFalse(v.applyPressure(10));
        assertEquals(90, v.getComposure());
    }

    @Test
    void damageAllowedAfterCooldown() {
        var v = new PlayerVitals();
        v.applyPressure(10);
        v.update(1.5f, false, false, false);
        assertTrue(v.applyPressure(10));
        assertEquals(80, v.getComposure());
    }

    @Test
    void lethalDamageClampsHealth() {
        var v = new PlayerVitals();
        v.applyPressure(150);
        assertEquals(0, v.getComposure());
        assertTrue(v.isOverwhelmed());
    }

    @Test
    void sprintConsumesStamina() {
        var v = new PlayerVitals();
        v.update(1f, true, true, false);
        assertEquals(75f, v.getStamina());
        assertTrue(v.isSprinting());
        assertEquals(2.0f, v.getSpeedMultiplier());
    }

    @Test
    void standingStillDoesNotConsumeStamina() {
        var v = new PlayerVitals();
        v.update(1f, true, false, false);
        assertEquals(100f, v.getStamina());
        assertFalse(v.isSprinting());
    }

    @Test
    void sprintStopsWhenExhausted() {
        var v = new PlayerVitals();
        v.update(4f, true, true, false);
        assertEquals(0f, v.getStamina());
        assertFalse(v.isSprinting());
        assertTrue(v.isExhausted());
    }

    @Test
    void staminaRecoveryHasDelay() {
        var v = new PlayerVitals();
        v.update(1f, true, true, false);
        v.update(0.5f, false, false, false);
        assertEquals(75f, v.getStamina());
        v.update(1.5f, false, false, false);
        assertEquals(95f, v.getStamina());
    }

    @Test
    void exhaustionRequiresRecovery() {
        var v = new PlayerVitals();
        v.update(4f, true, true, false);
        v.update(2f, false, false, false);
        assertTrue(v.isExhausted());
        v.update(0.25f, false, false, false);
        assertFalse(v.isExhausted());
    }

    @Test
    void pauseFreezesVitals() {
        var v = new PlayerVitals();
        v.applyPressure(10);
        v.update(1f, true, true, false);

        float stamina = v.getStamina();

        v.update(20f, false, false, true);

        assertEquals(stamina, v.getStamina());
        assertFalse(v.applyPressure(10));
    }

    @Test
    void resetRestoresInitialState() {
        var v = new PlayerVitals();
        v.applyPressure(10);
        v.update(4f, true, true, false);
        v.reset();

        assertEquals(100, v.getComposure());
        assertEquals(100f, v.getStamina());
        assertFalse(v.isExhausted());
        assertFalse(v.isSprinting());
    }

    @Test
    void stackedGoosePressureClampsAtZero() {
        var v = new PlayerVitals();

        assertTrue(v.applyGoosePressure(60));
        assertTrue(v.applyGoosePressure(60));

        assertEquals(0, v.getComposure());
        assertTrue(v.isOverwhelmed());
        assertFalse(v.applyGoosePressure(10));
    }

}
