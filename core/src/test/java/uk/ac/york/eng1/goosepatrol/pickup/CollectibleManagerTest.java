package uk.ac.york.eng1.goosepatrol.pickup;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Rectangle;

import org.junit.jupiter.api.Test;

import uk.ac.york.eng1.goosepatrol.CollisionManager;
import uk.ac.york.eng1.goosepatrol.SpawnPositionFinder;
import uk.ac.york.eng1.goosepatrol.WorldBounds;
import uk.ac.york.eng1.goosepatrol.item.*;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class CollectibleManagerTest {

    private final CollectibleManager manager =
            new CollectibleManager();

    private SpawnPositionFinder finder() {
        TiledMap map = new TiledMap();

        MapLayer layer = new MapLayer();
        layer.setName("Collision");

        map.getLayers().add(layer);

        return new SpawnPositionFinder(
                new WorldBounds(1600, 1280),
                new CollisionManager(map),
                new Random(42));
    }

    private void spawn() {
        manager.spawn(
                List.of(new GoldenCorn(1)),
                finder(),
                List.of());
    }

    @Test
    void spawnsRequestedNumber() {
        manager.spawn(
                List.of(new Oats(1, 32),
                        new Bread(1, 100),
                        new GoldenCorn(1)),
                finder(), List.of());

        assertEquals(3, manager.getPickups().size());
    }

    @Test
    void pickupAddsItemToInventory() {
        spawn();

        Inventory bag = new Inventory(List.of());

        manager.collect(
                manager.getPickups().get(0).bounds(), bag);

        assertTrue(bag.getItems().stream()
                .anyMatch(i -> i instanceof GoldenCorn));
    }

    @Test
    void pickupRemovedAfterCollection() {
        spawn();

        manager.collect(
                manager.getPickups().get(0).bounds(),
                new Inventory(List.of()));

        assertTrue(manager.getPickups().isEmpty());
    }

    @Test
    void cannotCollectSamePickupTwice() {
        spawn();

        Inventory bag = new Inventory(List.of());

        Rectangle position =
                manager.getPickups().get(0).bounds();

        assertEquals(1, manager.collect(position, bag).size());
        assertEquals(0, manager.collect(position, bag).size());
    }

    @Test
    void collectionDoesNotCountAsItemUse() {
        spawn();

        Inventory bag = new Inventory(List.of());

        manager.collect(
                manager.getPickups().get(0).bounds(), bag);

        assertEquals(0, bag.getUsed());
    }

    @Test
    void distantPlayerCannotCollect() {
        spawn();

        assertTrue(manager.collect(
                new Rectangle(-100, -100, 32, 32),
                new Inventory(List.of())).isEmpty());

        assertEquals(1, manager.getPickups().size());
    }

    @Test
    void pickupsDoNotOverlap() {
        manager.spawn(
                List.of(new GoldenCorn(1),
                        new GoldenCorn(1),
                        new GoldenCorn(1)),
                finder(), List.of());

        var pickups = manager.getPickups();

        for (int i = 0; i < pickups.size(); i++) {
            for (int j = i + 1; j < pickups.size(); j++) {
                assertFalse(pickups.get(i).bounds()
                        .overlaps(pickups.get(j).bounds()));
            }
        }
    }

    @Test
    void avoidsOccupiedArea() {
        Rectangle occupied = new Rectangle(0, 0, 800, 600);

        manager.spawn(
                List.of(new GoldenCorn(1)),
                finder(), List.of(occupied));

        assertFalse(manager.getPickups().get(0)
                .bounds().overlaps(occupied));
    }

    @Test
    void clearRemovesAllPickups() {
        spawn();
        manager.clear();

        assertTrue(manager.getPickups().isEmpty());
    }

    @Test
    void pickupListCannotBeModified() {
        spawn();

        assertThrows(UnsupportedOperationException.class,
                () -> manager.getPickups().clear());
    }
}
