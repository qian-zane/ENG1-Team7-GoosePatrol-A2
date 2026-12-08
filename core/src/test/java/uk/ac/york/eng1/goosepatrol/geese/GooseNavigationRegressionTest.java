package uk.ac.york.eng1.goosepatrol.geese;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.math.Rectangle;
import org.junit.jupiter.api.*;
import uk.ac.york.eng1.goosepatrol.CollisionManager;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GooseNavigationRegressionTest {
    private Graphics previous;
    private CollisionManager map;
    private PolygonSprite player;

    @BeforeEach void setup() {
        previous=Gdx.graphics;
        Gdx.graphics=mock(Graphics.class);
        when(Gdx.graphics.getDeltaTime()).thenReturn(0.1f);
        map=mock(CollisionManager.class);
        when(map.getWorldWidth()).thenReturn(1600f);
        when(map.getWorldHeight()).thenReturn(1280f);
        player=mock(PolygonSprite.class);
        when(player.getBoundingRectangle())
            .thenReturn(new Rectangle(1400,1100,32,32));
    }

    @AfterEach void cleanup() {
        Gdx.graphics=previous;
    }

    private Geese goose(float x,float y) throws Exception {
        Geese g=new Geese() {
            @Override protected void playSound(String p,float v) {}
        };
        var fx=Geese.class.getDeclaredField("GooseX");
        var fy=Geese.class.getDeclaredField("GooseY");
        fx.setAccessible(true);
        fy.setAccessible(true);
        fx.setFloat(g,x);
        fy.setFloat(g,y);
        return g;
    }

    @Test void invalidFeedRequirementRejected() {
        assertThrows(IllegalArgumentException.class,
            () -> new Geese(0,false));
    }

    @Test void feedCountersReflectProgress() throws Exception {
        var g=goose(100,100);
        assertEquals(3,g.getRequiredFeeds());
        g.feed();
        assertEquals(1,g.getCompletedFeeds());
    }

    @Test void zeroMultiplierPreventsMovement() throws Exception {
        var g=goose(100,100);
        g.GooseMove(player,map,List.of(g),500,122,0);
        assertEquals(100f,g.getX());
    }

    @Test void exactTargetDoesNotMoveGoose() throws Exception {
        var g=goose(100,100);
        g.GooseMove(player,map,List.of(g),
            g.getTargetX(),g.getTargetY(),1);
        assertEquals(100f,g.getX());
        assertEquals(100f,g.getY());
    }

    @Test void dispersedGooseDoesNotPursue() throws Exception {
        var g=goose(100,100);
        g.GooseFlyAway();
        g.GooseMove(player,map,List.of(g),500,122,1);
        assertEquals(100f,g.getX());
    }

    @Test void directPursuitMovesTowardsTarget() throws Exception {
        var g=goose(100,100);
        g.GooseMove(player,map,List.of(g),500,122,1,false);
        assertEquals(106.5f,g.getX(),0.01f);
        assertEquals(100f,g.getY(),0.01f);
    }

    @Test void speedResetRestoresDefault() throws Exception {
        var g=goose(100,100);
        g.SetGooseSpeed(2);
        g.GooseMove(player,map,List.of(g),500,122,1,false);
        assertEquals(113f,g.getX(),0.01f);
        g.ResetGooseSpeed();
        g.GooseMove(player,map,List.of(g),500,122,1,false);
        assertEquals(119.5f,g.getX(),0.01f);
    }

    @Test void movementCannotOvershootTarget() throws Exception {
        var g=goose(100,100);
        g.GooseMove(player,map,List.of(g),120,122,1,false);
        assertEquals(101f,g.getX(),0.01f);
    }

    @Test void movementCannotCrossWorldBoundary() throws Exception {
        var g=goose(0,100);
        g.GooseMove(player,map,List.of(g),-100,122,1,false);
        assertEquals(0f,g.getX(),0.01f);
    }

    @Test void movementCannotOverlapPlayer() throws Exception {
        var g=goose(100,100);
        Rectangle bounds=new Rectangle(138,100,32,32);
        when(player.getBoundingRectangle()).thenReturn(bounds);
        g.GooseMove(player,map,List.of(g),500,122,1,false);
        assertFalse(g.getBoundingRectangle().overlaps(bounds));
    }

    @Test void crowdAvoidancePreservesCollisionSafety() throws Exception {
        var g=goose(100,100);
        var other=goose(138,100);
        g.GooseMove(player,map,List.of(g,other),500,122,1,true);
        assertFalse(g.getBoundingRectangle()
            .overlaps(other.getBoundingRectangle()));
    }

    @Test void dispersedGooseDoesNotBlockMovement() throws Exception {
        var g=goose(100,100);
        var other=goose(138,100);
        other.GooseFlyAway();
        g.GooseMove(player,map,List.of(g,other),500,122,1,false);
        assertEquals(106.5f,g.getX(),0.01f);
    }

    @Test void gooseCannotCrossSolidWall() throws Exception {
        var g=goose(100,100);
        Rectangle wall=new Rectangle(138,0,30,1280);
        when(map.collidesWith(any(Rectangle.class)))
            .thenAnswer(i -> wall.overlaps(i.getArgument(0)));
        g.GooseMove(player,map,List.of(g),500,122,1,false);
        assertFalse(g.getBoundingRectangle().overlaps(wall));
    }

    @Test void ordinaryDrawUsesActualBounds() throws Exception {
        var g=goose(100,100);
        SpriteBatch batch=mock(SpriteBatch.class);
        Texture texture=mock(Texture.class);
        g.setBatch(batch);
        g.setTexture(texture);
        assertSame(batch,g.getBatch());
        g.draw();
        verify(batch).draw(texture,100f,100f,38f,44f);
    }

    @Test void chargeDrawRestoresBatchColour() throws Exception {
        var g=goose(100,100);
        SpriteBatch batch=mock(SpriteBatch.class);
        Texture texture=mock(Texture.class);
        Color colour=new Color(Color.GREEN);
        when(batch.getColor()).thenReturn(colour);
        when(texture.getWidth()).thenReturn(32);
        when(texture.getHeight()).thenReturn(32);
        g.setBatch(batch);
        g.setTexture(texture);
        g.drawApproach(true,-1,0);
        verify(batch,times(5)).draw(eq(texture),
            anyFloat(),anyFloat(),eq(38f),eq(44f));
        verify(batch).setColor(colour);
    }

    @Test void dispersedGooseIsNotRendered() throws Exception {
        var g=goose(100,100);
        SpriteBatch batch=mock(SpriteBatch.class);
        g.setBatch(batch);
        g.setTexture(mock(Texture.class));
        g.GooseFlyAway();
        g.draw();
        g.drawApproach(true,1,0);
        verifyNoInteractions(batch);
    }
}
