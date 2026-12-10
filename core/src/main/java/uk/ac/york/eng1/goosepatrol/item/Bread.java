// A2: Modified inherited source; original A1 code retained in Git history.
package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;

/**
 * Feeds hungry targets around a clicked position.
 */
public class Bread extends Item {

    private final float radius;

    /**
     * Creates bread.
     *
     * @param uses starting number of uses
     * @param radius feeding radius in world units
     * @throws IllegalArgumentException if uses is negative or radius is
     *         negative or non-finite
     */
    public Bread(int uses, float radius) {
        super("Bread", uses);

        if (!Float.isFinite(radius) || radius < 0) {
            throw new IllegalArgumentException("Invalid feeding radius");
        }

        this.radius = radius;
    }

    /**
     * Feeds up to three hungry targets within the feeding radius.
     *
     * @param x world x position
     * @param y world y position
     * @param geese current feeding targets
     * @return true if at least one target was fed
     */
    @Override
    protected boolean apply(float x, float y,
            List<? extends Feedable> geese) {
        var targets = FeedingTargets.select(this,x,y,geese);
        for (Feedable target : targets) target.feed();
        return !targets.isEmpty();
    }

    /** Returns the actual item targeting radius. */
    public float getTargetRadius() {
        return radius;
    }
}
