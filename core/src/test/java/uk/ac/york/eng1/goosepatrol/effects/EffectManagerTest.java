package uk.ac.york.eng1.goosepatrol.effects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class EffectManagerTest {

    private final EffectManager effects = new EffectManager();

    @Test
    void startsWithoutEffects() {
        assertTrue(effects.getActiveEffects().isEmpty());
        assertEquals(1f, effects.getPlayerSpeedMultiplier());
        assertEquals(1f, effects.getGooseSpeedMultiplier());
    }

    @Test
    void boostIncreasesPlayerSpeed() {
        effects.activate(EffectType.PLAYER_BOOST, 8f);
        assertEquals(1.5f, effects.getPlayerSpeedMultiplier());
    }

    @Test
    void boostExpires() {
        effects.activate(EffectType.PLAYER_BOOST, 8f);
        effects.update(8f, false);
        assertEquals(1f, effects.getPlayerSpeedMultiplier());
        assertFalse(effects.isActive(EffectType.PLAYER_BOOST));
    }

    @Test
    void pausePreservesDuration() {
        effects.activate(EffectType.PLAYER_BOOST, 8f);
        effects.update(20f, true);

        assertEquals(8f,
                effects.getRemaining(EffectType.PLAYER_BOOST));
    }

    @Test
    void resumeContinuesCountdown() {
        effects.activate(EffectType.PLAYER_BOOST, 8f);
        effects.update(20f, true);
        effects.update(3f, false);

        assertEquals(5f,
                effects.getRemaining(EffectType.PLAYER_BOOST));
    }

    @Test
    void repeatedBoostDoesNotStack() {
        effects.activate(EffectType.PLAYER_BOOST, 8f);
        effects.update(3f, false);
        effects.activate(EffectType.PLAYER_BOOST, 8f);

        assertEquals(8f,
                effects.getRemaining(EffectType.PLAYER_BOOST));
        assertEquals(1.5f, effects.getPlayerSpeedMultiplier());
    }

    @Test
    void shorterEffectDoesNotReduceDuration() {
        effects.activate(EffectType.PLAYER_BOOST, 8f);
        effects.activate(EffectType.PLAYER_BOOST, 2f);

        assertEquals(8f,
                effects.getRemaining(EffectType.PLAYER_BOOST));
    }

    @Test
    void playerSlowEffect() {
        effects.activate(EffectType.PLAYER_SLOW, 5f);
        assertEquals(0.7f, effects.getPlayerSpeedMultiplier());
    }

    @Test
    void playerEffectsCombine() {
        effects.activate(EffectType.PLAYER_BOOST, 8f);
        effects.activate(EffectType.PLAYER_SLOW, 5f);

        assertEquals(1.05f,
                effects.getPlayerSpeedMultiplier(), 0.001f);
    }

    @Test
    void gooseSlowEffect() {
        effects.activate(EffectType.GOOSE_SLOW, 6f);
        assertEquals(0.5f, effects.getGooseSpeedMultiplier());
    }

    @Test
    void freezeOverridesSlow() {
        effects.activate(EffectType.GOOSE_SLOW, 6f);
        effects.activate(EffectType.GOOSE_FREEZE, 4f);

        assertEquals(0f, effects.getGooseSpeedMultiplier());
    }

    @Test
    void slowContinuesAfterFreezeExpires() {
        effects.activate(EffectType.GOOSE_SLOW, 6f);
        effects.activate(EffectType.GOOSE_FREEZE, 4f);
        effects.update(4f, false);

        assertEquals(0.5f, effects.getGooseSpeedMultiplier());
    }

    @Test
    void gooseSlowExpires() {
        effects.activate(EffectType.GOOSE_SLOW, 6f);
        effects.update(6f, false);

        assertEquals(1f, effects.getGooseSpeedMultiplier());
    }

    @Test
    void gooseSlowOnlyAffectsNearbyGeese() {
        effects.activate(EffectType.GOOSE_SLOW, 6f);

        assertEquals(0.5f, effects.getGooseSpeedMultiplier(50f, 0f));
        assertEquals(1f, effects.getGooseSpeedMultiplier(200f, 0f));
    }

    @Test
    void restartClearsAllEffects() {
        effects.activate(EffectType.PLAYER_BOOST, 8f);
        effects.activate(EffectType.DECOY, 8f);
        effects.activate(EffectType.FEEDING_ZONE, 6f);
        effects.clear();

        assertTrue(effects.getActiveEffects().isEmpty());
        assertEquals(1f, effects.getPlayerSpeedMultiplier());
    }

    @Test
    void rejectsInvalidDuration() {
        assertThrows(IllegalArgumentException.class,
                () -> effects.activate(EffectType.DECOY, -1f));

        assertThrows(IllegalArgumentException.class,
                () -> effects.activate(EffectType.DECOY, 0f));

        assertThrows(IllegalArgumentException.class,
                () -> effects.activate(EffectType.DECOY, Float.NaN));
    }

    @Test
    void rejectsInvalidDelta() {
        assertThrows(IllegalArgumentException.class,
                () -> effects.update(-1f, false));
    }

    @Test
    void activeEffectsCannotBeModifiedExternally() {
        effects.activate(EffectType.DECOY, 8f);

        assertThrows(UnsupportedOperationException.class,
                () -> effects.getActiveEffects().clear());
    }

    @Test
    void largeDeltaExpiresEffectsSafely() {
        effects.activate(EffectType.DECOY, 8f);
        effects.update(100f, false);

        assertEquals(0f, effects.getRemaining(EffectType.DECOY));
        assertTrue(effects.getActiveEffects().isEmpty());
    }


    @Test
    void slowIncludesExactRangeBoundary() {
        effects.activate(EffectType.GOOSE_SLOW, 6f);
        assertEquals(0.5f,
                effects.getGooseSpeedMultiplier(120f, 0f));
        assertEquals(1f,
                effects.getGooseSpeedMultiplier(120.01f, 0f));
    }

    @Test
    void slowAndBoostCombineOnlyWithinRange() {
        effects.activate(EffectType.GOOSE_SLOW, 6f);
        effects.activate(EffectType.GOOSE_BOOST, 8f);
        assertEquals(0.65f,
                effects.getGooseSpeedMultiplier(50f, 0f), 0.001f);
        assertEquals(1.3f,
                effects.getGooseSpeedMultiplier(200f, 0f), 0.001f);
    }

    @Test
    void freezeOverridesBothNearbyAndDistantEffects() {
        effects.activate(EffectType.GOOSE_SLOW, 6f);
        effects.activate(EffectType.GOOSE_BOOST, 8f);
        effects.activate(EffectType.GOOSE_FREEZE, 4f);

        assertEquals(0f,
                effects.getGooseSpeedMultiplier(50f, 0f));
        assertEquals(0f,
                effects.getGooseSpeedMultiplier(200f, 0f));

        effects.update(4f, false);
        assertEquals(0.65f,
                effects.getGooseSpeedMultiplier(50f, 0f), 0.001f);
        assertEquals(1.3f,
                effects.getGooseSpeedMultiplier(200f, 0f), 0.001f);
    }

}
