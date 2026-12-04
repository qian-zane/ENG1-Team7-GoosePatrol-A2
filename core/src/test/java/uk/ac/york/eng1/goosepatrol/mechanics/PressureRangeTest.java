package uk.ac.york.eng1.goosepatrol.mechanics;

import com.badlogic.gdx.math.Rectangle;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PressureRangeTest {

    private final Rectangle goose =
            new Rectangle(0, 0, 38, 44);

    private Rectangle player(float x, float y) {
        return new Rectangle(x, y, 32, 32);
    }

    @Test
    void overlappingRectanglesHaveZeroDistance() {
        assertEquals(0f,
                PressureRange.distance(goose, player(10, 10)));
    }

    @Test
    void touchingRectanglesHaveZeroDistance() {
        assertEquals(0f,
                PressureRange.distance(goose, player(38, 0)));
    }

    @Test
    void horizontalDistanceUsesRectangleEdges() {
        assertEquals(20f,
                PressureRange.distance(goose, player(58, 0)));
    }

    @Test
    void verticalDistanceUsesRectangleEdges() {
        assertEquals(20f,
                PressureRange.distance(goose, player(0, 64)));
    }

    @Test
    void diagonalDistanceIsEuclidean() {
        assertEquals(5f,
                PressureRange.distance(goose, player(41, 48)));
    }

    @Test
    void normalAttackIncludesBoundary() {
        assertTrue(PressureRange.normalPressureRange(
                goose, player(62, 0)));
    }

    @Test
    void normalAttackRejectsOutsideBoundary() {
        assertFalse(PressureRange.normalPressureRange(
                goose, player(63, 0)));
    }

    @Test
    void chargeHasGreaterReachThanNormalAttack() {
        Rectangle p = player(75, 0);

        assertFalse(PressureRange.normalPressureRange(goose, p));
        assertTrue(PressureRange.rushPressureRange(goose, p));
    }

    @Test
    void chargeIncludesBoundary() {
        assertTrue(PressureRange.rushPressureRange(
                goose, player(80, 0)));
    }

    @Test
    void chargeRejectsOutsideBoundary() {
        assertFalse(PressureRange.rushPressureRange(
                goose, player(81, 0)));
    }
}
