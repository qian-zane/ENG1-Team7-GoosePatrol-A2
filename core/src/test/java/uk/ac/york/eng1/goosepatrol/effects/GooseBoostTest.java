package uk.ac.york.eng1.goosepatrol.effects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GooseBoostTest {

    @Test
    void increasesSpeed() {
        EffectManager effects = new EffectManager();
        effects.activate(EffectType.GOOSE_BOOST, 10f);
        assertEquals(1.3f,
                effects.getGooseSpeedMultiplier(), 0.001f);
    }

    @Test
    void expiresAfterGameplayTime() {
        EffectManager effects = new EffectManager();
        effects.activate(EffectType.GOOSE_BOOST, 10f);
        effects.update(10f, false);
        assertEquals(1f,
                effects.getGooseSpeedMultiplier(), 0.001f);
    }

    @Test
    void pausePreservesDuration() {
        EffectManager effects = new EffectManager();
        effects.activate(EffectType.GOOSE_BOOST, 10f);
        effects.update(20f, true);
        assertEquals(10f,
                effects.getRemaining(EffectType.GOOSE_BOOST));
    }

    @Test
    void freezeOverridesBoost() {
        EffectManager effects = new EffectManager();
        effects.activate(EffectType.GOOSE_BOOST, 10f);
        effects.activate(EffectType.GOOSE_FREEZE, 4f);
        assertEquals(0f, effects.getGooseSpeedMultiplier());
        effects.update(4f, false);
        assertEquals(1.3f,
                effects.getGooseSpeedMultiplier(), 0.001f);
    }

    @Test
    void slowAndBoostCombine() {
        EffectManager effects = new EffectManager();
        effects.activate(EffectType.GOOSE_BOOST, 10f);
        effects.activate(EffectType.GOOSE_SLOW, 6f);
        assertEquals(0.65f,
                effects.getGooseSpeedMultiplier(), 0.001f);
    }

    @Test
    void repeatedBoostDoesNotStackSpeed() {
        EffectManager effects = new EffectManager();
        effects.activate(EffectType.GOOSE_BOOST, 10f);
        effects.activate(EffectType.GOOSE_BOOST, 10f);
        assertEquals(1.3f,
                effects.getGooseSpeedMultiplier(), 0.001f);
    }
}
