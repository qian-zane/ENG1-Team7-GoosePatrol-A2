package uk.ac.york.eng1.goosepatrol.geese;

import com.badlogic.gdx.graphics.g2d.PolygonSprite;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.CollisionManager;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class WaveGenerationTest {

    private CollisionManager map(boolean blocked) {
        var map = new TiledMap();
        var layer = new MapLayer();
        layer.setName("Collision");

        if (blocked) {
            layer.getObjects().add(
                    new RectangleMapObject(0, 0, 1600, 1280));
        }

        map.getLayers().add(layer);
        return new CollisionManager(map);
    }

    private PolygonSprite player() {
        return new PolygonSprite(
                new com.badlogic.gdx.graphics.g2d.PolygonRegion(
                    new com.badlogic.gdx.graphics.g2d.TextureRegion(),
                    new float[]{0, 0, 32, 0, 32, 32, 0, 32},
                    new short[]{0, 1, 2, 2, 3, 0}
                )
        ) {
            @Override
            public com.badlogic.gdx.math.Rectangle getBoundingRectangle() {
                return new com.badlogic.gdx.math.Rectangle(
                        800, 500, 32, 32);
            }
        };
    }

    @Test
    void firstWaveContainsTwoGeese() {
        var geese = new ArrayList<Geese>();
        var manager = new GooseWaveManager(geese, null, null);

        manager.NewWave(map(false), player());

        assertEquals(1, manager.getWaveCount());
        assertEquals(2, geese.size());
    }

    @Test
    void secondWaveContainsThreeNewGeese() {
        var geese = new ArrayList<Geese>();
        var manager = new GooseWaveManager(geese, null, null);

        manager.NewWave(map(false), player());
        geese.clear();
        manager.NewWave(map(false), player());

        assertEquals(2, manager.getWaveCount());
        assertEquals(3, geese.size());
    }

    @Test
    void failedSpawnDoesNotAdvanceWave() {
        var geese = new ArrayList<Geese>();
        var manager = new GooseWaveManager(geese, null, null);

        assertThrows(IllegalStateException.class,
                () -> manager.NewWave(map(true), player()));

        assertEquals(0, manager.getWaveCount());
        assertTrue(geese.isEmpty());
    }

    @Test
    void failedWavePreservesExistingGeese() {
        var geese = new ArrayList<Geese>();
        var existing = new Geese();
        geese.add(existing);

        var manager = new GooseWaveManager(geese, null, null);

        assertThrows(IllegalStateException.class,
                () -> manager.NewWave(map(true), player()));

        assertEquals(1, geese.size());
        assertSame(existing, geese.get(0));
        assertEquals(0, manager.getWaveCount());
    }

    @Test
    void generatedGeeseDoNotOverlap() {
        var geese = new ArrayList<Geese>();
        var manager = new GooseWaveManager(geese, null, null);

        manager.NewWave(map(false), player());

        assertFalse(geese.get(0).getBoundingRectangle()
                .overlaps(geese.get(1).getBoundingRectangle()));
    }

    @Test
    void generatedGeeseDoNotOverlapPlayer() {
        var geese = new ArrayList<Geese>();
        var manager = new GooseWaveManager(geese, null, null);
        var player = player();

        manager.NewWave(map(false), player);

        for (var goose : geese) {
            assertFalse(goose.getBoundingRectangle()
                    .overlaps(player.getBoundingRectangle()));
        }
    }


    @Test
    void bossAppearsOnlyInConfiguredFinalWave() {
        var geese = new ArrayList<Geese>();
        var manager = new GooseWaveManager(geese, null, null);
        manager.configureBoss(3, 10);

        for (int wave = 1; wave <= 3; wave++) {
            geese.clear();
            manager.NewWave(map(false), player());
            assertEquals(wave + 1, geese.size());
            assertEquals(wave == 3 ? 1L : 0L,
                    geese.stream().filter(Geese::isBoss).count());
        }
    }

    @Test
    void finalWaveBossDoesNotOverlapOtherGeese() {
        var geese = new ArrayList<Geese>();
        var manager = new GooseWaveManager(geese, null, null);
        manager.configureBoss(3, 15);
        for (int wave = 1; wave <= 3; wave++) {
            geese.clear();
            manager.NewWave(map(false), player());
        }
        for (int i = 0; i < geese.size(); i++) {
            assertFalse(geese.get(i).getBoundingRectangle()
                    .overlaps(player().getBoundingRectangle()));
            for (int j = i + 1; j < geese.size(); j++) {
                assertFalse(geese.get(i).getBoundingRectangle()
                        .overlaps(geese.get(j).getBoundingRectangle()));
            }
        }
    }

    @Test
    void invalidBossConfigurationIsRejected() {
        var manager = new GooseWaveManager(
                new ArrayList<Geese>(), null, null);
        assertThrows(IllegalArgumentException.class,
                () -> manager.configureBoss(0, 6));
        assertThrows(IllegalArgumentException.class,
                () -> manager.configureBoss(3, 0));
    }

}
