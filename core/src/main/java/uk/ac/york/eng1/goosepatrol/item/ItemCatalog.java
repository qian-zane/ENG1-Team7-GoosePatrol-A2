package uk.ac.york.eng1.goosepatrol.item;

/**
 * A2: Shared item information for inventory and pickup displays.
 */
public final class ItemCatalog {

    private ItemCatalog() {
    }

    public static final ItemMetadata OATS = new ItemMetadata(
        "Oats",
        "Feed one goose near the target position.",
        "textures/items/oats.png",
        "Click near a hungry goose."
    );

    public static final ItemMetadata BREAD = new ItemMetadata(
        "Bread",
        "Feed up to ten geese within range.",
        "textures/items/bread.png",
        "Click near a group of geese."
    );

    public static final ItemMetadata ENERGY_DRINK = new ItemMetadata(
        "Energy Drink",
        "Move 50% faster for 8 seconds.",
        "textures/items/energy-drink.png",
        "Click to activate."
    );

    public static final ItemMetadata RUBBER_DUCK = new ItemMetadata(
        "Rubber Duck",
        "Attract nearby geese for 8 seconds.",
        "textures/items/rubber-duck.png",
        "Click to place a decoy."
    );

    public static final ItemMetadata FROZEN_PEAS = new ItemMetadata(
        "Frozen Peas",
        "Slow nearby geese by 50% for 6 seconds.",
        "textures/items/frozen-peas.png",
        "Click near a group of geese."
    );

    public static final ItemMetadata GOLDEN_CORN = new ItemMetadata(
        "Golden Corn",
        "Fully feed one hungry goose.",
        "textures/items/golden-corn.png",
        "Click near a hungry goose."
    );

    public static final ItemMetadata UMBRELLA = new ItemMetadata(
        "Umbrella",
        "Repel nearby geese for 6 seconds.",
        "textures/items/umbrella.png",
        "Click to activate."
    );

    public static final ItemMetadata TIME_WATCH = new ItemMetadata(
        "Time Watch",
        "Temporarily freeze nearby geese.",
        "textures/items/time-watch.png",
        "Click to activate."
    );

    public static final ItemMetadata PICNIC_BASKET = new ItemMetadata(
        "Picnic Basket",
        "Create a temporary feeding zone.",
        "textures/items/picnic-basket.png",
        "Click to place the basket."
    );

    public static final ItemMetadata MYSTERY_POTION = new ItemMetadata(
        "Mystery Potion",
        "Trigger a random temporary effect.",
        "textures/items/mystery-potion.png",
        "Click to discover its effect."
    );
}
