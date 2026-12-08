package uk.ac.york.eng1.goosepatrol.effects;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import uk.ac.york.eng1.goosepatrol.item.Feedable;

/**
 * A2: Periodically feeds hungry geese within a temporary area.
 */
public final class FeedingZone {

    private static final float INTERVAL = 2f;
    private static final float DURATION = 6f;
    private static final int MAX_TARGETS = 3;

    private AreaEffects.Area activeArea;
    private float elapsed;
    private int pulses;

    private final Set<Feedable> targets =
            Collections.newSetFromMap(new IdentityHashMap<>());

    public void update(AreaEffects.Area area, float delta,
            boolean paused, List<? extends Feedable> geese) {

        if (!Float.isFinite(delta) || delta < 0f) {
            throw new IllegalArgumentException("Invalid delta");
        }

        if (paused) {
            return;
        }

        if (area == null) {
            clear();
            return;
        }

        if (area != activeArea) {
            clear();
            activeArea = area;
        }

        elapsed = Math.min(DURATION, elapsed + delta);

        while (pulses < 3 && elapsed >= (pulses + 1) * INTERVAL) {
            feed(geese);
            pulses++;
        }
    }

    private void feed(List<? extends Feedable> geese) {
        for (Feedable goose : geese) {
            if (!goose.isHungry()
                    || !activeArea.contains(goose.getTargetX(), goose.getTargetY())) {
                continue;
            }

            if (targets.contains(goose)
                    || targets.size() < MAX_TARGETS) {
                targets.add(goose);
                goose.feed();
            }
        }
    }

    public int getPulseCount() {
        return pulses;
    }

    public void clear() {
        activeArea = null;
        elapsed = 0f;
        pulses = 0;
        targets.clear();
    }
}
