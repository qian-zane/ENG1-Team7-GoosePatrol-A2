package uk.ac.york.eng1.goosepatrol.hidden_event;

import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.item.*;
import uk.ac.york.eng1.goosepatrol.effects.*;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EventInventoryIntegrationTest {

    private final Inventory inventory = new Inventory(List.of());
    private final PlayerVitals vitals = new PlayerVitals();
    private final EffectManager effects = new EffectManager();

    private AdventureEvent backpack() {
        return new AdventureEvent(
                100, 100, AdventureEvent.Type.BACKPACK);
    }

    @Test
    void backpackAddsFiveOats() {
        backpack().trigger(inventory, vitals, effects);
        assertEquals(25, inventory.getItems().get(0).getUses());
    }

    @Test
    void backpackAddsTwoBread() {
        backpack().trigger(inventory, vitals, effects);
        assertEquals(12, inventory.getItems().get(1).getUses());
    }

    @Test
    void backpackMergesExistingItemTypes() {
        backpack().trigger(inventory, vitals, effects);
        assertEquals(2, inventory.getItems().size());
    }

    @Test
    void backpackCannotBeCollectedTwice() {
        var event = backpack();

        assertTrue(event.trigger(inventory, vitals, effects));
        assertFalse(event.trigger(inventory, vitals, effects));

        assertEquals(25, inventory.getItems().get(0).getUses());
        assertEquals(12, inventory.getItems().get(1).getUses());
    }

    @Test
    void backpackDoesNotCountAsItemUse() {
        backpack().trigger(inventory, vitals, effects);
        assertEquals(0, inventory.getUsed());
    }

    @Test
    void backpackPreservesSelectedSlot() {
        inventory.select(1);
        backpack().trigger(inventory, vitals, effects);
        assertEquals(1, inventory.getSelectedIndex());
    }

    @Test
    void eventPositionCannotBeModifiedExternally() {
        var event = backpack();
        float[] position = event.getPos();

        position[0] = 999;
        position[1] = 999;

        assertArrayEquals(new float[]{100, 100}, event.getPos());
    }

    @Test
    void rainAndAngryGeeseCanCoexist() {
        new AdventureEvent(100, 100, AdventureEvent.Type.RAIN)
                .trigger(inventory, vitals, effects);

        new AdventureEvent(200, 200, AdventureEvent.Type.ANGRY_GEESE)
                .trigger(inventory, vitals, effects);

        assertEquals(0.7f, effects.getPlayerSpeedMultiplier(), 0.001f);
        assertEquals(1.3f, effects.getGooseSpeedMultiplier(), 0.001f);
    }

    @Test
    void rainExpiresBeforeAngryGeese() {
        new AdventureEvent(100, 100, AdventureEvent.Type.RAIN)
                .trigger(inventory, vitals, effects);

        new AdventureEvent(200, 200, AdventureEvent.Type.ANGRY_GEESE)
                .trigger(inventory, vitals, effects);

        effects.update(4f, false);

        assertFalse(effects.isActive(EffectType.PLAYER_SLOW));
        assertEquals(6f, effects.getRemaining(EffectType.GOOSE_BOOST));
    }
}
