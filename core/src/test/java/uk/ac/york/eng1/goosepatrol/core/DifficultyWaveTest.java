package uk.ac.york.eng1.goosepatrol.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DifficultyWaveTest {
    @Test void easyProgression() {
        assertEquals(3, Difficulty.EASY.totalWaves());
        assertEquals(3, Difficulty.EASY.geeseInWave(1));
        assertEquals(5, Difficulty.EASY.geeseInWave(3));
    }

    @Test void normalProgression() {
        assertEquals(4, Difficulty.NORMAL.totalWaves());
        assertEquals(6, Difficulty.NORMAL.geeseInWave(4));
    }

    @Test void hardProgression() {
        assertEquals(5, Difficulty.HARD.totalWaves());
        assertEquals(4, Difficulty.HARD.geeseInWave(1));
        assertEquals(8, Difficulty.HARD.geeseInWave(5));
    }

    @Test void invalidWavesRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> Difficulty.EASY.geeseInWave(0));
        assertThrows(IllegalArgumentException.class,
                () -> Difficulty.HARD.geeseInWave(6));
    }

    @Test void completeWaveSchedules() {
        assertArrayEquals(new int[]{3,4,5},
            schedule(Difficulty.EASY));
        assertArrayEquals(new int[]{3,4,5,6},
            schedule(Difficulty.NORMAL));
        assertArrayEquals(new int[]{4,5,6,7,8},
            schedule(Difficulty.HARD));
    }

    private int[] schedule(Difficulty difficulty) {
        return java.util.stream.IntStream
            .rangeClosed(1, difficulty.totalWaves())
            .map(difficulty::geeseInWave).toArray();
    }
}
