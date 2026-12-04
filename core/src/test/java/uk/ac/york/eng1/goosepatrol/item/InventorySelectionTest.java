package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * A2 regression tests for extended inventory selection.
 */
class InventorySelectionTest {

    @Test
    void startsAtFirstSlot() {
        Inventory inventory = new Inventory(List.of());
        assertEquals(0, inventory.getSelectedIndex());
        assertEquals("Oats", inventory.getSelected().getName());
    }

    @Test
    void selectsNextItem() {
        Inventory inventory = new Inventory(List.of());
        inventory.selectNext();
        assertEquals(1, inventory.getSelectedIndex());
        assertEquals("Bread", inventory.getSelected().getName());
    }

    @Test
    void nextWrapsToFirstSlot() {
        Inventory inventory = new Inventory(List.of());
        inventory.select(inventory.getItems().size() - 1);
        inventory.selectNext();
        assertEquals(0, inventory.getSelectedIndex());
    }

    @Test
    void previousWrapsToLastSlot() {
        Inventory inventory = new Inventory(List.of());
        inventory.selectPrevious();
        assertEquals(
            inventory.getItems().size() - 1,
            inventory.getSelectedIndex()
        );
    }

    @Test
    void selectsPreviousItem() {
        Inventory inventory = new Inventory(List.of());
        inventory.select(1);
        inventory.selectPrevious();
        assertEquals(0, inventory.getSelectedIndex());
    }

    @Test
    void invalidSelectionPreservesIndex() {
        Inventory inventory = new Inventory(List.of());
        inventory.select(1);

        assertFalse(inventory.select(-1));
        assertFalse(inventory.select(100));
        assertEquals(1, inventory.getSelectedIndex());
    }

    @Test
    void selectionDoesNotConsumeItems() {
        Inventory inventory = new Inventory(List.of());
        int before = inventory.getSelected().getUses();

        inventory.selectNext();
        inventory.selectPrevious();

        assertEquals(before, inventory.getSelected().getUses());
        assertEquals(0, inventory.getUsed());
    }

    @Test
    void addingExistingItemPreservesSelection() {
        Inventory inventory = new Inventory(List.of());
        inventory.select(1);
        Item selected = inventory.getSelected();

        inventory.addItem(new Oats(3, 32));

        assertSame(selected, inventory.getSelected());
        assertEquals(1, inventory.getSelectedIndex());
    }

    @Test
    void repeatedCyclingPreservesValidSelection() {
        Inventory inventory = new Inventory(List.of());

        for (int i = 0; i < 100; i++) {
            inventory.selectNext();

            assertTrue(inventory.getSelectedIndex() >= 0);
            assertTrue(
                inventory.getSelectedIndex()
                    < inventory.getItems().size()
            );
        }

        assertEquals(0, inventory.getUsed());
    }
}
