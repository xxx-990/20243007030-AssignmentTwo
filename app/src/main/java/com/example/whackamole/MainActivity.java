package com.example.whackamole;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Entry screen of the Whack-a-Mole application.
 *
 * Shows the game logo and offers two choices: start a new game or open the
 * leaderboard. The activity itself holds no game state - it only navigates
 * to the appropriate activity.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Starts a new game when the "Play Game" button is tapped.
     *
     * @param view the button that was tapped
     */
    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    /**
     * Opens the leaderboard when the "Leaderboard" button is tapped.
     *
     * @param view the button that was tapped
     */
    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
