package uk.ac.york.eng1.goosepatrol.item;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Verifies that the inventory accepts new item subclasses
 * without changes to its storage or selection logic.
 */
class ItemExtensionTest {

    private static final class ExampleItem extends Item {

        ExampleItem(int uses) {
            super("Example Item", uses);
        }

        @Override
        protected boolean apply(
                float x, float y,
                List<? extends Feedable> geese) {
            return true;
        }
    }

    @Test
    void acceptsUnknownItemSubclass() {
        Inventory inventory = new Inventory(List.of());
        inventory.addItem(new ExampleItem(3));

        assertEquals(3, inventory.getItems().size());
        assertTrue(inventory.select(2));
        assertEquals("Example Item",
                inventory.getSelected().getName());
    }

    @Test
    void executesNewItemBehaviour() {
        Inventory inventory = new Inventory(List.of());
        inventory.addItem(new ExampleItem(3));
        inventory.select(2);

        assertTrue(inventory.use(10, 10));
        assertEquals(2, inventory.getSelected().getUses());
        assertEquals(1, inventory.getUsed());
    }

    @Test
    void combinesUsesOfNewItemSubclass() {
        Inventory inventory = new Inventory(List.of());
        inventory.addItem(new ExampleItem(3));
        inventory.addItem(new ExampleItem(2));
        inventory.select(2);

        assertEquals(3, inventory.getItems().size());
        assertEquals(5, inventory.getSelected().getUses());
    }

    @Test
    void unknownItemReceivesFallbackMetadata() {
        assertNotNull(ItemCatalog.forItem(new ExampleItem(1)));
    }
}
