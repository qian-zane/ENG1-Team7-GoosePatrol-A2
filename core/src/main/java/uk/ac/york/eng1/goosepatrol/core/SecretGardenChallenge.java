// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.core;

import java.util.List;
import java.util.Objects;
import uk.ac.york.eng1.goosepatrol.item.*;
import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals;

/**
 * Optional single-attempt challenge with isolated targets and food.
 * Main-round time, rendering and screen transitions are coordinated
 * externally. Rewards are granted only once after clearing the arena.
 */
public final class SecretGardenChallenge {

    public enum State {
        HIDDEN, DISCOVERED, ACTIVE, CLEARED, REWARDED, FAILED
    }

    public record Stock(
            int geese,int oats,int bread,int corn,int peas) {

        public int minimumFeeds() {
            return oats+bread+corn*3;
        }
    }

    public static final int REWARD_OATS=10;
    public static final int REWARD_BREAD=4;
    public static final int REWARD_CORN=2;
    public static final int REWARD_CALM=20;
    public static final int ACHIEVEMENT_BONUS=500;

    private final Stock stock;
    private State state=State.HIDDEN;
    private List<? extends Feedable> originalTargets=List.of();
    private Inventory challengeInventory;

    public SecretGardenChallenge(Difficulty difficulty) {
        stock=switch(difficulty) {
            case EASY -> new Stock(5,10,3,2,1);
            case NORMAL -> new Stock(7,12,5,2,1);
            case HARD -> new Stock(10,16,6,3,1);
        };
    }

    public State state() {
        return state;
    }

    public Stock stock() {
        return stock;
    }

    public boolean discover() {
        if(state!=State.HIDDEN) return false;
        state=State.DISCOVERED;
        return true;
    }

    public boolean enter(List<? extends Feedable> targets,
                         EffectManager challengeEffects) {
        if(state!=State.DISCOVERED) return false;

        Objects.requireNonNull(challengeEffects);
        var snapshot=List.copyOf(targets);

        if(snapshot.size()!=stock.geese()
                || snapshot.stream().distinct().count()!=stock.geese()
                || snapshot.stream().anyMatch(g->!g.isHungry())) {
            throw new IllegalArgumentException(
                    "Invalid challenge targets");
        }

        challengeInventory=Inventory.withItems(snapshot,List.of(
                new Oats(stock.oats(),GameplayBalance.OATS_RADIUS),
                new Bread(stock.bread(),GameplayBalance.BREAD_RADIUS),
                new GoldenCorn(stock.corn()),
                new FrozenPeas(stock.peas(),challengeEffects)));

        originalTargets=snapshot;
        state=State.ACTIVE;
        return true;
    }

    public Inventory inventory() {
        if(challengeInventory==null) {
            throw new IllegalStateException("Challenge not entered");
        }
        return challengeInventory;
    }

    public int remainingGeese() {
        return (int)originalTargets.stream()
                .filter(Feedable::isHungry).count();
    }

    public boolean checkCleared() {
        if(state!=State.ACTIVE || remainingGeese()!=0)
            return false;

        state=State.CLEARED;
        return true;
    }

    public boolean claimReward(Inventory mainInventory,
                               PlayerVitals mainVitals) {
        if(state!=State.CLEARED) return false;

        Objects.requireNonNull(mainInventory);
        Objects.requireNonNull(mainVitals);

        if(mainInventory==challengeInventory) {
            throw new IllegalArgumentException(
                    "Rewards must go to main inventory");
        }

        mainInventory.addItem(new Oats(
                REWARD_OATS,GameplayBalance.OATS_RADIUS));
        mainInventory.addItem(new Bread(
                REWARD_BREAD,GameplayBalance.BREAD_RADIUS));
        mainInventory.addItem(new GoldenCorn(REWARD_CORN));
        mainVitals.restoreComposure(REWARD_CALM);

        state=State.REWARDED;
        return true;
    }

    public boolean abandon() {
        if(state!=State.ACTIVE && state!=State.CLEARED)
            return false;

        state=State.FAILED;
        return true;
    }

    public boolean completed() {
        return state==State.REWARDED;
    }
}
