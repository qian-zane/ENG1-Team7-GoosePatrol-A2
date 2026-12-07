package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;
import java.util.Comparator;

/** A2: Applies up to three feeds to one nearby hungry goose. */
public final class GoldenCorn extends Item {

    private static final float RANGE = 100f;

    public GoldenCorn(int uses) {
        super("Golden Corn", uses);
    }

    private double distanceSquared(Feedable goose, float x, float y) {
        double dx = goose.getTargetX() - x;
        double dy = goose.getTargetY() - y;
        return dx * dx + dy * dy;
    }

    @Override
    protected boolean apply(float x, float y,
            List<? extends Feedable> geese) {

        Feedable target = geese.stream()
                .filter(Feedable::isHungry)
                .filter(g -> distanceSquared(g, x, y) <= RANGE * RANGE)
                .min(Comparator.comparingDouble(
                        g -> distanceSquared(g, x, y)))
                .orElse(null);

        if (target == null) {
            return false;
        }

        for (int i = 0; i < 3 && target.isHungry(); i++) {
            target.feed();
        }

        return true;
    }

    /** Returns the actual item targeting radius. */
    public float getTargetRadius() {
        return RANGE;
    }
}
