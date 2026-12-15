import java.util.Arrays;

public class Leaderboard {

    public static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must match");
        }

        Integer[] indexes = new Integer[players.length];

        // Store original indexes
        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        // Sort indexes based on scores and names
        Arrays.sort(indexes, (a, b) -> {

            // Higher score comes first
            int result = Integer.compare(scores[b], scores[a]);

            // If scores are equal, sort alphabetically
            if (result == 0) {
                return players[a].compareToIgnoreCase(players[b]);
            }

            return result;
        });

        String[] sortedPlayers = new String[players.length];
        int[] sortedScores = new int[scores.length];

        // Arrange players and scores using original indexes
        for (int i = 0; i < indexes.length; i++) {
            sortedPlayers[i] = players[indexes[i]];
            sortedScores[i] = scores[indexes[i]];
        }

        // Update players array
        System.arraycopy(sortedPlayers, 0, players, 0, players.length);

        // Display leaderboard
        for (int i = 0; i < players.length; i++) {
            System.out.println(players[i] + " - " + sortedScores[i]);
        }
    }

    public static void main(String[] args) {

        String[] players = {"John", "alex", "David", "Brian"};

        int[] scores = {90, 95, 90, 95};

        rankPlayers(players, scores);
    }
}
