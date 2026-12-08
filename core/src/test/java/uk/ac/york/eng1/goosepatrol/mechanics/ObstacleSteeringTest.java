package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.math.Rectangle;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ObstacleSteeringTest {

    @Test void clearGroundKeepsDirectPursuit() {
        var s = new ObstacleSteering();
        assertEquals(0f,s.direction(
                new Rectangle(0,0,10,10),
                100,0,2,r -> false),0.001f);
    }

    @Test void obstacleChangesHeading() {
        var s = new ObstacleSteering();
        var wall = new Rectangle(10,-20,20,50);
        float angle = s.direction(
                new Rectangle(0,0,10,10),
                100,0,2,wall::overlaps);
        assertTrue(Math.abs(angle)>0.1f);
    }

    @Test void navigatesAroundRectangularBuilding() {
        var s = new ObstacleSteering();
        var wall = new Rectangle(40,20,60,80);
        var goose = new Rectangle(10,50,10,10);

        for (int i=0;i<500;i++) {
            float dx = 140-goose.x-5;
            float dy = 55-goose.y-5;
            if (Math.hypot(dx,dy)<4) return;

            float step = Math.min(2f,(float)Math.hypot(dx,dy));
            float angle = s.direction(goose,dx,dy,step,wall::overlaps);
            var next = new Rectangle(goose);
            next.x += (float)Math.cos(angle)*step;
            next.y += (float)Math.sin(angle)*step;

            assertFalse(wall.overlaps(next));
            goose.set(next);
        }

        fail("Goose failed to reach the target around the building");
    }

    @Test void resetRestoresDirectPursuit() {
        var s = new ObstacleSteering();
        var wall = new Rectangle(10,-20,20,50);
        var b = new Rectangle(0,0,10,10);

        s.direction(b,100,0,2,wall::overlaps);
        s.reset();

        assertEquals(0f,s.direction(b,100,0,2,r -> false),0.001f);
    }
}
