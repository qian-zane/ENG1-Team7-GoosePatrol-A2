package uk.ac.york.eng1.goosepatrol;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MapDimensionTest {

    private TiledMap createMap() {
        var map = new TiledMap();
        var layer = new MapLayer();
        layer.setName("Collision");
        map.getLayers().add(layer);
        return map;
    }

    @Test
    void readsActualMapDimensions() {
        var map = createMap();
        map.getProperties().put("width", 100);
        map.getProperties().put("height", 80);
        map.getProperties().put("tilewidth", 32);
        map.getProperties().put("tileheight", 32);

        var collision = new CollisionManager(map);

        assertEquals(3200f, collision.getWorldWidth());
        assertEquals(2560f, collision.getWorldHeight());
    }

    @Test
    void missingPropertiesUseCompatibleDefaults() {
        var collision = new CollisionManager(createMap());

        assertEquals(1600f, collision.getWorldWidth());
        assertEquals(1280f, collision.getWorldHeight());
    }

    @Test
    void invalidDimensionsUseFallback() {
        var map = createMap();
        map.getProperties().put("width", -1);
        map.getProperties().put("tilewidth", 32);

        assertEquals(1600f,
                new CollisionManager(map).getWorldWidth());
    }
}
