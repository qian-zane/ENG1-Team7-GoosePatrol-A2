package uk.ac.york.eng1.goosepatrol.mechanics;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HealingTest {

    @Test
    void restoresHealth() {
        PlayerVitals vitals = new PlayerVitals();
        vitals.takeDamage(40);
        vitals.heal(25);
        assertEquals(85, vitals.getHealth());
    }

    @Test
    void cannotExceedMaximum() {
        PlayerVitals vitals = new PlayerVitals();
        vitals.takeDamage(10);
        vitals.heal(50);
        assertEquals(100, vitals.getHealth());
    }

    @Test
    void cannotReviveDeadPlayer() {
        PlayerVitals vitals = new PlayerVitals();
        vitals.takeDamage(100);
        vitals.heal(50);
        assertTrue(vitals.isDead());
    }

    @Test
    void rejectsInvalidHealing() {
        PlayerVitals vitals = new PlayerVitals();
        assertThrows(IllegalArgumentException.class,
                () -> vitals.heal(0));
        assertThrows(IllegalArgumentException.class,
                () -> vitals.heal(-10));
    }

    @Test
    void handlesLargeHealingAmount() {
        PlayerVitals vitals = new PlayerVitals();
        vitals.takeDamage(10);
        vitals.heal(Integer.MAX_VALUE);
        assertEquals(100, vitals.getHealth());
    }
}
