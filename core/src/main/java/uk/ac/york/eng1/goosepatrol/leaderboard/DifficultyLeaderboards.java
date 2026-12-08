package uk.ac.york.eng1.goosepatrol.leaderboard;

import java.util.EnumMap;
import java.util.Objects;
import uk.ac.york.eng1.goosepatrol.core.Difficulty;

/** A2: Keeps independent rankings for each difficulty. */
public final class DifficultyLeaderboards {

    private final EnumMap<Difficulty, Leaderboard> boards =
            new EnumMap<>(Difficulty.class);

    public DifficultyLeaderboards() {
        for (Difficulty difficulty : Difficulty.values()) {
            boards.put(difficulty, new Leaderboard());
        }
    }


    /**
     * Creates rankings backed by local persistent storage.
     */
    public DifficultyLeaderboards(LeaderboardStorage storage) {
        this();

        for (Difficulty difficulty : Difficulty.values()) {
            Leaderboard board = get(difficulty);
            storage.load(difficulty, board);
            board.setOnChanged(() -> storage.save(difficulty, board));
        }
    }

    public Leaderboard get(Difficulty difficulty) {
        return boards.get(Objects.requireNonNull(difficulty));
    }
}
