package com.example.whackamole;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Displays the five best scores of the session, highest first.
 *
 * Each row is a fixed LinearLayout in the XML; this activity only copies the
 * data from the Leaderboard singleton into the matching views and hides the
 * rows that are not needed yet.
 */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ImageView[] avatars = {
                findViewById(R.id.iv_leaderboard_avatar1),
                findViewById(R.id.iv_leaderboard_avatar2),
                findViewById(R.id.iv_leaderboard_avatar3),
                findViewById(R.id.iv_leaderboard_avatar4),
                findViewById(R.id.iv_leaderboard_avatar5)
        };
        TextView[] names = {
                findViewById(R.id.tv_leaderboard_name1),
                findViewById(R.id.tv_leaderboard_name2),
                findViewById(R.id.tv_leaderboard_name3),
                findViewById(R.id.tv_leaderboard_name4),
                findViewById(R.id.tv_leaderboard_name5)
        };
        TextView[] scores = {
                findViewById(R.id.tv_leaderboard_score1),
                findViewById(R.id.tv_leaderboard_score2),
                findViewById(R.id.tv_leaderboard_score3),
                findViewById(R.id.tv_leaderboard_score4),
                findViewById(R.id.tv_leaderboard_score5)
        };

        ArrayList<Player> topPlayers = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < avatars.length; i++) {
            if (i < topPlayers.size()) {
                Player player = topPlayers.get(i);
                avatars[i].setVisibility(View.VISIBLE);
                names[i].setVisibility(View.VISIBLE);
                scores[i].setVisibility(View.VISIBLE);
                avatars[i].setImageDrawable(player.getPlayerAvatar());
                names[i].setText(player.getPlayerName() + " scored:");
                scores[i].setText(String.valueOf(player.getPlayerScore()));
            } else {
                // Keep the row in place but empty so the list never jumps around.
                avatars[i].setVisibility(View.INVISIBLE);
                names[i].setVisibility(View.INVISIBLE);
                scores[i].setVisibility(View.INVISIBLE);
            }
        }
    }
}
