package com.example.whackamole;

import android.graphics.drawable.Drawable;

/**
 * Immutable record of one finished game: who played, which avatar they chose
 * and what score they achieved. Instances are created when the player submits
 * their name on PlayerActivity and are stored by the Leaderboard.
 */
public class Player {

    private String playerName;
    private Drawable playerAvatar;
    private int playerScore;

    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
