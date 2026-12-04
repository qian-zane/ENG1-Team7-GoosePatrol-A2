package uk.ac.york.eng1.goosepatrol.leaderboard;

import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.core.Difficulty;

import static org.junit.jupiter.api.Assertions.*;

class DifficultyLeaderboardsTest {

    @Test
    void easyScoresDoNotAppearInNormal() {
        var boards = new DifficultyLeaderboards();

        boards.get(Difficulty.EASY).submit("Player", 1000);

        assertTrue(boards.get(Difficulty.NORMAL)
                .getEntries().isEmpty());
    }

    @Test
    void normalScoresDoNotAppearInHard() {
        var boards = new DifficultyLeaderboards();

        boards.get(Difficulty.NORMAL).submit("Player", 2000);

        assertTrue(boards.get(Difficulty.HARD)
                .getEntries().isEmpty());
    }

    @Test
    void eachDifficultyHasFivePlaces() {
        var boards = new DifficultyLeaderboards();

        for (Difficulty difficulty : Difficulty.values()) {
            for (int i = 0; i < 10; i++) {
                boards.get(difficulty).submit("Player", i);
            }

            assertEquals(5, boards.get(difficulty)
                    .getEntries().size());
        }
    }

    @Test
    void rankingsSurviveDifficultySwitching() {
        var boards = new DifficultyLeaderboards();

        boards.get(Difficulty.EASY).submit("Easy", 100);
        boards.get(Difficulty.HARD).submit("Hard", 200);

        assertEquals(100, boards.get(Difficulty.EASY)
                .getEntries().get(0).score());

        assertEquals(200, boards.get(Difficulty.HARD)
                .getEntries().get(0).score());
    }

    @Test
    void newSessionStartsEmpty() {
        var first = new DifficultyLeaderboards();
        first.get(Difficulty.NORMAL).submit("Player", 100);

        var second = new DifficultyLeaderboards();

        assertTrue(second.get(Difficulty.NORMAL)
                .getEntries().isEmpty());
    }

    @Test
    void nullDifficultyRejected() {
        var boards = new DifficultyLeaderboards();

        assertThrows(NullPointerException.class,
                () -> boards.get(null));
    }
}
