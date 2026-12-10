package uk.ac.york.eng1.goosepatrol;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SpawnPositionFinderTest {

    private WorldBounds world;
    private CollisionManager collision;
    private SpawnPositionFinder finder;

    @BeforeEach
    void setUp() {
        world = new WorldBounds(200, 200);

        TiledMap map = new TiledMap();
        MapLayer layer = new MapLayer();
        layer.setName("Collision");

        layer.getObjects().add(
                new RectangleMapObject(50, 50, 50, 50));

        map.getLayers().add(layer);

        collision = new CollisionManager(map);

        finder = new SpawnPositionFinder(
                world, collision, new Random(42));
    }

    @Test
    void detectsObstacleCollision() {
        assertTrue(collision.collidesWith(
                new Rectangle(60, 60, 16, 16)));
    }

    @Test
    void permitsUnobstructedArea() {
        assertFalse(collision.collidesWith(
                new Rectangle(10, 10, 16, 16)));
    }

    @Test
    void rejectsPickupInsideObstacle() {
        assertFalse(finder.isValid(
                new Rectangle(60, 60, 16, 16),
                List.of()));
    }

    @Test
    void rejectsPickupOutsideWorld() {
        assertFalse(finder.isValid(
                new Rectangle(195, 195, 16, 16),
                List.of()));
    }

    @Test
    void rejectsOverlapWithExistingPickup() {
        assertFalse(finder.isValid(
                new Rectangle(15, 15, 16, 16),
                List.of(new Rectangle(10, 10, 16, 16))));
    }

    @Test
    void acceptsValidPickupPosition() {
        assertTrue(finder.isValid(
                new Rectangle(120, 120, 16, 16),
                List.of()));
    }

    @Test
    void findsValidRandomPosition() {
        Vector2 position = finder.find(
                16, 16, List.of(), 100).orElseThrow();

        assertTrue(finder.isValid(
                new Rectangle(position.x, position.y, 16, 16),
                List.of()));
    }

    @Test
    void rejectsOversizedPickup() {
        assertTrue(finder.find(
                300, 16, List.of(), 100).isEmpty());
    }

    @Test
    void stopsWhenNoPositionIsAvailable() {
        assertTrue(finder.find(
                16, 16,
                List.of(new Rectangle(0, 0, 200, 200)),
                100).isEmpty());
    }

    @Test
    void rejectsInvalidAttemptLimit() {
        assertThrows(IllegalArgumentException.class,
                () -> finder.find(16, 16, List.of(), 0));
    }

    @Test
    void generatesFiveNonOverlappingPositions() {
        java.util.ArrayList<Rectangle> occupied =
                new java.util.ArrayList<>();

        for (int i = 0; i < 5; i++) {
            Vector2 position = finder.find(
                    16, 16, occupied, 100).orElseThrow();

            Rectangle candidate = new Rectangle(
                    position.x, position.y, 16, 16);

            assertTrue(finder.isValid(candidate, occupied));

            occupied.add(candidate);
        }

        assertEquals(5, occupied.size());
    }


    @Test
    void nearbyPositionIsValidAndReachable() {
        Rectangle origin=new Rectangle(10,120,16,16);
        var p=finder.findNearby(origin,16,16,List.of(origin))
                .orElseThrow();

        assertTrue(finder.isValid(
                new Rectangle(p.x,p.y,16,16),List.of(origin)));

        for(int i=1;i<=16;i++) {
            float t=i/16f;
            var route=new Rectangle(
                    origin.x+(p.x-origin.x)*t,
                    origin.y+(p.y-origin.y)*t,16,16);
            assertTrue(world.contains(route));
            assertFalse(collision.collidesWith(route));
        }
    }

    @Test
    void nearbyPositionFailsWhenWorldIsOccupied() {
        assertTrue(finder.findNearby(
                new Rectangle(10,10,16,16),16,16,
                List.of(new Rectangle(0,0,200,200))).isEmpty());
    }

    @Test
    void nearbyPositionAvoidsBlockedDirectRoute() {
        Rectangle origin=new Rectangle(10,60,16,16);
        var p=finder.findNearby(origin,16,16,List.of(origin))
                .orElseThrow();

        for(int i=1;i<=16;i++) {
            float t=i/16f;
            var route=new Rectangle(
                    origin.x+(p.x-origin.x)*t,
                    origin.y+(p.y-origin.y)*t,16,16);
            assertFalse(collision.collidesWith(route));
        }
    }

}
