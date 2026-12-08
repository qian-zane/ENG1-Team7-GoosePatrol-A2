package uk.ac.york.eng1.goosepatrol.item;

import uk.ac.york.eng1.goosepatrol.core.Difficulty;

/** Central configuration for gameplay resource balancing. */
public final class GameplayBalance {

    private GameplayBalance() {}

    public static final float OATS_RADIUS = 70f;
    public static final float BREAD_RADIUS = 100f;
    public static final int BREAD_MAX_TARGETS = 3;
    public static final float CAST_RANGE = 220f;

    public record StartingStock(
            int oats, int bread, int energyDrinks,
            int rubberDucks, int frozenPeas) {}

    public static StartingStock startingStock(Difficulty difficulty) {
        return switch (difficulty) {
            case EASY -> new StartingStock(20, 8, 3, 3, 3);
            case NORMAL -> new StartingStock(16, 6, 3, 2, 3);
            case HARD -> new StartingStock(12, 5, 2, 2, 2);
        };
    }
}
