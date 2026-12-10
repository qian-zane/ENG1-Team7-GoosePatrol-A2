package uk.ac.york.eng1.goosepatrol.hidden_event;

import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals;
import static org.junit.jupiter.api.Assertions.*;

class AdventureEventTest {

    private final PlayerVitals vitals=new PlayerVitals();
    private final CampusEventZones zones=new CampusEventZones();

    private AdventureEvent event(AdventureEvent.Type type) {
        return new AdventureEvent(100,100,type);
    }

    @Test void supportsFiveDistinctTypes() {
        assertEquals(5,AdventureEvent.Type.values().length);
    }

    @Test void freshEventStartsUnactivated() {
        assertFalse(event(AdventureEvent.Type.SECRET_DUCK)
                .getIsActivated());
    }

    @Test void duckDiscoveryIsRecorded() {
        var e=event(AdventureEvent.Type.SECRET_DUCK);
        assertTrue(e.trigger(null,zones));
        assertTrue(e.getIsActivated());
        assertFalse(e.trigger(null,zones));
    }

    @Test void hiddenZonesHaveNoEffectsBeforeDiscovery() {
        assertEquals(1f,zones.playerMultiplier(100,100));
        assertEquals(1f,zones.gooseMultiplier(100,100));
        assertNull(zones.quiet());
        assertTrue(zones.puddles().isEmpty());
    }

    @Test void quietCornerRequiresTimeAndRestoresGradually() {
        vitals.applyPressure(40);

        event(AdventureEvent.Type.RELAXATION_BREAK)
                .trigger(null,zones);

        assertEquals(60,vitals.getComposure());

        zones.update(2f,false,100,100,false,vitals);
        assertEquals(70,vitals.getComposure());

        zones.update(3f,false,100,100,false,vitals);
        assertEquals(85,vitals.getComposure());
        assertNull(zones.quiet());
    }

    @Test void quietCornerCannotBeFarmed() {
        vitals.applyPressure(60);

        var e=event(AdventureEvent.Type.RELAXATION_BREAK);
        assertTrue(e.trigger(null,zones));

        zones.update(20f,false,100,100,false,vitals);

        assertFalse(e.trigger(null,zones));

        zones.update(20f,false,100,100,false,vitals);
        assertEquals(65,vitals.getComposure());
        assertEquals(0,zones.restRemaining());
    }

    @Test void movingOrLeavingPreventsRecovery() {
        vitals.applyPressure(40);

        event(AdventureEvent.Type.RELAXATION_BREAK)
                .trigger(null,zones);

        zones.update(5f,false,100,100,true,vitals);
        zones.update(5f,false,400,400,false,vitals);

        assertEquals(60,vitals.getComposure());
    }

    @Test void unusedRecoveryIsPreservedAtFullHealth() {
        event(AdventureEvent.Type.RELAXATION_BREAK)
                .trigger(null,zones);

        zones.update(10f,false,100,100,false,vitals);

        assertEquals(25,zones.restRemaining());

        vitals.applyPressure(10);
        zones.update(2f,false,100,100,false,vitals);

        assertEquals(100,vitals.getComposure());
        assertEquals(15,zones.restRemaining());
    }

    @Test void ambushOnlyAcceleratesNearbyGeese() {
        event(AdventureEvent.Type.ANGRY_GEESE)
                .trigger(null,zones);

        assertEquals(1.3f,zones.gooseMultiplier(100,100));
        assertEquals(1f,zones.gooseMultiplier(500,500));

        zones.update(10f,false,100,100,false,vitals);
        assertEquals(1f,zones.gooseMultiplier(100,100));
    }

    @Test void rainOnlySlowsPlayersInsidePuddles() {
        event(AdventureEvent.Type.RAIN).trigger(null,zones);

        assertEquals(3,zones.puddles().size());
        assertEquals(0.7f,zones.playerMultiplier(100,100));
        assertEquals(1f,zones.playerMultiplier(100,180));
        assertEquals(1f,zones.playerMultiplier(500,500));

        zones.update(12f,false,100,100,false,vitals);

        assertEquals(1f,zones.playerMultiplier(100,100));
        assertTrue(zones.puddles().isEmpty());
    }

    @Test void pauseFreezesHazardsAndRecovery() {
        vitals.applyPressure(40);

        event(AdventureEvent.Type.ANGRY_GEESE)
                .trigger(null,zones);
        event(AdventureEvent.Type.RAIN)
                .trigger(null,zones);
        event(AdventureEvent.Type.RELAXATION_BREAK)
                .trigger(null,zones);

        zones.update(30f,true,100,100,false,vitals);

        assertEquals(10f,zones.ambushRemaining());
        assertEquals(12f,zones.rainRemaining());
        assertEquals(60,vitals.getComposure());
    }

    @Test void rediscoveryDoesNotRestartExpiredHazard() {
        var e=event(AdventureEvent.Type.RAIN);
        assertTrue(e.trigger(null,zones));

        zones.update(12f,false,100,100,false,vitals);

        assertFalse(e.trigger(null,zones));
        assertEquals(0f,zones.rainRemaining());
    }
}
