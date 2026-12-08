package uk.ac.york.eng1.goosepatrol.leaderboard;

import com.badlogic.gdx.Preferences;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.core.Difficulty;

import java.util.HashMap;
import java.util.Map;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

class LeaderboardStorageTest {

    private final Map<String, Object> data = new HashMap<>();

    private final Preferences preferences =
            mock(Preferences.class, invocation -> {
                String method = invocation.getMethod().getName();
                Object[] args = invocation.getArguments();

                return switch (method) {
                    case "putString", "putInteger" -> {
                        data.put((String) args[0], args[1]);
                        yield invocation.getMock();
                    }
                    case "getString", "getInteger" ->
                        data.getOrDefault((String) args[0], args[1]);
                    case "remove" -> {
                        data.remove((String) args[0]);
                        yield null;
                    }
                    case "flush" -> null;
                    default -> RETURNS_DEFAULTS.answer(invocation);
                };
            });

    private DifficultyLeaderboards open() {
        return new DifficultyLeaderboards(
                new LeaderboardStorage(preferences));
    }

    @Test
    void restoresScoreInNewInstance() {
        open().get(Difficulty.EASY).submit("Player", 500);

        assertEquals(
                List.of(new LeaderboardEntry("Player", 500)),
                open().get(Difficulty.EASY).getEntries());
    }

    @Test
    void preservesIndependentDifficultyRankings() {
        var boards = open();

        for (Difficulty d : Difficulty.values()) {
            boards.get(d).submit(d.name(), 100 + d.ordinal());
        }

        var restored = open();

        for (Difficulty d : Difficulty.values()) {
            assertEquals(d.name(),
                    restored.get(d).getEntries().get(0).name());
            assertEquals(100 + d.ordinal(),
                    restored.get(d).getEntries().get(0).score());
        }
    }

    @Test
    void persistsOnlyFiveHighestScores() {
        var board = open().get(Difficulty.NORMAL);

        for (int i = 1; i <= 10; i++) {
            board.submit("Player" + i, i * 100);
        }

        assertEquals(List.of(1000, 900, 800, 700, 600),
                open().get(Difficulty.NORMAL).getEntries()
                        .stream().map(LeaderboardEntry::score).toList());
    }

    @Test
    void preservesEqualScoreOrder() {
        var board = open().get(Difficulty.EASY);
        board.submit("First", 100);
        board.submit("Second", 100);

        assertEquals(List.of("First", "Second"),
                open().get(Difficulty.EASY).getEntries()
                        .stream().map(LeaderboardEntry::name).toList());
    }

    @Test
    void emptyStorageStartsEmpty() {
        var boards = open();

        for (Difficulty d : Difficulty.values()) {
            assertTrue(boards.get(d).getEntries().isEmpty());
        }
    }

    @Test
    void malformedRecordsDoNotPreventValidRecordsLoading() {
        data.put("EASY.0.name", "");
        data.put("EASY.0.score", 100);
        data.put("EASY.1.name", "Invalid");
        data.put("EASY.1.score", -10);
        data.put("EASY.2.name", "Valid");
        data.put("EASY.2.score", 300);

        assertEquals(
                List.of(new LeaderboardEntry("Valid", 300)),
                open().get(Difficulty.EASY).getEntries());
    }

    @Test
    void acceptedScoreFlushesImmediately() {
        open().get(Difficulty.HARD).submit("Player", 800);
        verify(preferences, times(1)).flush();
    }

    @Test
    void rejectedScoreDoesNotRewriteStorage() {
        var board = open().get(Difficulty.EASY);

        for (int i = 1; i <= 5; i++) {
            board.submit("Player" + i, i * 100);
        }

        clearInvocations(preferences);
        assertFalse(board.submit("Low", 10));
        verify(preferences, never()).flush();
    }

    @Test
    void failedSaveRestoresPreviousRanking() {
        var board = open().get(Difficulty.EASY);
        board.submit("Previous", 100);

        doThrow(new RuntimeException("Storage unavailable"))
                .when(preferences).flush();

        assertThrows(IllegalStateException.class,
                () -> board.submit("New", 200));

        assertEquals(
                List.of(new LeaderboardEntry("Previous", 100)),
                board.getEntries());
    }
}
