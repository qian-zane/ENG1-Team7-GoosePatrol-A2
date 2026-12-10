package uk.ac.york.eng1.goosepatrol.item;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Stores items, the selected slot and successful item uses.
 */
public class Inventory {

    private final List<Item> items;
    private final List<? extends Feedable> geese;

    /**
     * A2: Creates the expanded starting inventory for a round.
     */
    public Inventory(
            List<? extends Feedable> geese,
            uk.ac.york.eng1.goosepatrol.effects.EffectManager effects,
            uk.ac.york.eng1.goosepatrol.effects.AreaEffects areas) {
        this(geese);
        addItem(new EnergyDrink(3, effects));
        addItem(new RubberDuck(3, areas));
        addItem(new FrozenPeas(3, effects));
    }


    /** Creates a difficulty-balanced starting inventory. */
    public Inventory(
            List<? extends Feedable> geese,
            uk.ac.york.eng1.goosepatrol.effects.EffectManager effects,
            uk.ac.york.eng1.goosepatrol.effects.AreaEffects areas,
            uk.ac.york.eng1.goosepatrol.core.Difficulty difficulty) {
        this(geese);
        var stock = GameplayBalance.startingStock(difficulty);
        items.clear();
        addItem(new Oats(stock.oats(), GameplayBalance.OATS_RADIUS));
        addItem(new Bread(stock.bread(), GameplayBalance.BREAD_RADIUS));
        addItem(new EnergyDrink(stock.energyDrinks(), effects));
        addItem(new RubberDuck(stock.rubberDucks(), areas));
        addItem(new FrozenPeas(stock.frozenPeas(), effects));
    }

    /**
     * Creates an isolated inventory with explicitly supplied items.
     * Used by optional challenges without changing the main inventory.
     */
    public static Inventory withItems(
            List<? extends Feedable> geese,
            List<? extends Item> stock) {
        if (stock.isEmpty()) {
            throw new IllegalArgumentException("Empty inventory");
        }

        Inventory inventory = new Inventory(geese);
        inventory.items.clear();

        for (Item item : stock) {
            inventory.addItem(item);
        }

        return inventory;
    }

    private int slot;
    private int used;

    /**
     * Creates a starting inventory containing oats and bread.
     *
     * @param geese live list of feeding targets
     * @throws NullPointerException if geese is null
     */
    public Inventory(List<? extends Feedable> geese) {
        this.geese = Objects.requireNonNull(
            geese, "Geese list cannot be null"
        );

        this.items = new ArrayList<>();
        this.slot = 0;
        this.used = 0;

        // Starting quantities and distances can be adjusted here.
        this.items.add(new Oats(20, 56));
        this.items.add(new Bread(10, 130));
    }

    /**
     * Adds an item or combines its uses with an item of the same class.
     *
     * @param item item to add
     * @throws NullPointerException if item is null
     */
    public void addItem(Item item) {
        Objects.requireNonNull(item, "Item cannot be null");

        for (Item stored : this.items) {
            if (stored.getClass() == item.getClass()) {
                stored.addUses(item.getUses());
                return;
            }
        }

        Item selected = items.isEmpty() ? null : getSelected();

        if (isFood(item)) {
            items.add(getFoodCount(), item);
        } else {
            items.add(item);
        }

        if (selected != null) {
            slot = items.indexOf(selected);
        }
    }

    /** Identifies supplies that directly contribute to feeding. */
    public static boolean isFood(Item item) {
        return item instanceof Oats
                || item instanceof Bread
                || item instanceof GoldenCorn
                || item instanceof PicnicBasket;
    }

    /** Number of food slots at the beginning of the inventory. */
    public int getFoodCount() {
        int count = 0;
        for (Item item : items) {
            if (isFood(item)) count++;
        }
        return count;
    }

    /**
     * Returns the inventory items.
     *
     * @return an unmodifiable view of the items
     */
    public List<Item> getItems() {
        return Collections.unmodifiableList(this.items);
    }

    /**
     * Returns the selected item.
     *
     * @return selected item
     */
    public Item getSelected() {
        return this.items.get(this.slot);
    }

    /**
     * Selects an inventory slot.
     * Invalid slots leave the current selection unchanged.
     *
     * @param slot requested slot, counting from zero
     * @return true if the slot exists
     */
    public boolean select(int slot) {
        if (slot < 0 || slot >= this.items.size()) {
            return false;
        }

        this.slot = slot;
        return true;
    }

    /**
     * Returns the zero-based selected inventory slot.
     *
     * @return selected slot index
     */
    public int getSelectedIndex() {
        return this.slot;
    }

    /**
     * Selects the next item, wrapping around at the end.
     */
    public void selectNext() {
        this.slot = (this.slot + 1) % this.items.size();
    }

    /**
     * Selects the previous item, wrapping around at the beginning.
     */
    public void selectPrevious() {
        this.slot = Math.floorMod(this.slot - 1, this.items.size());
    }

    /**
     * Uses the selected item at a world position.
     *
     * @param x world x position
     * @param y world y position
     * @return true if the selected item was successfully used
     */
    public boolean use(float x, float y) {
        Item item = this.getSelected();

        if (!item.use(x, y, this.geese)) {
            return false;
        }

        // One successful action counts once, including group feeding.
        this.used++;
        return true;
    }

    /**
     * Returns the total number of successful item uses.
     *
     * @return item usage counter
     */
    public int getUsed() {
        return this.used;
    }
}
