package com.example.whackamole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Stores the five best scores of the session.
 *
 * Implemented as a singleton so that PlayerActivity can add a result and
 * LeaderboardActivity can read the same list without passing data through
 * Intents or a database.
 */
public class Leaderboard {

    private static final int MAX_LEADERBOARD_SIZE = 5;

    private static Leaderboard leaderboardInstance;

    private ArrayList<Player> leaderboard;

    /**
     * Private constructor - use getInstance() instead.
     */
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * @return the single shared Leaderboard instance
     */
    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a finished game to the board, keeps the list sorted from highest to
     * lowest score, and drops anything outside the top five.
     *
     * @param newPlayer the player whose game has just finished
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);
        Collections.sort(leaderboard, new Comparator<Player>() {
            @Override
            public int compare(Player first, Player second) {
                return Integer.compare(second.getPlayerScore(), first.getPlayerScore());
            }
        });
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /**
     * @return the current top scores, highest first
     */
    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}
