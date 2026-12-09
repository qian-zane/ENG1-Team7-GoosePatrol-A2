package uk.ac.york.eng1.goosepatrol.item;

import java.util.List;

/** A2: Applies up to three feeds to one nearby hungry goose. */
public final class GoldenCorn extends Item {

    private static final float RANGE = 100f;

    public GoldenCorn(int uses) {
        super("Golden Corn", uses);
    }

    @Override
    protected boolean apply(float x, float y,
            List<? extends Feedable> geese) {
        var targets = FeedingTargets.select(this,x,y,geese);
        for (Feedable target : targets) {
            for (int i=0; i<3 && target.isHungry(); i++)
                target.feed();
        }
        return !targets.isEmpty();
    }

    /** Returns the actual item targeting radius. */
    public float getTargetRadius() {
        return RANGE;
    }
}
