package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

import static org.junit.jupiter.api.Assertions.*;

class SpecialItemTest {

    private final EffectManager effects = new EffectManager();

    @Test
    void energyDrinkBoostsPlayer() {
        EnergyDrink item = new EnergyDrink(3, effects);
        assertTrue(item.use(0, 0, List.of()));
        assertEquals(1.5f, effects.getPlayerSpeedMultiplier());
        assertEquals(8f, effects.getRemaining(EffectType.PLAYER_BOOST));
        assertEquals(2, item.getUses());
    }

    @Test
    void boostExpiresAfterEightSeconds() {
        EnergyDrink item = new EnergyDrink(1, effects);
        item.use(0, 0, List.of());
        effects.update(8f, false);
        assertEquals(1f, effects.getPlayerSpeedMultiplier());
    }

    @Test
    void immediateRepeatedUseDoesNotWasteItem() {
        EnergyDrink item = new EnergyDrink(3, effects);
        assertTrue(item.use(0, 0, List.of()));
        assertFalse(item.use(0, 0, List.of()));
        assertEquals(2, item.getUses());
    }

    @Test
    void frozenPeasSlowGeese() {
        FrozenPeas item = new FrozenPeas(2, effects);
        assertTrue(item.use(0, 0, List.of()));
        assertEquals(0.5f, effects.getGooseSpeedMultiplier());
        assertEquals(6f, effects.getRemaining(EffectType.GOOSE_SLOW));
    }

    @Test
    void timeWatchFreezesGeese() {
        TimeWatch item = new TimeWatch(1, effects);
        assertTrue(item.use(0, 0, List.of()));
        assertEquals(0f, effects.getGooseSpeedMultiplier());
        assertEquals(4f, effects.getRemaining(EffectType.GOOSE_FREEZE));
    }

    @Test
    void freezeTakesPriorityOverSlow() {
        new FrozenPeas(1, effects).use(0, 0, List.of());
        new TimeWatch(1, effects).use(0, 0, List.of());

        assertEquals(0f, effects.getGooseSpeedMultiplier());

        effects.update(4f, false);
        assertEquals(0.5f, effects.getGooseSpeedMultiplier());

        effects.update(2f, false);
        assertEquals(1f, effects.getGooseSpeedMultiplier());
    }

    @Test
    void pausePreservesItemDuration() {
        new EnergyDrink(1, effects).use(0, 0, List.of());
        effects.update(20f, true);
        assertEquals(8f, effects.getRemaining(EffectType.PLAYER_BOOST));
    }

    @Test
    void exhaustedItemCannotActivateEffect() {
        EnergyDrink item = new EnergyDrink(0, effects);
        assertFalse(item.use(0, 0, List.of()));
        assertFalse(effects.isActive(EffectType.PLAYER_BOOST));
    }

    private static class TestGoose implements Feedable {

        private final float x;
        private int feeds;

        TestGoose(float x) {
            this.x = x;
        }

        public float getX() { return x; }
        public float getY() { return 0f; }
        public boolean isHungry() { return feeds < 3; }
        public void feed() { feeds++; }
        public float getFeedLevel() { return feeds / 3f; }
    }

    @Test
    void goldenCornFullyFeedsNearestGoose() {
        TestGoose near = new TestGoose(10f);
        TestGoose far = new TestGoose(20f);
        GoldenCorn item = new GoldenCorn(2);

        assertTrue(item.use(0, 0, List.of(far, near)));
        assertFalse(near.isHungry());
        assertTrue(far.isHungry());
        assertEquals(1, item.getUses());
    }

    @Test
    void goldenCornMissPreservesQuantity() {
        TestGoose goose = new TestGoose(101f);
        GoldenCorn item = new GoldenCorn(1);

        assertFalse(item.use(0, 0, List.of(goose)));
        assertEquals(1, item.getUses());
        assertTrue(goose.isHungry());
    }


    @Test
    void goldenCornAppliesThreeFeedsToBossLikeTarget() {
        Feedable boss = new Feedable() {
            private int feeds;
            public float getX() { return 10f; }
            public float getY() { return 0f; }
            public boolean isHungry() { return feeds < 10; }
            public void feed() { feeds++; }
            public float getFeedLevel() { return feeds / 10f; }
        };

        GoldenCorn item = new GoldenCorn(1);
        assertTrue(item.use(0, 0, List.of(boss)));
        assertEquals(0.3f, boss.getFeedLevel(), 0.001f);
        assertTrue(boss.isHungry());
        assertEquals(0, item.getUses());
    }


    @Test
    void partiallyElapsedEffectCannotWasteAnotherItem() {
        EnergyDrink item = new EnergyDrink(3, effects);

        assertTrue(item.use(0, 0, List.of()));
        effects.update(3f, false);

        assertFalse(item.use(0, 0, List.of()));
        assertEquals(2, item.getUses());
        assertEquals(5f,
                effects.getRemaining(EffectType.PLAYER_BOOST));
    }

    @Test
    void effectCanBeRefreshedDuringFinalSecond() {
        EnergyDrink item = new EnergyDrink(3, effects);

        assertTrue(item.use(0, 0, List.of()));
        effects.update(7f, false);

        assertTrue(item.use(0, 0, List.of()));
        assertEquals(1, item.getUses());
        assertEquals(8f,
                effects.getRemaining(EffectType.PLAYER_BOOST));
    }

    @Test
    void potionSelectsOnlyAvailableEffect() {
        effects.activate(EffectType.PLAYER_BOOST, 8f);
        effects.activate(EffectType.GOOSE_SLOW, 6f);
        effects.activate(EffectType.GOOSE_FREEZE, 4f);

        MysteryPotion potion = new MysteryPotion(
                2, effects, new java.util.Random(1));

        assertTrue(potion.use(0, 0, List.of()));
        assertTrue(effects.isActive(EffectType.PLAYER_SLOW));
        assertFalse(potion.use(0, 0, List.of()));
        assertEquals(1, potion.getUses());
    }

}
