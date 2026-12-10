// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.leaderboard;

/**
 * A score associated with a player-selected display name.
 */
public record LeaderboardEntry(String name, int score) {

    public LeaderboardEntry {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Display name is required");
        }

        name = name.strip();

        if (name.length() > 20) {
            throw new IllegalArgumentException(
                    "Display name must not exceed 20 characters");
        }

        if (score < 0) {
            throw new IllegalArgumentException(
                    "Score cannot be negative");
        }
    }
}
