package uk.ac.york.eng1.goosepatrol.item;

import java.util.Comparator;
import java.util.List;

/**
 * A2: Reusable feeding behaviour with a configurable
 * range and maximum number of affected targets.
 */
public abstract class TargetedFood extends Item {

    private final float range;
    private final int maxTargets;

    protected TargetedFood(
            String name, int uses, float range, int maxTargets) {
        super(name, uses);

        if (!Float.isFinite(range) || range < 0) {
            throw new IllegalArgumentException("Invalid range");
        }

        if (maxTargets < 1 || maxTargets > 10) {
            throw new IllegalArgumentException("Invalid target limit");
        }

        this.range = range;
        this.maxTargets = maxTargets;
    }

    public float getRange() {
        return range;
    }

    public int getMaxTargets() {
        return maxTargets;
    }

    private double distanceSquared(
            Feedable target, float x, float y) {
        double dx = (double) target.getX() - x;
        double dy = (double) target.getY() - y;
        return dx * dx + dy * dy;
    }

    @Override
    protected boolean apply(
            float x, float y, List<? extends Feedable> geese) {

        double limit = (double) range * range;

        List<? extends Feedable> targets = geese.stream()
                .filter(Feedable::isHungry)
                .filter(g -> distanceSquared(g, x, y) <= limit)
                .sorted(Comparator.comparingDouble(
                        g -> distanceSquared(g, x, y)))
                .limit(maxTargets)
                .toList();

        targets.forEach(Feedable::feed);
        return !targets.isEmpty();
    }
}
