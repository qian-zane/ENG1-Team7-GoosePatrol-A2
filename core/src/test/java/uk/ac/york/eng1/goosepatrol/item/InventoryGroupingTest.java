package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.effects.AreaEffects;
import static org.mockito.Mockito.*;

class InventoryGroupingTest {

    private Inventory inventory() {
        return new Inventory(List.of(),
                mock(EffectManager.class),
                mock(AreaEffects.class));
    }

    @Test void startingFoodIsGrouped() {
        var bag = inventory();
        assertEquals(2, bag.getFoodCount());
        assertInstanceOf(Oats.class, bag.getItems().get(0));
        assertInstanceOf(Bread.class, bag.getItems().get(1));
        assertInstanceOf(EnergyDrink.class, bag.getItems().get(2));
    }

    @Test void foodPickupJoinsFoodGroup() {
        var bag = inventory();
        bag.addItem(new GoldenCorn(3));
        assertEquals(3, bag.getFoodCount());
        assertInstanceOf(GoldenCorn.class, bag.getItems().get(2));
        assertInstanceOf(EnergyDrink.class, bag.getItems().get(3));
    }

    @Test void foodPickupPreservesSelectedItem() {
        var bag = inventory();
        bag.select(2);
        var selected = bag.getSelected();
        bag.addItem(new GoldenCorn(3));
        assertSame(selected, bag.getSelected());
        assertEquals(3, bag.getSelectedIndex());
    }

    @Test void duplicateFoodDoesNotCreateAnotherSlot() {
        var bag = inventory();
        bag.addItem(new GoldenCorn(3));
        bag.addItem(new GoldenCorn(2));
        assertEquals(3, bag.getFoodCount());
        assertEquals(5, bag.getItems().get(2).getUses());
    }
}
