package uk.ac.york.eng1.goosepatrol.effects;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.item.Feedable;

import static org.junit.jupiter.api.Assertions.*;

class FeedingZoneTest {

    private final FeedingZone zone = new FeedingZone();

    private final AreaEffects.Area area =
            new AreaEffects.Area(100, 100, 100);

    private static class Target implements Feedable {
        final float x;
        final float y;
        int feeds;

        Target(float x, float y) {
            this.x = x;
            this.y = y;
        }

        public float getX() { return x; }
        public float getY() { return y; }
        public boolean isHungry() { return feeds < 3; }
        public void feed() { feeds++; }
        public float getFeedLevel() { return feeds / 3f; }
    }

    @Test
    void doesNotFeedBeforeTwoSeconds() {
        Target goose = new Target(100, 100);
        zone.update(area, 1.9f, false, List.of(goose));
        assertEquals(0, goose.feeds);
    }

    @Test
    void feedsAtTwoSeconds() {
        Target goose = new Target(100, 100);
        zone.update(area, 2f, false, List.of(goose));
        assertEquals(1, goose.feeds);
    }

    @Test
    void feedsThreeTimesInSixSeconds() {
        Target goose = new Target(100, 100);
        zone.update(area, 6f, false, List.of(goose));
        assertEquals(3, goose.feeds);
        assertEquals(3, zone.getPulseCount());
    }

    @Test
    void neverExceedsThreePulses() {
        Target goose = new Target(100, 100);
        zone.update(area, 30f, false, List.of(goose));
        assertEquals(3, zone.getPulseCount());
    }

    @Test
    void ignoresGeeseOutsideRadius() {
        Target goose = new Target(201, 100);
        zone.update(area, 6f, false, List.of(goose));
        assertEquals(0, goose.feeds);
    }

    @Test
    void includesBoundaryTargets() {
        Target goose = new Target(200, 100);
        zone.update(area, 2f, false, List.of(goose));
        assertEquals(1, goose.feeds);
    }

    @Test
    void pausePreservesProgress() {
        Target goose = new Target(100, 100);
        zone.update(area, 1f, false, List.of(goose));
        zone.update(area, 20f, true, List.of(goose));
        assertEquals(0, goose.feeds);
        zone.update(area, 1f, false, List.of(goose));
        assertEquals(1, goose.feeds);
    }

    @Test
    void limitsDistinctTargetsToThree() {
        List<Target> geese = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            geese.add(new Target(100, 100));
        }

        zone.update(area, 6f, false, geese);

        assertEquals(3L, geese.stream()
                .filter(g -> g.feeds > 0).count());
    }

    @Test
    void ignoresAlreadySatisfiedGeese() {
        Target goose = new Target(100, 100);
        goose.feeds = 3;
        zone.update(area, 6f, false, List.of(goose));
        assertEquals(3, goose.feeds);
    }

    @Test
    void newBasketResetsPulseCounter() {
        Target goose = new Target(100, 100);
        zone.update(area, 6f, false, List.of(goose));

        AreaEffects.Area next =
                new AreaEffects.Area(100, 100, 100);

        zone.update(next, 1f, false, List.of(goose));
        assertEquals(0, zone.getPulseCount());
    }

    @Test
    void expiredAreaClearsProgress() {
        zone.update(area, 4f, false, List.of());
        zone.update(null, 1f, false, List.of());
        assertEquals(0, zone.getPulseCount());
    }

    @Test
    void rejectsNegativeDelta() {
        assertThrows(IllegalArgumentException.class,
                () -> zone.update(area, -1f, false, List.of()));
    }

    @Test
    void targetLimitAppliesAcrossAllPulses() {
        Target a = new Target(100, 100);
        Target b = new Target(100, 100);
        Target c = new Target(100, 100);
        Target extra = new Target(100, 100);

        zone.update(area, 2f, false, List.of(a, b, c));
        zone.update(area, 4f, false, List.of(extra));

        assertEquals(0, extra.feeds);
        assertEquals(3, zone.getPulseCount());
    }

}
