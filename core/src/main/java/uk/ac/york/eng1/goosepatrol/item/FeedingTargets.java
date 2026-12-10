// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.item;

import java.util.ArrayList;
import java.util.List;

/** Shared target selection for actual feeding and visual previews. */
public final class FeedingTargets {
    private FeedingTargets() {}

    public static List<Feedable> select(Item item, float x, float y,
            List<? extends Feedable> geese) {
        if (item.getUses() <= 0) return List.of();

        boolean bread = item instanceof Bread;
        boolean oats = item instanceof Oats;

        if (!bread && !oats && !(item instanceof GoldenCorn)) {
            return List.of();
        }

        double radius = GameplayBalance.targetRadius(item);
        double best = radius * radius;
        Feedable nearest = null;
        List<Feedable> result = new ArrayList<>();

        for (Feedable goose : geese) {
            if (!goose.isHungry()) continue;

            double dx = (double) goose.getTargetX() - x;
            double dy = (double) goose.getTargetY() - y;
            double distance = dx * dx + dy * dy;

            if (distance > radius * radius) continue;

            if (bread) {
                result.add(goose);
                if (result.size() >= GameplayBalance.BREAD_MAX_TARGETS)
                    break;
            } else if (nearest == null || distance < best
                    || (oats && distance == best)) {
                nearest = goose;
                best = distance;
            }
        }

        if (!bread && nearest != null) result.add(nearest);
        return result;
    }
}
