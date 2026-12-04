package uk.ac.york.eng1.goosepatrol.mechanics;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MovementDirectionTest {

    private static final float EPS = 0.0001f;

    @Test
    void noInputDoesNotMove() {
        assertTrue(MovementDirection.resolve(
                false,false,false,false).isZero());
    }

    @Test
    void movesLeft() {
        assertEquals(-1f, MovementDirection.resolve(
                true,false,false,false).x, EPS);
    }

    @Test
    void movesRight() {
        assertEquals(1f, MovementDirection.resolve(
                false,true,false,false).x, EPS);
    }

    @Test
    void movesUp() {
        assertEquals(1f, MovementDirection.resolve(
                false,false,true,false).y, EPS);
    }

    @Test
    void movesDown() {
        assertEquals(-1f, MovementDirection.resolve(
                false,false,false,true).y, EPS);
    }

    @Test
    void horizontalOppositesCancel() {
        assertTrue(MovementDirection.resolve(
                true,true,false,false).isZero());
    }

    @Test
    void verticalOppositesCancel() {
        assertTrue(MovementDirection.resolve(
                false,false,true,true).isZero());
    }

    @Test
    void allDirectionsCancel() {
        assertTrue(MovementDirection.resolve(
                true,true,true,true).isZero());
    }

    @Test
    void diagonalMovementIsNormalised() {
        assertEquals(1f, MovementDirection.resolve(
                true,false,true,false).len(), EPS);
    }

    @Test
    void allDiagonalDirectionsHaveEqualSpeed() {
        for (boolean left : new boolean[]{true,false}) {
            for (boolean up : new boolean[]{true,false}) {
                assertEquals(1f, MovementDirection.resolve(
                        left,!left,up,!up).len(), EPS);
            }
        }
    }

    @Test
    void oppositeHorizontalInputsPreserveVerticalMovement() {
        var direction = MovementDirection.resolve(
                true,true,true,false);
        assertEquals(0f, direction.x, EPS);
        assertEquals(1f, direction.y, EPS);
    }

    @Test
    void displacementUsesSpeedAndDelta() {
        assertEquals(80f, MovementDirection.displacement(
                false,true,false,false,160f,0.5f).x, EPS);
    }

    @Test
    void diagonalDisplacementHasSameDistance() {
        assertEquals(80f, MovementDirection.displacement(
                false,true,true,false,160f,0.5f).len(), EPS);
    }

    @Test
    void zeroDeltaDoesNotMove() {
        assertTrue(MovementDirection.displacement(
                false,true,false,false,160f,0f).isZero());
    }

    @Test
    void zeroSpeedDoesNotMove() {
        assertTrue(MovementDirection.displacement(
                false,true,false,false,0f,1f).isZero());
    }

    @Test
    void rejectsNegativeSpeed() {
        assertThrows(IllegalArgumentException.class,
                () -> MovementDirection.displacement(
                        true,false,false,false,-1f,1f));
    }

    @Test
    void rejectsNegativeDelta() {
        assertThrows(IllegalArgumentException.class,
                () -> MovementDirection.displacement(
                        true,false,false,false,160f,-1f));
    }

    @Test
    void rejectsNonFiniteValues() {
        assertThrows(IllegalArgumentException.class,
                () -> MovementDirection.displacement(
                        true,false,false,false,Float.NaN,1f));

        assertThrows(IllegalArgumentException.class,
                () -> MovementDirection.displacement(
                        true,false,false,false,160f,
                        Float.POSITIVE_INFINITY));
    }
}
