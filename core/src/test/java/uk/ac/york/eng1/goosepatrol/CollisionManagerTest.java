package uk.ac.york.eng1.goosepatrol;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Rectangle;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * A2 collision regression tests.
 * Contributor: Qian Cao.
 */
class CollisionManagerTest {

    private CollisionManager createManager() {
        TiledMap map = new TiledMap();

        MapLayer layer = new MapLayer();
        layer.setName("Collision");

        layer.getObjects().add(
                new RectangleMapObject(50, 50, 50, 50));

        layer.getObjects().add(
                new RectangleMapObject(150, 150, 30, 30));

        map.getLayers().add(layer);

        return new CollisionManager(map);
    }

    @Test
    void rejectsMissingCollisionLayer() {
        assertThrows(IllegalArgumentException.class,
                () -> new CollisionManager(new TiledMap()));
    }

    @Test
    void detectsFirstObstacle() {
        assertTrue(createManager().collidesWith(
                new Rectangle(60, 60, 10, 10)));
    }

    @Test
    void detectsSecondObstacle() {
        assertTrue(createManager().collidesWith(
                new Rectangle(155, 155, 10, 10)));
    }

    @Test
    void detectsPartialOverlap() {
        assertTrue(createManager().collidesWith(
                new Rectangle(45, 45, 10, 10)));
    }

    @Test
    void permitsAdjacentRectangle() {
        assertFalse(createManager().collidesWith(
                new Rectangle(40, 50, 10, 10)));
    }

    @Test
    void permitsOpenSpace() {
        assertFalse(createManager().collidesWith(
                new Rectangle(110, 110, 20, 20)));
    }
}
