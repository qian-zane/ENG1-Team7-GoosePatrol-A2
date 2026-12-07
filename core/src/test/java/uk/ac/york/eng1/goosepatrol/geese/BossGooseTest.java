package uk.ac.york.eng1.goosepatrol.geese;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BossGooseTest {

    @Test
    void bossRequiresDifficultySpecificFeeding() {
        for (int required : new int[]{6, 10, 15}) {
            Geese boss = new Geese(required, true) {
                @Override
                protected void playSound(String path, float volume) {}
            };

            assertTrue(boss.isBoss());
            for (int i = 0; i < required - 1; i++) {
                boss.feed();
                assertTrue(boss.isHungry());
                assertFalse(boss.getFlownAway());
            }

            boss.feed();
            assertTrue(boss.getFlownAway());
            assertEquals(1f, boss.getFeedLevel());
        }
    }

    @Test
    void bossHasLargerCollisionBounds() {
        Geese normal = new Geese();
        Geese boss = new Geese(6, true);

        assertFalse(normal.isBoss());
        assertEquals(normal.getBoundingRectangle().width * 1.5f,
                boss.getBoundingRectangle().width, 0.001f);
        assertEquals(normal.getBoundingRectangle().height * 1.5f,
                boss.getBoundingRectangle().height, 0.001f);
    }
}
