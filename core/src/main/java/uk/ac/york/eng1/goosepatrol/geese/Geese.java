package uk.ac.york.eng1.goosepatrol.geese;

import uk.ac.york.eng1.goosepatrol.item.Feedable;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.PolygonSprite;
import com.badlogic.gdx.math.Rectangle;
import uk.ac.york.eng1.goosepatrol.CollisionManager;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import java.util.List;


/**
 * Base class for geese
 */

public class Geese implements Feedable
{
    private final uk.ac.york.eng1.goosepatrol.mechanics
            .ObstacleSteering steering =
            new uk.ac.york.eng1.goosepatrol.mechanics.ObstacleSteering();

    private float GooseX;
    private float GooseY;
    private float Fullness = 0;
    private final float DefaultGooseSpeed = 65f;
    private float GooseSpeed = DefaultGooseSpeed;
    private float GooseWidth = 38f;
    private float GooseHeight = 44f;
    private final float MaxFullness;
    private final boolean boss;
    private boolean hasFlownAway = false;
    private SpriteBatch batch;
    private Texture texture;

    /**
     * Places the goose on clear ground away from the player.
     *
     * @param collisionManager the map collision checker
     * @param player the current player
     * @param geese the current geese
     */
    public void placeSpawn(
        CollisionManager collisionManager, PolygonSprite player, List<Geese> geese) {
        for (int attempt = 0; attempt < 100; attempt++) {
            // Spawn in the central area south of the main building.
            GooseX = 220f + (float) Math.random() * (1180f - GooseWidth);
            GooseY = 380f + (float) Math.random() * (220f - GooseHeight);

            Rectangle spawnBounds = getBoundingRectangle();

            if (spawnBounds.x >= 0f
                    && spawnBounds.y >= 0f
                    && spawnBounds.x + spawnBounds.width
                        <= collisionManager.getWorldWidth()
                    && spawnBounds.y + spawnBounds.height
                        <= collisionManager.getWorldHeight()
                    && !collisionManager.collidesWith(spawnBounds) && !spawnBounds.overlaps(player.getBoundingRectangle()) && !overlapsGoose(spawnBounds, geese)) {
                return;
            }
        }

        throw new IllegalStateException("No clear goose spawn position found");
    }

    /**
     * Places a training goose close to the player on clear ground.
     * Preserves its existing safe spawn if no nearby position is available.
     */
    public boolean placeTrainingSpawn(
            CollisionManager collision, PolygonSprite player) {
        Rectangle pb = player.getBoundingRectangle();
        float px = pb.x + pb.width / 2f;
        float py = pb.y + pb.height / 2f;

        for (float distance : new float[]{76f, 96f, 120f}) {
            for (int direction = 0; direction < 8; direction++) {
                double angle = direction * Math.PI / 4;
                float x = px + (float)Math.cos(angle) * distance
                        - GooseWidth / 2f;
                float y = py + (float)Math.sin(angle) * distance
                        - GooseHeight / 2f;
                Rectangle candidate = new Rectangle(
                        x, y, GooseWidth, GooseHeight);

                if (x < 0 || y < 0
                        || x + GooseWidth > collision.getWorldWidth()
                        || y + GooseHeight > collision.getWorldHeight()
                        || candidate.overlaps(pb)
                        || collision.collidesWith(candidate)) continue;

                GooseX = x;
                GooseY = y;
                return true;
            }
        }
        return false;
    }

    public Geese() {
        this(3, false);
    }

    public Geese(int requiredFeeds, boolean boss) {
        if (requiredFeeds <= 0) {
            throw new IllegalArgumentException("Invalid feeding requirement");
        }
        this.boss = boss;
        this.MaxFullness = requiredFeeds * 4f;

        if (boss) {
            GooseWidth *= 1.5f;
            GooseHeight *= 1.5f;
        }

        int bound = (int) (Math.random() * 2);
        int side = (int) (Math.random() * 2);

        switch (bound) {
            case 0:
                this.GooseX = side == 0 ? 10f : 1590f;
                this.GooseY = (int) (Math.random() * 1260) + 11;
                break;
            case 1:
                this.GooseX = (int) (Math.random() * 1580) + 11;
                this.GooseY = side == 0 ? 10f : 1270;
        } // switch ends here

        // Keep the complete goose inside the map when it spawns.
        GooseX = Math.max(0f, Math.min(GooseX, 1600f - GooseWidth));
        GooseY = Math.max(0f, Math.min(GooseY, 1280f - GooseHeight));
    } // constructor ends here

    /** Positions a new goose inside an optional challenge arena. */
    public void placeArenaSpawn(float x,float y,Rectangle arena) {
        Rectangle candidate=new Rectangle(x,y,GooseWidth,GooseHeight);
        if(!arena.contains(candidate))
            throw new IllegalArgumentException("Invalid arena spawn");

        GooseX=x;
        GooseY=y;
    }

    /** Moves within the isolated challenge boundary. */
    public void moveInArena(Rectangle arena,Rectangle player,
            List<Geese> others,float delta,float multiplier) {
        if(hasFlownAway || multiplier<=0f) return;

        float dx=player.x+player.width/2f-getTargetX();
        float dy=player.y+player.height/2f-getTargetY();
        float distance=(float)Math.hypot(dx,dy);

        if(distance<=0f) return;

        float movement=Math.min(distance,
                DefaultGooseSpeed*multiplier*delta);

        Rectangle resolved=
                uk.ac.york.eng1.goosepatrol.mechanics.SafeMovement.resolve(
                    getBoundingRectangle(),
                    dx/distance*movement,
                    dy/distance*movement,
                    b->!arena.contains(b)
                        || b.overlaps(player)
                        || overlapsGoose(b,others));

        GooseX=resolved.x;
        GooseY=resolved.y;
    }

    public int getRequiredFeeds() {
        return Math.round(MaxFullness / 4f);
    }

    public int getCompletedFeeds() {
        return Math.round(Fullness / 4f);
    }

    public boolean isBoss() {
        return boss;
    }

    protected void playSound(String path, float vol) {
        uk.ac.york.eng1.goosepatrol.audio.GameAudio.playSound(path, vol);
    }

    public void SetGooseSpeed(float imp)
    {
        GooseSpeed *= imp;
    }

    public void ResetGooseSpeed()
    {
        playSound("audio/honk.wav", 1.0f);
        GooseSpeed = DefaultGooseSpeed;
    }

    public void GooseFlyAway()
    {
        if (hasFlownAway) return;

        this.hasFlownAway = true;
        this.Fullness = this.MaxFullness;
        playSound("audio/flap.wav", 1.0f);
    }

    @Override
    public float getX()
    {
        return GooseX;
    }

    @Override
    public float getY()
    {
        return GooseY;
    }

    /**
     * Returns the goose's collision bounds in map coordinates.
     *
     * @return the goose's bounding rectangle
     */
    public Rectangle getBoundingRectangle() {
        return new Rectangle(GooseX, GooseY, GooseWidth, GooseHeight);
    }

    /**
     * Checks whether bounds overlap another active goose.
     *
     * @param bounds the proposed collision bounds
     * @param geese the current geese
     * @return whether another goose blocks the position
     */
    private boolean overlapsGoose(Rectangle bounds, List<Geese> geese) {
        for (Geese other : geese) {
            if (other != this && !other.getFlownAway()
                && bounds.overlaps(other.getBoundingRectangle())) {
                return true;
            }
        }
        return false;
    }

    /**
     * How full the goose is, used by the HUD feed bar.
     * @return a value from 0 (empty) to 1 (full)
     */
    @Override
    public float getFeedLevel()
    {
        return Fullness / MaxFullness;
    }

    @Override
    public boolean isHungry()
    {
        return this.Fullness < this.MaxFullness;
    }

    @Override
    public void feed()
    {
        if (hasFlownAway) return;


        playSound("audio/eat.wav", 0.6f);

        Fullness += 4;
        if (Fullness >= MaxFullness)
        {
            GooseFlyAway();
        }
    }

    public void GooseMove(
            PolygonSprite player,
            CollisionManager collisionManager,
            List<Geese> geese) {

        GooseMove(player, collisionManager, geese,
                player.getX() + player.getWidth() / 2f,
                player.getY() + player.getHeight() / 2f,
                1f);
    }

    /**
     * A2: Moves towards a gameplay target using an independent
     * temporary speed multiplier.
     */
    public void GooseMove(
            PolygonSprite player,
            CollisionManager collisionManager,
            List<Geese> geese,
            float playerX,
            float playerY,
            float speedMultiplier) {
        GooseMove(player, collisionManager, geese,
                playerX, playerY, speedMultiplier, true);
    }

    public void GooseMove(
            PolygonSprite player,
            CollisionManager collisionManager,
            List<Geese> geese,
            float playerX, float playerY,
            float speedMultiplier, boolean navigate) {

        if (this.hasFlownAway || speedMultiplier <= 0f) {
            return;
        }

        float dx = playerX - (GooseX + GooseWidth / 2);
        float dy = playerY - (GooseY + GooseHeight / 2);
        float distance = (float) Math.sqrt(dx * dx + dy * dy);
        if (distance == 0)
        {
            return;
        }
        dx /= distance;
        dy /= distance;

        // A2: Prevent overshooting the movement target.
        float movement = Math.min(distance,
                GooseSpeed * speedMultiplier
                * Gdx.graphics.getDeltaTime());

        float moveX = dx * movement;
        float moveY = dy * movement;

        if (navigate && movement > 0f) {
            float angle = steering.direction(
                    getBoundingRectangle(),
                    dx * distance, dy * distance, movement,
                    bounds -> bounds.x < 0f
                        || bounds.y < 0f
                        || bounds.x + bounds.width
                            > collisionManager.getWorldWidth()
                        || bounds.y + bounds.height
                            > collisionManager.getWorldHeight()
                        || collisionManager.collidesWith(bounds));

            moveX = (float)Math.cos(angle) * movement;
            moveY = (float)Math.sin(angle) * movement;
        } else {
            steering.reset();
        }

        Rectangle resolved =
                uk.ac.york.eng1.goosepatrol.mechanics
                    .SafeMovement.resolve(
                        getBoundingRectangle(),
                        moveX, moveY,
                        bounds ->
                            bounds.x < 0f
                            || bounds.y < 0f
                            || bounds.x + bounds.width > collisionManager.getWorldWidth()
                            || bounds.y + bounds.height > collisionManager.getWorldHeight()
                            || collisionManager.collidesWith(bounds)
                            || bounds.overlaps(
                                player.getBoundingRectangle())
                            || overlapsGoose(bounds, geese));

        if (navigate && movement > 0f
                && Math.hypot(resolved.x-GooseX,
                              resolved.y-GooseY) < movement*0.2f) {

            float heading = (float)Math.atan2(moveY,moveX);

            for (int i=1;i<=6;i++) {
                boolean moved = false;

                for (int side : new int[]{1,-1}) {
                    float angle = heading
                            + side*i*(float)Math.PI/12f;

                    Rectangle alternative =
                        uk.ac.york.eng1.goosepatrol.mechanics
                            .SafeMovement.resolve(
                                getBoundingRectangle(),
                                (float)Math.cos(angle)*movement,
                                (float)Math.sin(angle)*movement,
                                bounds -> bounds.x < 0f
                                    || bounds.y < 0f
                                    || bounds.x+bounds.width
                                        > collisionManager.getWorldWidth()
                                    || bounds.y+bounds.height
                                        > collisionManager.getWorldHeight()
                                    || collisionManager.collidesWith(bounds)
                                    || bounds.overlaps(
                                        player.getBoundingRectangle())
                                    || overlapsGoose(bounds,geese));

                    if (Math.hypot(alternative.x-GooseX,
                            alternative.y-GooseY)>movement*0.5f) {
                        resolved=alternative;
                        moved=true;
                        break;
                    }
                }
                if (moved) break;
            }
        }

        GooseX = resolved.x;
        GooseY = resolved.y;
    }

    public boolean getFlownAway() {
        return this.hasFlownAway;
    }

    public SpriteBatch getBatch()
    {
        return batch;
    }

    public void setBatch(SpriteBatch batch)
    {
        this.batch = batch;
    }

    public void setTexture(Texture texture)
    {
        this.texture = texture;
    }


    /** A2: Visual-only approach pose and charge afterimages. */
    public void drawApproach(boolean charging, float dx, float dy) {
        if (batch == null || texture == null || hasFlownAway) {
            return;
        }

        com.badlogic.gdx.graphics.Color previous =
                new com.badlogic.gdx.graphics.Color(batch.getColor());

        try {
            if (charging) {
                for (int i = 5; i >= 1; i--) {
                    batch.setColor(1f, 1f, 1f, 0.09f * (6 - i));

                    batch.draw(texture,
                            GooseX - dx * i * 14f,
                            GooseY - dy * i * 14f,
                            GooseWidth, GooseHeight);
                }
            }

            batch.setColor(1f, 0.92f, 0.85f, 1f);

            float stretch = charging ? 1.35f : 1.12f + 0.06f * (float) Math.sin(System.nanoTime() / 100000000.0);

            batch.draw(texture,
                    GooseX - GooseWidth * (stretch - 1f) / 2f,
                    GooseY,
                    GooseWidth * stretch,
                    GooseHeight,
                    0, 0,
                    texture.getWidth(), texture.getHeight(),
                    dx < 0f, false);

        } finally {
            batch.setColor(previous);
        }
    }

    public void draw()
    {
        if (batch == null || texture == null || hasFlownAway)
        {
            return;
        }
        batch.draw(texture, GooseX, GooseY, GooseWidth, GooseHeight);
    }




    @Override
    public float getTargetX() {
        return getBoundingRectangle().x
                + getBoundingRectangle().width / 2f;
    }

    @Override
    public float getTargetY() {
        return getBoundingRectangle().y
                + getBoundingRectangle().height / 2f;
    }
}
