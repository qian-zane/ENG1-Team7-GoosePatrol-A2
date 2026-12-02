package uk.ac.york.eng1.goosepatrol.leaderboard;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LeaderboardTest {

    private final Leaderboard board = new Leaderboard();

    @Test
    void startsEmpty() {
        assertTrue(board.getEntries().isEmpty());
    }

    @Test
    void sortsScoresDescending() {
        board.submit("A", 100);
        board.submit("B", 300);
        board.submit("C", 200);

        assertEquals(List.of(300, 200, 100),
                board.getEntries().stream()
                        .map(LeaderboardEntry::score)
                        .toList());
    }

    @Test
    void retainsOnlyFiveHighestScores() {
        for (int i = 1; i <= 7; i++) {
            board.submit("Player" + i, i * 100);
        }

        assertEquals(5, board.getEntries().size());
        assertEquals(300,
                board.getEntries().get(4).score());
    }

    @Test
    void rejectsNonQualifyingScore() {
        for (int i = 1; i <= 5; i++) {
            board.submit("Player" + i, i * 100);
        }

        assertFalse(board.submit("Low", 50));
        assertFalse(board.qualifies(50));
    }

    @Test
    void preservesOrderForEqualScores() {
        board.submit("First", 100);
        board.submit("Second", 100);

        assertEquals("First",
                board.getEntries().get(0).name());
    }

    @Test
    void rejectsInvalidEntries() {
        assertThrows(IllegalArgumentException.class,
                () -> board.submit("", 100));

        assertThrows(IllegalArgumentException.class,
                () -> board.submit(null, 100));

        assertThrows(IllegalArgumentException.class,
                () -> board.submit("Player", -1));

        assertThrows(IllegalArgumentException.class,
                () -> board.submit("A".repeat(21), 100));
    }

    @Test
    void protectsInternalEntries() {
        board.submit("Player", 100);

        assertThrows(UnsupportedOperationException.class,
                () -> board.getEntries().clear());
    }

    @Test
    void trimsDisplayName() {
        board.submit("  Player  ", 100);

        assertEquals("Player",
                board.getEntries().get(0).name());
    }
}
