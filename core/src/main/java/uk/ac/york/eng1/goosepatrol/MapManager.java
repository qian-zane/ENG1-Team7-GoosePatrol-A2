package uk.ac.york.eng1.goosepatrol;

//Import the needed classes for map loading, camera control and map rendering.
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;
//The purpose of ManagerMap is handling the loading, rendering and camera management of the map.
/** Manages the game map and associated world services. */
public class MapManager {
    //map stores the map data, tiles, layers and objects loaded from the TMX file.
    private TiledMap map;
    //mapRenderer creates and handles the rendering process
    private OrthogonalTiledMapRenderer mapRenderer;
    //camera controls the visible part of the map.
    private OrthographicCamera camera;
    //collisionManager is for detecting collision between the player and objects.
    private CollisionManager collisionManager;

    // A2: Dimensions derived from the loaded TMX map.
    private final WorldBounds worldBounds;


    public MapManager(){
        //Uses libGDX for loading TMX file and covert it to a TiledMap object.
        map = new TmxMapLoader().load("maps/Campus-Goose Patrol.tmx");

        int columns = map.getProperties().get("width", Integer.class);
        int rows = map.getProperties().get("height", Integer.class);
        int tileWidth = map.getProperties().get("tilewidth", Integer.class);
        int tileHeight = map.getProperties().get("tileheight", Integer.class);

        worldBounds = new WorldBounds(
                (float) columns * tileWidth,
                (float) rows * tileHeight);
        //Creates a renderer for the loaded orthogonal tile map.
        mapRenderer = new OrthogonalTiledMapRenderer(map);
        //Creates a camera that can view the game world without perspective distortion.
        camera = new OrthographicCamera();
        //Configures the camera to view world-unit area.
        camera.setToOrtho(false,
                worldBounds.getWidth(),
                worldBounds.getHeight());
        //Updates the internal matrices of the camera.
        camera.update();

        collisionManager = new CollisionManager(map);
    }
//Updates the camera, assigns it to the map renderer and renders the map onto the screen.
    public void render(){
        camera.update();
        mapRenderer.setView(camera);
        mapRenderer.render();
    }
    //Returns the camera objects so other classes are able to access it.
    public OrthographicCamera getCamera(){
        return camera;
    }
    //Returns the CollisionManager so other classes can access it.
    public CollisionManager getCollisionManager(){
        return collisionManager;
    }
    //Releases the resources when they are no longer needed.
    public WorldBounds getWorldBounds() {
        return worldBounds;
    }

    public SpawnPositionFinder createSpawnPositionFinder(
            java.util.Random random) {
        return new SpawnPositionFinder(
                worldBounds, collisionManager, random);
    }

    public void dispose(){
        mapRenderer.dispose();
        map.dispose();
    }


}
