package uk.ac.york.eng1.goosepatrol.mechanics;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GoosePressureTest {

    private final GoosePressure approach = new GoosePressure();
    private final PlayerVitals vitals = new PlayerVitals();

    @Test
    void warningPrecedesDamage() {
        assertFalse(approach.update(0.1f, true, true, vitals));
        assertTrue(approach.isWarning());
        assertEquals(100, vitals.getComposure());
    }

    @Test
    void completedAttackDealsDamage() {
        approach.update(0f, true, true, vitals);
        assertTrue(approach.update(0.6f, true, true, vitals));
        assertEquals(90, vitals.getComposure());
    }

    @Test
    void escapingCancelsAttack() {
        approach.update(0f, true, true, vitals);
        approach.update(0.3f, true, true, vitals);
        approach.update(0.3f, false, true, vitals);

        assertFalse(approach.isWarning());
        assertEquals(100, vitals.getComposure());
    }

    @Test
    void freezingCancelsAttack() {
        approach.update(0f, true, true, vitals);
        approach.update(1f, true, false, vitals);

        assertFalse(approach.isWarning());
        assertEquals(100, vitals.getComposure());
    }

    @Test
    void independentGooseAttacksStack() {
        GoosePressure second = new GoosePressure();
        GoosePressure third = new GoosePressure();

        for (GoosePressure goose : new GoosePressure[]{
                approach, second, third}) {
            goose.update(0f, true, true, vitals);
            assertTrue(goose.update(0.6f, true, true, vitals));
        }

        assertEquals(70, vitals.getComposure());
    }

    @Test
    void sameGooseCannotAttackImmediatelyAgain() {
        approach.update(0f, true, true, vitals);
        assertTrue(approach.update(0.6f, true, true, vitals));

        assertFalse(approach.update(0f, true, true, vitals));
        assertFalse(approach.update(0.6f, true, true, vitals));
        assertEquals(90, vitals.getComposure());
    }

    @Test
    void sameGooseCanAttackAfterCooldown() {
        approach.update(0f, true, true, vitals);
        assertTrue(approach.update(0.6f, true, true, vitals));

        approach.update(1.5f, true, true, vitals);
        assertTrue(approach.update(0.6f, true, true, vitals));
        assertEquals(80, vitals.getComposure());
    }

    @Test
    void bossApproachDealsFifteenPressure() {
        approach.setBoss(true);
        approach.update(0f, true, true, vitals);
        assertTrue(approach.update(0.6f, true, true, vitals));
        assertEquals(85, vitals.getComposure());
    }

    @Test
    void attackCanReachTouchingBounds() {
        assertTrue(GoosePressure.withinRange(
                0, 0, 32, 32, 32, 0, 32, 32));
    }

    @Test
    void attackIncludesExactBoundary() {
        assertTrue(GoosePressure.withinRange(
                0, 0, 32, 32, 44, 0, 32, 32));
    }

    @Test
    void attackCannotReachBeyondBoundary() {
        assertFalse(GoosePressure.withinRange(
                0, 0, 32, 32, 57, 0, 32, 32));
    }

    @Test
    void diagonalDistanceIsRespected() {
        assertFalse(GoosePressure.withinRange(
                0, 0, 32, 32, 50, 50, 32, 32));
    }
}
