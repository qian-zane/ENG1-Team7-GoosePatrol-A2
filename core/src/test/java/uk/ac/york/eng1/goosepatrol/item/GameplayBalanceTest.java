package uk.ac.york.eng1.goosepatrol.item;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameplayBalanceTest {

    @Test
    void castAtPlayerPositionIsAllowed() {
        assertTrue(GameplayBalance.withinCastRange(
                100, 100, 100, 100));
    }

    @Test
    void castAtExactBoundaryIsAllowed() {
        assertTrue(GameplayBalance.withinCastRange(
                100, 100, 320, 100));
    }

    @Test
    void castOutsideBoundaryIsRejected() {
        assertFalse(GameplayBalance.withinCastRange(
                100, 100, 320.01f, 100));
    }

    @Test
    void diagonalDistanceUsesCircularBoundary() {
        assertTrue(GameplayBalance.withinCastRange(
                0, 0, 150, 150));
        assertFalse(GameplayBalance.withinCastRange(
                0, 0, 160, 160));
    }

    @Test
    void nonFiniteTargetIsRejected() {
        assertFalse(GameplayBalance.withinCastRange(
                0, 0, Float.NaN, 0));
    }
}
