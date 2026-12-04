package uk.ac.york.eng1.goosepatrol.hidden_event;

import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.effects.*;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals;

import static org.junit.jupiter.api.Assertions.*;

class AdventureEventTest {

    private final PlayerVitals vitals = new PlayerVitals();
    private final EffectManager effects = new EffectManager();

    private AdventureEvent event(AdventureEvent.Type type) {
        return new AdventureEvent(100, 100, type);
    }

    @Test
    void supportsFiveDistinctTypes() {
        assertEquals(5, AdventureEvent.Type.values().length);
    }

    @Test
    void medicalEventRestoresHealth() {
        vitals.takeDamage(40);
        event(AdventureEvent.Type.FIRST_AID)
                .trigger(null, vitals, effects);
        assertEquals(85, vitals.getHealth());
    }

    @Test
    void eventCannotTriggerTwice() {
        var event = event(AdventureEvent.Type.FIRST_AID);

        vitals.takeDamage(60);

        assertTrue(event.trigger(null, vitals, effects));
        assertFalse(event.trigger(null, vitals, effects));
        assertEquals(65, vitals.getHealth());
    }

    @Test
    void angryGeeseActivatesBoost() {
        event(AdventureEvent.Type.ANGRY_GEESE)
                .trigger(null, vitals, effects);

        assertEquals(1.3f,
                effects.getGooseSpeedMultiplier(), 0.001f);
    }

    @Test
    void rainSlowsPlayer() {
        event(AdventureEvent.Type.RAIN)
                .trigger(null, vitals, effects);

        assertEquals(0.7f,
                effects.getPlayerSpeedMultiplier(), 0.001f);
    }

    @Test
    void duckDiscoveryIsRecorded() {
        var event = event(AdventureEvent.Type.SECRET_DUCK);

        assertFalse(event.getIsActivated());
        assertTrue(event.trigger(null, vitals, effects));
        assertTrue(event.getIsActivated());
    }

    @Test
    void freshEventStartsUnactivated() {
        assertFalse(event(AdventureEvent.Type.SECRET_DUCK)
                .getIsActivated());
    }

    @Test
    void pausedBoostDoesNotExpire() {
        event(AdventureEvent.Type.ANGRY_GEESE)
                .trigger(null, vitals, effects);

        effects.update(30f, true);

        assertEquals(10f,
                effects.getRemaining(EffectType.GOOSE_BOOST));
    }
}
