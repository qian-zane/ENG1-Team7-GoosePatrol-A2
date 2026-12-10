// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.pickup;

import com.badlogic.gdx.math.Rectangle;
import uk.ac.york.eng1.goosepatrol.SpawnPositionFinder;
import uk.ac.york.eng1.goosepatrol.item.Inventory;
import uk.ac.york.eng1.goosepatrol.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Manages collectible placement and collection. */
public final class CollectibleManager {

    public record Pickup(Item item, float x, float y) {

        public Rectangle bounds() {
            return new Rectangle(x, y, 32f, 32f);
        }
    }

    private final List<Pickup> pickups = new ArrayList<>();

    public void spawn(
            List<Item> items,
            SpawnPositionFinder finder,
            List<Rectangle> occupied) {

        List<Rectangle> blocked = new ArrayList<>(occupied);
        List<Pickup> generated = new ArrayList<>();

        for (Item item : items) {
            Objects.requireNonNull(item);

            var position = finder.find(32f, 32f, blocked, 1000)
                    .orElseThrow(() ->
                            new IllegalStateException(
                                    "Unable to place pickup"));

            Pickup pickup = new Pickup(
                    item, position.x, position.y);

            generated.add(pickup);
            blocked.add(pickup.bounds());
        }

        pickups.clear();
        pickups.addAll(generated);
    }

    public void placeTrainingPickup(Item item, float x, float y) {
        pickups.clear();
        pickups.add(new Pickup(Objects.requireNonNull(item), x, y));
    }

    public List<Pickup> getPickups() {
        return List.copyOf(pickups);
    }

    public List<Item> collect(
            Rectangle playerBounds, Inventory inventory) {

        List<Item> collected = new ArrayList<>();

        var iterator = pickups.iterator();

        while (iterator.hasNext()) {
            Pickup pickup = iterator.next();

            if (pickup.bounds().overlaps(playerBounds)) {
                inventory.addItem(pickup.item());
                collected.add(pickup.item());
                iterator.remove();
            }
        }

        return List.copyOf(collected);
    }

    public void clear() {
        pickups.clear();
    }
}
