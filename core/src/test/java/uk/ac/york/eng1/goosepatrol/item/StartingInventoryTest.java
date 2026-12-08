package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.effects.*;

import static org.junit.jupiter.api.Assertions.*;

class StartingInventoryTest {

    private final EffectManager effects = new EffectManager();
    private final AreaEffects areas = new AreaEffects(effects);

    private final Inventory inventory =
            new Inventory(List.of(), effects, areas);

    @Test
    void roundStartsWithFiveItems() {
        assertEquals(5, inventory.getItems().size());
    }

    @Test
    void startingItemsAreDistinct() {
        assertEquals(5L, inventory.getItems().stream()
                .map(Item::getClass).distinct().count());
    }

    @Test
    void energyDrinkActivatesBoost() {
        assertTrue(inventory.select(2));
        assertTrue(inventory.use(100, 100));
        assertEquals(1.5f, effects.getPlayerSpeedMultiplier());
        assertEquals(1, inventory.getUsed());
    }

    @Test
    void duckCreatesDecoy() {
        assertTrue(inventory.select(3));
        assertTrue(inventory.use(100, 100));
        assertTrue(areas.affects(EffectType.DECOY, 100, 100));
    }

    @Test
    void frozenPeasActivatesSlow() {
        assertTrue(inventory.select(4));
        assertTrue(inventory.use(100, 100));
        assertEquals(0.5f, effects.getGooseSpeedMultiplier());
    }

    @Test
    void separateRoundsHaveIndependentEffects() {
        inventory.select(2);
        inventory.use(100, 100);

        EffectManager nextEffects = new EffectManager();

        Inventory next = new Inventory(
                List.of(), nextEffects,
                new AreaEffects(nextEffects));

        assertEquals(1f, nextEffects.getPlayerSpeedMultiplier());
        assertEquals(0, next.getUsed());
    }

    private void verifyStock(
            uk.ac.york.eng1.goosepatrol.core.Difficulty difficulty,
            List<Integer> expected) {
        Inventory bag = new Inventory(
                List.of(), effects, areas, difficulty);

        assertEquals(expected, bag.getItems().stream()
                .map(Item::getUses).toList());

        assertEquals(5L, bag.getItems().stream()
                .map(Item::getClass).distinct().count());
        assertEquals(0, bag.getUsed());
    }

    @Test
    void easyStartingStock() {
        verifyStock(
            uk.ac.york.eng1.goosepatrol.core.Difficulty.EASY,
            List.of(20, 8, 3, 3, 3));
    }

    @Test
    void normalStartingStock() {
        verifyStock(
            uk.ac.york.eng1.goosepatrol.core.Difficulty.NORMAL,
            List.of(16, 6, 3, 2, 3));
    }

    @Test
    void hardStartingStock() {
        verifyStock(
            uk.ac.york.eng1.goosepatrol.core.Difficulty.HARD,
            List.of(18, 8, 2, 2, 2));
    }

}
