package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.effects.*;

import static org.junit.jupiter.api.Assertions.*;

class AreaItemTest {

    private final EffectManager effects = new EffectManager();
    private final AreaEffects areas = new AreaEffects(effects);

    @Test
    void duckCreatesAreaAtClickedPosition() {
        RubberDuck duck = new RubberDuck(3, areas);
        assertTrue(duck.use(100, 200, List.of()));
        assertEquals(2, duck.getUses());
        assertTrue(areas.affects(EffectType.DECOY, 100, 200));
    }

    @Test
    void duckHasLimitedRange() {
        new RubberDuck(1, areas).use(100, 200, List.of());
        assertTrue(areas.affects(EffectType.DECOY, 280, 200));
        assertFalse(areas.affects(EffectType.DECOY, 281, 200));
    }

    @Test
    void duplicateDuckDoesNotConsumeItem() {
        RubberDuck duck = new RubberDuck(3, areas);
        assertTrue(duck.use(100, 200, List.of()));
        assertFalse(duck.use(300, 400, List.of()));
        assertEquals(2, duck.getUses());
    }

    @Test
    void duckExpiresAfterEightSeconds() {
        new RubberDuck(1, areas).use(100, 200, List.of());
        effects.update(8f, false);
        areas.removeExpired();
        assertNull(areas.getArea(EffectType.DECOY));
    }

    @Test
    void pausedAreaDoesNotExpire() {
        new RubberDuck(1, areas).use(100, 200, List.of());
        effects.update(20f, true);
        assertNotNull(areas.getArea(EffectType.DECOY));
    }

    @Test
    void basketCreatesFeedingZone() {
        PicnicBasket basket = new PicnicBasket(1, areas);
        assertTrue(basket.use(50, 50, List.of()));
        assertTrue(areas.affects(EffectType.FEEDING_ZONE, 50, 50));
        assertEquals(6f, effects.getRemaining(EffectType.FEEDING_ZONE));
    }

    @Test
    void basketAndDuckCanCoexist() {
        new PicnicBasket(1, areas).use(50, 50, List.of());
        new RubberDuck(1, areas).use(50, 50, List.of());

        assertTrue(effects.isActive(EffectType.FEEDING_ZONE));
        assertTrue(effects.isActive(EffectType.DECOY));
    }

    @Test
    void umbrellaActivatesRepel() {
        Umbrella umbrella = new Umbrella(1, effects);
        assertTrue(umbrella.use(0, 0, List.of()));
        assertEquals(6f, effects.getRemaining(EffectType.REPEL));
    }

    @Test
    void potionActivatesOneEffect() {
        MysteryPotion potion =
                new MysteryPotion(2, effects, new Random(42));

        assertTrue(potion.use(0, 0, List.of()));
        assertEquals(1, effects.getActiveEffects().size());
        assertEquals(1, potion.getUses());
    }

    @Test
    void potionDoesNotWasteUseWhenAllEffectsActive() {
        effects.activate(EffectType.PLAYER_BOOST, 8f);
        effects.activate(EffectType.GOOSE_SLOW, 6f);
        effects.activate(EffectType.GOOSE_FREEZE, 4f);
        effects.activate(EffectType.PLAYER_SLOW, 4f);

        MysteryPotion potion =
                new MysteryPotion(1, effects, new Random(42));

        assertFalse(potion.use(0, 0, List.of()));
        assertEquals(1, potion.getUses());
    }
}
