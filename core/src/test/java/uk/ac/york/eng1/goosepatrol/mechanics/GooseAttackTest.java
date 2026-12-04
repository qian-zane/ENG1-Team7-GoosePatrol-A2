package uk.ac.york.eng1.goosepatrol.mechanics;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GooseAttackTest {

    private final GooseAttack attack = new GooseAttack();
    private final PlayerVitals vitals = new PlayerVitals();

    @Test
    void warningPrecedesDamage() {
        assertFalse(attack.update(0.1f, true, true, vitals));
        assertTrue(attack.isWarning());
        assertEquals(100, vitals.getHealth());
    }

    @Test
    void completedAttackDealsDamage() {
        attack.update(0f, true, true, vitals);
        assertTrue(attack.update(0.6f, true, true, vitals));
        assertEquals(90, vitals.getHealth());
    }

    @Test
    void escapingCancelsAttack() {
        attack.update(0f, true, true, vitals);
        attack.update(0.3f, true, true, vitals);
        attack.update(0.3f, false, true, vitals);

        assertFalse(attack.isWarning());
        assertEquals(100, vitals.getHealth());
    }

    @Test
    void freezingCancelsAttack() {
        attack.update(0f, true, true, vitals);
        attack.update(1f, true, false, vitals);

        assertFalse(attack.isWarning());
        assertEquals(100, vitals.getHealth());
    }

    @Test
    void cooldownProtectsPlayer() {
        vitals.takeDamage(10);
        attack.update(0f, true, true, vitals);

        assertFalse(attack.update(0.6f, true, true, vitals));
        assertEquals(90, vitals.getHealth());
    }

    @Test
    void attackCanReachTouchingBounds() {
        assertTrue(GooseAttack.withinRange(
                0, 0, 32, 32, 32, 0, 32, 32));
    }

    @Test
    void attackIncludesExactBoundary() {
        assertTrue(GooseAttack.withinRange(
                0, 0, 32, 32, 44, 0, 32, 32));
    }

    @Test
    void attackCannotReachBeyondBoundary() {
        assertFalse(GooseAttack.withinRange(
                0, 0, 32, 32, 57, 0, 32, 32));
    }

    @Test
    void diagonalDistanceIsRespected() {
        assertFalse(GooseAttack.withinRange(
                0, 0, 32, 32, 50, 50, 32, 32));
    }
}
