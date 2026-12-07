package uk.ac.york.eng1.goosepatrol.score;

import java.util.Set;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoundPlayTimeResultTest {

    @Test
    void formatsMinutesAndSeconds() {
        RoundStats stats = new RoundStats(true, 180, 9, 3, 5, 10);
        RoundResult result = new RoundResult(stats, Set.of(), 100, 125.8);
        assertEquals("02:05", result.formattedPlayTime());
        assertEquals(100, result.score());
    }

    @Test
    void rejectsInvalidElapsedTime() {
        RoundStats stats = new RoundStats(true, 180, 9, 3, 5, 10);
        assertThrows(IllegalArgumentException.class,
                () -> new RoundResult(stats, Set.of(), 100, -1));
    }
}
