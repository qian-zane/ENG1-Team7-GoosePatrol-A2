package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.core.Difficulty;
import uk.ac.york.eng1.goosepatrol.core.GameTimer;
import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.effects.AreaEffects;
import uk.ac.york.eng1.goosepatrol.effects.EffectType;

import static org.junit.jupiter.api.Assertions.*;

class QualityIntegrationTest {

    private static class ExtensionItem extends Item {
        ExtensionItem(int uses) {
            super("Extension", uses);
        }

        @Override
        protected boolean apply(float x, float y,
                                List<? extends Feedable> geese) {
            return true;
        }

        @Override
        public ItemMetadata customMetadata() {
            return new ItemMetadata(
                "Extension", "Custom description", "", "Click to use");
        }
    }

    @Test
    void extensionProvidesMetadataWithoutCatalogueModification() {
        var item = new ExtensionItem(2);
        assertEquals("Custom description",
            ItemCatalog.forItem(item).description());
    }

    @Test
    void extensionWorksWithExistingInventory() {
        var inventory = new Inventory(List.of());
        var item = new ExtensionItem(2);
        inventory.addItem(item);

        assertTrue(inventory.select(inventory.getItems().size() - 1));
        assertTrue(inventory.use(0, 0));
        assertEquals(1, item.getUses());
        assertEquals(1, inventory.getUsed());
    }

    @Test
    void itemQuantityOverflowDoesNotCorruptInventory() {
        var item = new ExtensionItem(Integer.MAX_VALUE);
        assertThrows(ArithmeticException.class, () -> item.addUses(1));
        assertEquals(Integer.MAX_VALUE, item.getUses());
    }

    @Test
    void bossFeedingConfigurationMatchesDifficulty() {
        assertEquals(6, Difficulty.EASY.bossFeeds);
        assertEquals(10, Difficulty.NORMAL.bossFeeds);
        assertEquals(15, Difficulty.HARD.bossFeeds);
    }

    @Test
    void inventoryEffectAndTimerRespectPauseAndResume() {
        var effects = new EffectManager();
        var inventory = new Inventory(
            List.of(), effects, new AreaEffects(effects));
        var timer = new GameTimer();

        assertTrue(inventory.select(2));
        assertTrue(inventory.getSelected() instanceof EnergyDrink);
        assertTrue(inventory.use(0, 0));

        timer.update(10f);
        effects.update(10f, true);

        assertEquals(300f, timer.getRemaining());
        assertEquals(0.0, timer.getElapsedSeconds());
        assertEquals(8f, effects.getRemaining(EffectType.PLAYER_BOOST));

        timer.isPaused = false;
        timer.update(3f);
        effects.update(3f, false);

        assertEquals(297f, timer.getRemaining());
        assertEquals(3.0, timer.getElapsedSeconds());
        assertEquals(5f, effects.getRemaining(EffectType.PLAYER_BOOST));
        assertEquals(1, inventory.getUsed());
    }

    @Test
    void depletedExtensionCannotIncreaseUsageCounter() {
        var inventory = new Inventory(List.of());
        inventory.addItem(new ExtensionItem(1));
        assertTrue(inventory.select(inventory.getItems().size() - 1));

        assertTrue(inventory.use(0, 0));
        assertFalse(inventory.use(0, 0));
        assertEquals(1, inventory.getUsed());
    }
}
