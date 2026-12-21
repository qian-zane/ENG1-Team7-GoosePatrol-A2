// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.hidden_event;

import java.util.List;
import java.util.Random;

/**
 * Intermittent campus weather with at most one active cloud.
 * Timers advance only during active gameplay.
 */
public final class PersistentWeather {

    public static final int CLOUD_COUNT = 1;
    private static final float MARGIN = 120f;

    public record Cloud(float x, float y,
                        float vx, float vy) {}

    private final Random random;
    private Cloud cloud;
    private float width, height;
    private float remaining;

    public PersistentWeather() {
        this(new Random());
    }

    public PersistentWeather(Random random) {
        this.random = random;
    }

    private float between(float min, float max) {
        return min + random.nextFloat()*(max-min);
    }

    public void initialise(float width, float height) {
        if (!Float.isFinite(width)
                || !Float.isFinite(height)
                || width <= 0f || height <= 0f)
            throw new IllegalArgumentException("Invalid world bounds");

        this.width = width;
        this.height = height;
        cloud = null;
        remaining = between(30f,60f);
    }

    public List<Cloud> clouds() {
        return cloud == null
                ? List.of()
                : List.of(cloud);
    }

    private void spawn() {
        float mx = Math.min(MARGIN,width/4f);
        float my = Math.min(MARGIN,height/4f);

        double angle = random.nextDouble()*Math.PI*2;
        float speed = between(12f,18f);

        cloud = new Cloud(
                between(mx,width-mx),
                between(my,height-my),
                (float)Math.cos(angle)*speed,
                (float)Math.sin(angle)*speed);

        remaining = between(15f,25f);
    }

    public void update(float delta) {
        if (!Float.isFinite(delta) || delta < 0f)
            throw new IllegalArgumentException("Invalid delta");

        if (delta == 0f) return;

        remaining -= delta;

        if (remaining <= 0f) {
            if (cloud == null) {
                spawn();
            } else {
                cloud = null;
                remaining = between(30f,60f);
            }
            return;
        }

        if (cloud == null) return;

        float mx = Math.min(MARGIN,width/4f);
        float my = Math.min(MARGIN,height/4f);

        float x = cloud.x()+cloud.vx()*delta;
        float y = cloud.y()+cloud.vy()*delta;
        float vx = cloud.vx();
        float vy = cloud.vy();

        if (x < mx || x > width-mx) {
            x = Math.max(mx,Math.min(width-mx,x));
            vx = -vx;
        }

        if (y < my || y > height-my) {
            y = Math.max(my,Math.min(height-my,y));
            vy = -vy;
        }

        cloud = new Cloud(x,y,vx,vy);
    }
}
