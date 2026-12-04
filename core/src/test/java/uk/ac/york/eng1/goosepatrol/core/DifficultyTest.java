package uk.ac.york.eng1.goosepatrol.core;

import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.mechanics.*;

import static org.junit.jupiter.api.Assertions.*;

class DifficultyTest {

    @Test
    void threeDifficultyLevels() {
        assertEquals(3, Difficulty.values().length);
    }

    @Test
    void speedIncreasesWithDifficulty() {
        assertTrue(Difficulty.EASY.gooseSpeed
                < Difficulty.NORMAL.gooseSpeed);
        assertTrue(Difficulty.NORMAL.gooseSpeed
                < Difficulty.HARD.gooseSpeed);
    }

    @Test
    void easyAttackDealsFiveDamage() {
        verifyAttack(Difficulty.EASY, 95);
    }

    @Test
    void normalAttackDealsTenDamage() {
        verifyAttack(Difficulty.NORMAL, 90);
    }

    @Test
    void hardAttackDealsFifteenDamage() {
        verifyAttack(Difficulty.HARD, 85);
    }

    @Test
    void hardHasShorterWarning() {
        assertTrue(Difficulty.HARD.windup
                < Difficulty.EASY.windup);
    }

    @Test
    void hardChargesMoreFrequently() {
        assertTrue(Difficulty.HARD.chargeCooldown
                < Difficulty.EASY.chargeCooldown);
    }

    private void verifyAttack(Difficulty difficulty,
                              int expectedHealth) {
        PlayerVitals vitals = new PlayerVitals();
        GoosePressure approach = new GoosePressure(difficulty);

        assertFalse(approach.update(0f, true, true, vitals));
        assertTrue(approach.update(
                difficulty.windup, true, true, vitals));

        assertEquals(expectedHealth, vitals.getComposure());
    }
}
