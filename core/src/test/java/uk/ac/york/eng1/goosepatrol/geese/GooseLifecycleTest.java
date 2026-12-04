package uk.ac.york.eng1.goosepatrol.geese;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class GooseLifecycleTest {

    private static class SilentGoose extends Geese {
        int sounds;

        @Override
        protected void playSound(String path, float volume) {
            sounds++;
        }
    }

    @Test
    void newGooseIsHungry() {
        var goose = new SilentGoose();
        assertTrue(goose.isHungry());
        assertFalse(goose.getFlownAway());
        assertEquals(0f, goose.getFeedLevel());
    }

    @Test
    void firstFeedIncreasesFullness() {
        var goose = new SilentGoose();
        goose.feed();
        assertEquals(1f / 3f, goose.getFeedLevel(), 0.001f);
        assertTrue(goose.isHungry());
    }

    @Test
    void secondFeedDoesNotDisperseGoose() {
        var goose = new SilentGoose();
        goose.feed();
        goose.feed();
        assertFalse(goose.getFlownAway());
        assertEquals(2f / 3f, goose.getFeedLevel(), 0.001f);
    }

    @Test
    void thirdFeedDispersesGoose() {
        var goose = new SilentGoose();
        goose.feed();
        goose.feed();
        goose.feed();

        assertTrue(goose.getFlownAway());
        assertFalse(goose.isHungry());
        assertEquals(1f, goose.getFeedLevel());
    }

    @Test
    void dispersedGooseCannotBeFedAgain() {
        var goose = new SilentGoose();
        goose.GooseFlyAway();

        int sounds = goose.sounds;
        goose.feed();

        assertEquals(sounds, goose.sounds);
        assertEquals(1f, goose.getFeedLevel());
    }

    @Test
    void repeatedDispersalDoesNotReplaySound() {
        var goose = new SilentGoose();
        goose.GooseFlyAway();
        int sounds = goose.sounds;

        goose.GooseFlyAway();

        assertEquals(sounds, goose.sounds);
    }

    @Test
    void gooseTargetIsAtCentreOfBounds() {
        var goose = new SilentGoose();
        var bounds = goose.getBoundingRectangle();

        assertEquals(bounds.x + bounds.width / 2f,
                goose.getTargetX());
        assertEquals(bounds.y + bounds.height / 2f,
                goose.getTargetY());
    }

    @Test
    void initialGooseBoundsStayInsideMap() {
        for (int i = 0; i < 100; i++) {
            var bounds = new SilentGoose().getBoundingRectangle();

            assertTrue(bounds.x >= 0f);
            assertTrue(bounds.y >= 0f);
            assertTrue(bounds.x + bounds.width <= 1600f);
            assertTrue(bounds.y + bounds.height <= 1280f);
        }
    }

    @Test
    void newWaveManagerStartsAtZero() {
        var manager = new GooseWaveManager(
                new ArrayList<>(), null, null);

        assertEquals(0, manager.getWaveCount());
        assertEquals(0, manager.getGeeseSatisfied());
    }

    @Test
    void removalPreservesHungryGeese() {
        var geese = new ArrayList<Geese>();
        var hungry = new SilentGoose();
        var satisfied = new SilentGoose();

        satisfied.GooseFlyAway();
        geese.add(hungry);
        geese.add(satisfied);

        var manager = new GooseWaveManager(geese, null, null);
        manager.removeFlownGeese();

        assertEquals(1, geese.size());
        assertSame(hungry, geese.get(0));
        assertEquals(1, manager.getGeeseSatisfied());
    }

    @Test
    void repeatedRemovalDoesNotDuplicateScore() {
        var geese = new ArrayList<Geese>();
        var goose = new SilentGoose();
        goose.GooseFlyAway();
        geese.add(goose);

        var manager = new GooseWaveManager(geese, null, null);
        manager.removeFlownGeese();
        manager.removeFlownGeese();

        assertEquals(1, manager.getGeeseSatisfied());
    }

    @Test
    void satisfiedCounterAccumulatesAcrossRemovals() {
        var geese = new ArrayList<Geese>();
        var manager = new GooseWaveManager(geese, null, null);

        for (int i = 0; i < 3; i++) {
            var goose = new SilentGoose();
            goose.GooseFlyAway();
            geese.add(goose);
            manager.removeFlownGeese();
        }

        assertEquals(3, manager.getGeeseSatisfied());
        assertTrue(geese.isEmpty());
    }
}
