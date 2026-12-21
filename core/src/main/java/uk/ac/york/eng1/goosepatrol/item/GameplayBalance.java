// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.item;

import uk.ac.york.eng1.goosepatrol.core.Difficulty;

/** Central configuration for gameplay resource balancing. */
public final class GameplayBalance {

    private GameplayBalance() {}

    public static final float OATS_RADIUS = 70f;
    public static final float BREAD_RADIUS = 100f;
    public static final int BREAD_MAX_TARGETS = 3;
    public static final float CAST_RANGE = 220f;

    public static float targetRadius(Item item) {
        if (item instanceof Oats oats) return oats.getTargetRadius();
        if (item instanceof Bread bread) return bread.getTargetRadius();
        if (item instanceof GoldenCorn corn) return corn.getTargetRadius();
        if (item instanceof AreaItem area) return area.getTargetRadius();
        return 0f;
    }

    public static boolean isTargeted(Item item) {
        return item instanceof Oats
                || item instanceof Bread
                || item instanceof GoldenCorn
                || item instanceof AreaItem;
    }

    public static boolean withinCastRange(
            float playerX, float playerY,
            float targetX, float targetY) {
        double dx = (double) targetX - playerX;
        double dy = (double) targetY - playerY;
        return dx * dx + dy * dy
                <= CAST_RANGE * CAST_RANGE;
    }

    public record StartingStock(
            int oats, int bread, int energyDrinks,
            int rubberDucks, int frozenPeas) {}

    public static StartingStock startingStock(Difficulty difficulty) {
        return switch (difficulty) {
            case EASY -> new StartingStock(20, 8, 3, 3, 3);
            case NORMAL -> new StartingStock(16, 6, 3, 2, 3);
            case HARD -> new StartingStock(18, 8, 2, 2, 2);
        };
    }
}
