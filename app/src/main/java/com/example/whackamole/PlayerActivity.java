package com.example.whackamole;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Lets the player record a finished game: it shows the score, asks for a name
 * and an avatar colour, then saves the result to the leaderboard.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Intent extra carrying the score achieved in GameActivity. */
    public static final String EXTRA_FINAL_SCORE = "extra_final_score";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        // Score comes from the Intent sent by GameLogic when the timer ended.
        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText("Score: " + finalScore);

        // One shared leaderboard for the whole session.
        leaderboardInstance = Leaderboard.getInstance();
    }

    /**
     * Saves the result and opens the leaderboard. Called from the Submit
     * button in activity_player.xml.
     *
     * @param view the Submit button that was tapped
     */
    public void onclickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
            return;
        }

        int avatarResource;
        int checkedId = rg_avatar.getCheckedRadioButtonId();
        if (checkedId == R.id.rb_blue) {
            avatarResource = R.drawable.img_blue_mole;
        } else if (checkedId == R.id.rb_orange) {
            avatarResource = R.drawable.img_orange_mole;
        } else if (checkedId == R.id.rb_green) {
            avatarResource = R.drawable.img_green_mole;
        } else if (checkedId == R.id.rb_purple) {
            avatarResource = R.drawable.img_purple_mole;
        } else if (checkedId == R.id.rb_pink) {
            avatarResource = R.drawable.img_pink_mole;
        } else {
            // Grey is the default when nothing (or Grey) is selected.
            avatarResource = R.drawable.img_grey_mole;
        }

        Drawable avatar = ContextCompat.getDrawable(this, avatarResource);
        Player player = new Player(playerName, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}
