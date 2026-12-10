package uk.ac.york.eng1.goosepatrol.core;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.item.*;
import uk.ac.york.eng1.goosepatrol.effects.EffectManager;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SecretGardenChallengeTest {

    private List<Feedable> targets(int count) {
        List<Feedable> result=new ArrayList<>();
        for(int i=0;i<count;i++) {
            Feedable g=mock(Feedable.class);
            when(g.isHungry()).thenReturn(true);
            result.add(g);
        }
        return result;
    }

    @Test void allDifficultiesHaveEnoughFood() {
        for(Difficulty difficulty:Difficulty.values()) {
            var stock=new SecretGardenChallenge(difficulty).stock();
            assertTrue(stock.minimumFeeds()>=stock.geese()*3);
        }
    }

    @Test void entranceMustBeDiscoveredFirst() {
        var c=new SecretGardenChallenge(Difficulty.EASY);
        assertFalse(c.enter(targets(5),new EffectManager()));
        assertEquals(SecretGardenChallenge.State.HIDDEN,c.state());
        assertThrows(IllegalStateException.class,c::inventory);
    }

    @Test void discoveryOccursOnlyOnce() {
        var c=new SecretGardenChallenge(Difficulty.EASY);
        assertTrue(c.discover());
        assertFalse(c.discover());
    }

    @Test void wrongTargetCountIsRejected() {
        var c=new SecretGardenChallenge(Difficulty.NORMAL);
        c.discover();
        assertThrows(IllegalArgumentException.class,
                ()->c.enter(targets(5),new EffectManager()));
        assertEquals(SecretGardenChallenge.State.DISCOVERED,c.state());
    }

    @Test void repeatedTargetsAreRejected() {
        var c=new SecretGardenChallenge(Difficulty.EASY);
        var g=targets(1).get(0);
        c.discover();

        assertThrows(IllegalArgumentException.class,
                ()->c.enter(List.of(g,g,g,g,g),new EffectManager()));
    }

    @Test void challengeStockIsIndependentOfMainInventory() {
        var main=new Inventory(List.of());
        var c=new SecretGardenChallenge(Difficulty.NORMAL);

        c.discover();
        assertTrue(c.enter(targets(7),new EffectManager()));

        assertNotSame(main,c.inventory());
        assertEquals(12,c.inventory().getItems().get(0).getUses());
        assertEquals(5,c.inventory().getItems().get(1).getUses());
        assertEquals(2,c.inventory().getItems().get(2).getUses());
        assertEquals(1,c.inventory().getItems().get(3).getUses());

        c.inventory().getItems().get(0).addUses(4);
        assertEquals(20,main.getItems().get(0).getUses());
    }

    @Test void activeChallengeCannotBeReentered() {
        var c=new SecretGardenChallenge(Difficulty.EASY);
        c.discover();
        c.enter(targets(5),new EffectManager());

        assertFalse(c.enter(targets(5),new EffectManager()));
        assertFalse(c.checkCleared());
    }

    @Test void clearingLiveTargetListCannotFakeVictory() {
        var c=new SecretGardenChallenge(Difficulty.EASY);
        var geese=targets(5);

        c.discover();
        c.enter(geese,new EffectManager());
        geese.clear();

        assertEquals(5,c.remainingGeese());
        assertFalse(c.checkCleared());
    }

    @Test void rewardUnavailableWhileGeeseAreHungry() {
        var c=new SecretGardenChallenge(Difficulty.EASY);
        var main=new Inventory(List.of());

        c.discover();
        c.enter(targets(5),new EffectManager());

        assertFalse(c.claimReward(main,new PlayerVitals()));
        assertEquals(20,main.getItems().get(0).getUses());
    }

    @Test void clearingArenaUnlocksOneReward() {
        var c=new SecretGardenChallenge(Difficulty.EASY);
        var geese=targets(5);
        var main=new Inventory(List.of());
        var vitals=new PlayerVitals();

        c.discover();
        c.enter(geese,new EffectManager());

        for(var g:geese)
            when(g.isHungry()).thenReturn(false);

        assertTrue(c.checkCleared());
        assertFalse(c.completed());
        assertFalse(c.checkCleared());

        vitals.applyPressure(40);

        assertTrue(c.claimReward(main,vitals));
        assertEquals(30,main.getItems().get(0).getUses());
        assertEquals(14,main.getItems().get(1).getUses());
        assertEquals(2,main.getItems().get(2).getUses());
        assertEquals(80,vitals.getComposure());

        assertFalse(c.claimReward(main,vitals));
        assertEquals(30,main.getItems().get(0).getUses());
        assertTrue(c.completed());
    }

    @Test void rewardsCannotBePaidToTemporaryInventory() {
        var c=new SecretGardenChallenge(Difficulty.EASY);
        var geese=targets(5);
        c.discover();
        c.enter(geese,new EffectManager());

        for(var g:geese)
            when(g.isHungry()).thenReturn(false);

        assertTrue(c.checkCleared());

        assertThrows(IllegalArgumentException.class,
                ()->c.claimReward(c.inventory(),new PlayerVitals()));
        assertEquals(SecretGardenChallenge.State.CLEARED,c.state());
    }

    @Test void abandonmentCannotAwardFoodOrAllowReentry() {
        var c=new SecretGardenChallenge(Difficulty.HARD);
        var main=new Inventory(List.of());

        c.discover();
        c.enter(targets(10),new EffectManager());

        assertTrue(c.abandon());
        assertFalse(c.abandon());
        assertFalse(c.claimReward(main,new PlayerVitals()));
        assertFalse(c.enter(targets(10),new EffectManager()));
        assertEquals(20,main.getItems().get(0).getUses());
        assertFalse(c.completed());
    }
}
