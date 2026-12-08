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
        "Feed up to three geese within range.",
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
        "Slow geese around you by 50% for 6 seconds.",
        "textures/items/frozen-peas.png",
        "Click to activate."
    );

    public static final ItemMetadata GOLDEN_CORN = new ItemMetadata(
        "Golden Corn",
        "Feed one goose three times.",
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
        "Freeze all geese for 4 seconds.",
        "textures/items/time-watch.png",
        "Click to activate."
    );

    public static final ItemMetadata PICNIC_BASKET = new ItemMetadata(
        "Picnic Basket",
        "Feed up to three distinct geese over 6 seconds.",
        "textures/items/picnic-basket.png",
        "Click to place the basket."
    );

    public static final ItemMetadata MYSTERY_POTION = new ItemMetadata(
        "Mystery Potion",
        "Trigger a random temporary effect.",
        "textures/items/mystery-potion.png",
        "Click to discover its effect."
    );

    /**
     * A2: Shared metadata lookup for inventory and world pickups.
     */
    public static ItemMetadata forItem(Item item) {
        ItemMetadata custom = item.customMetadata();
        if (custom != null) return custom;

        if (item instanceof Oats) return OATS;
        if (item instanceof Bread) return BREAD;
        if (item instanceof EnergyDrink) return ENERGY_DRINK;
        if (item instanceof RubberDuck) return RUBBER_DUCK;
        if (item instanceof FrozenPeas) return FROZEN_PEAS;
        if (item instanceof GoldenCorn) return GOLDEN_CORN;
        if (item instanceof Umbrella) return UMBRELLA;
        if (item instanceof TimeWatch) return TIME_WATCH;
        if (item instanceof PicnicBasket) return PICNIC_BASKET;
        if (item instanceof MysteryPotion) return MYSTERY_POTION;

        return new ItemMetadata(
                item.getName(),
                "Use this item during the round.",
                "",
                "Left click to use.");
    }
}
