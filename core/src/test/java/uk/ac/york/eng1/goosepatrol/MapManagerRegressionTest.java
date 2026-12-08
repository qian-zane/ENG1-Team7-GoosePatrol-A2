package uk.ac.york.eng1.goosepatrol;

import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.tiled.*;
import com.badlogic.gdx.maps.tiled.renderers.*;
import com.badlogic.gdx.utils.GdxNativesLoader;
import org.junit.jupiter.api.Test;
import java.util.Random;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MapManagerRegressionTest {
    static { GdxNativesLoader.load(); }

    @Test void mapDimensionsAndResourcesAreManaged() {
        TiledMap map=spy(new TiledMap());
        map.getProperties().put("width",50);
        map.getProperties().put("height",40);
        map.getProperties().put("tilewidth",32);
        map.getProperties().put("tileheight",32);

        MapLayer layer=new MapLayer();
        layer.setName("Collision");
        map.getLayers().add(layer);

        try(var loaders=mockConstruction(TmxMapLoader.class,
                (m,c)->when(m.load(anyString())).thenReturn(map));
            var renderers=mockConstruction(
                OrthogonalTiledMapRenderer.class)) {

            MapManager manager=new MapManager();

            assertEquals(1600f,manager.getWorldBounds().getWidth());
            assertEquals(1280f,manager.getWorldBounds().getHeight());
            assertEquals(1600f,manager.getCollisionManager().getWorldWidth());
            assertNotNull(manager.createSpawnPositionFinder(new Random(42)));

            manager.render();
            var renderer=renderers.constructed().get(0);
            verify(renderer).setView(manager.getCamera());
            verify(renderer).render();

            manager.dispose();
            verify(renderer).dispose();
            verify(map).dispose();
        }
    }
}
