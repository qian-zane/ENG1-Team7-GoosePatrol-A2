package uk.ac.york.eng1.goosepatrol.geese;

import java.util.List;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.PolygonSprite;
import uk.ac.york.eng1.goosepatrol.CollisionManager;

/** Manages goose waves and tracks satisfied geese. */
public class GooseWaveManager
{

    private List<Geese> geese;
    private int waveCount;

    private java.util.function.IntUnaryOperator waveSize =
            wave -> 1 + wave;

    /** Configures the round's wave progression. */
    public void configureWaveSize(
            java.util.function.IntUnaryOperator waveSize) {
        this.waveSize = java.util.Objects.requireNonNull(waveSize);
    }

    private int bossWave = -1;
    private int bossFeeds = 6;

    public void configureBoss(int finalWave, int requiredFeeds) {
        if (finalWave <= 0 || requiredFeeds <= 0) {
            throw new IllegalArgumentException("Invalid boss configuration");
        }
        bossWave = finalWave;
        bossFeeds = requiredFeeds;
    }

    // A2: cumulative number of satisfied geese in this round.
    private int geeseSatisfied;

    public int getGeeseSatisfied() {
        return geeseSatisfied;
    }
    private SpriteBatch batch;
    private Texture gooseTexture;

    public GooseWaveManager(List<Geese> geese, SpriteBatch batch, Texture gooseTexture)
    {
        this.geese = geese;
        this.batch = batch;
        this.gooseTexture = gooseTexture;
        this.waveCount = 0;
    }

    /**
     * A2: Generates a complete wave before updating round state.
     * Failed spawning leaves the existing wave unchanged.
     */
    public void NewWave(CollisionManager collisionManager, PolygonSprite player) {
        int nextWave = waveCount + 1;
        int numberOfGeese = waveSize.applyAsInt(nextWave);
        if (numberOfGeese <= 0) {
            throw new IllegalStateException("Invalid wave size");
        }

        List<Geese> generated = new java.util.ArrayList<>();
        List<Geese> occupied = new java.util.ArrayList<>(geese);

        for (int i = 0; i < numberOfGeese; i++) {
            Geese newGoose = nextWave == bossWave && i == numberOfGeese - 1
                    ? new Geese(bossFeeds, true)
                    : new Geese();
            newGoose.placeSpawn(collisionManager, player, occupied);
            newGoose.setBatch(batch);
            newGoose.setTexture(gooseTexture);

            generated.add(newGoose);
            occupied.add(newGoose);
        }

        geese.addAll(generated);
        waveCount = nextWave;
    }

    public int getWaveCount()
    {
        return waveCount;
    }

    public List<Geese> getGeese()
    {
        return geese;
    }

    public void removeFlownGeese()
    {
        int previousSize = geese.size();
        geese.removeIf(Geese::getFlownAway);
        geeseSatisfied += previousSize - geese.size();
    }


}
