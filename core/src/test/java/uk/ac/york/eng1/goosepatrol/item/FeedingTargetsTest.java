package uk.ac.york.eng1.goosepatrol.item;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FeedingTargetsTest {

    private Feedable goose(float x, float y, boolean hungry) {
        Feedable g = mock(Feedable.class);
        when(g.getTargetX()).thenReturn(x);
        when(g.getTargetY()).thenReturn(y);
        when(g.isHungry()).thenReturn(hungry);
        return g;
    }

    @Test void depletedFoodHasNoTargets() {
        var g = goose(0,0,true);
        assertTrue(FeedingTargets.select(
                new Oats(0,70),0,0,List.of(g)).isEmpty());
    }

    @Test void emptyWorldHasNoTargets() {
        assertTrue(FeedingTargets.select(
                new Oats(1,70),0,0,List.of()).isEmpty());
    }

    @Test void oatsSelectNearestHungryGoose() {
        var far = goose(50,0,true);
        var near = goose(10,0,true);
        var full = goose(1,0,false);

        assertEquals(List.of(near),FeedingTargets.select(
                new Oats(1,70),0,0,List.of(far,full,near)));
    }

    @Test void oatsIncludesExactBoundary() {
        var g = goose(70,0,true);
        assertEquals(List.of(g),FeedingTargets.select(
                new Oats(1,70),0,0,List.of(g)));
    }

    @Test void oatsExcludesOutsideBoundary() {
        var g = goose(70.01f,0,true);
        assertTrue(FeedingTargets.select(
                new Oats(1,70),0,0,List.of(g)).isEmpty());
    }

    @Test void oatsPreservesLastTargetTieRule() {
        var a = goose(-10,0,true);
        var b = goose(10,0,true);
        assertEquals(List.of(b),FeedingTargets.select(
                new Oats(1,70),0,0,List.of(a,b)));
    }

    @Test void breadLimitsTargetsToThree() {
        var a = goose(10,0,true);
        var b = goose(20,0,true);
        var c = goose(30,0,true);
        var d = goose(40,0,true);

        assertEquals(List.of(a,b,c),FeedingTargets.select(
                new Bread(1,100),0,0,List.of(a,b,c,d)));
    }

    @Test void breadExcludesFullAndDistantGeese() {
        var full = goose(0,0,false);
        var far = goose(101,0,true);
        var valid = goose(100,0,true);

        assertEquals(List.of(valid),FeedingTargets.select(
                new Bread(1,100),0,0,List.of(full,far,valid)));
    }

    @Test void cornSelectsOneNearestGoose() {
        var a = goose(20,0,true);
        var b = goose(5,0,true);

        assertEquals(List.of(b),FeedingTargets.select(
                new GoldenCorn(1),0,0,List.of(a,b)));
    }

    @Test void cornPreservesFirstTargetTieRule() {
        var a = goose(-10,0,true);
        var b = goose(10,0,true);

        assertEquals(List.of(a),FeedingTargets.select(
                new GoldenCorn(1),0,0,List.of(a,b)));
    }

    @Test void previewDoesNotFeedOrConsumeItems() {
        var g = goose(0,0,true);
        var food = new Oats(2,70);

        assertEquals(List.of(g),FeedingTargets.select(
                food,0,0,List.of(g)));

        verify(g,never()).feed();
        assertEquals(2,food.getUses());
    }

    @Test void actualOatsFeedingMatchesPreview() {
        var a = goose(30,0,true);
        var b = goose(10,0,true);
        var food = new Oats(2,70);

        assertEquals(List.of(b),FeedingTargets.select(
                food,0,0,List.of(a,b)));

        assertTrue(food.apply(0,0,List.of(a,b)));
        verify(b).feed();
        verify(a,never()).feed();
    }

    @Test void actualBreadFeedingMatchesPreview() {
        var a = goose(10,0,true);
        var b = goose(20,0,true);
        var c = goose(30,0,true);
        var d = goose(40,0,true);
        var food = new Bread(1,100);
        var geese = List.of(a,b,c,d);

        assertEquals(List.of(a,b,c),
                FeedingTargets.select(food,0,0,geese));

        assertTrue(food.apply(0,0,geese));
        verify(a).feed();
        verify(b).feed();
        verify(c).feed();
        verify(d,never()).feed();
    }

    @Test void cornStopsFeedingWhenGooseIsFull() {
        var g = goose(0,0,true);
        when(g.isHungry()).thenReturn(true,true,false);

        assertTrue(new GoldenCorn(1).apply(
                0,0,List.of(g)));

        verify(g,times(1)).feed();
    }

    @Test void cornAppliesAtMostThreeFeeds() {
        var g = goose(0,0,true);

        assertTrue(new GoldenCorn(1).apply(
                0,0,List.of(g)));

        verify(g,times(3)).feed();
    }
}
