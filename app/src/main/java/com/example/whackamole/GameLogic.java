package com.example.whackamole;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Contains all of the Whack-a-Mole game rules, keeping them out of GameActivity.
 *
 * Responsibilities:
 *  - show a mole in a random hole at regular intervals (Handler + Runnable),
 *  - hide a mole if the player does not react in time,
 *  - score the player when the correct hole is tapped,
 *  - run a fixed 30 second countdown and hand the final score to PlayerActivity.
 *
 * The activity only creates this object and calls startGame(), so the game can
 * be tested and reasoned about independently of the user interface.
 */
public class GameLogic {

    /** How long a single mole stays on screen, in milliseconds. */
    private static final long MOLE_DISPLAY_TIME = 1000L;

    /** Total length of one game, in milliseconds (30 seconds). */
    private static final long GAME_DURATION = 30000L;

    /** The six mole colours supplied in the resources. */
    private static final int[] MOLE_COLOURS = {
            R.drawable.img_blue_mole,
            R.drawable.img_green_mole,
            R.drawable.img_grey_mole,
            R.drawable.img_orange_mole,
            R.drawable.img_pink_mole,
            R.drawable.img_purple_mole
    };

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;

    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;

    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerTextView;

    private boolean isGameRunning;
    private Context context;

    /**
     * @param context     the activity that owns the views (used to start PlayerActivity)
     * @param moleViews   the nine hole ImageViews, in grid order 1 to 9
     * @param scoreText   TextView that displays the current score
     * @param timerText   TextView that displays the remaining time
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;

        this.moles = new ArrayList<>();
        this.random = new Random();
        this.moleHandler = new Handler();
        this.currentMoleIndex = -1;

        // Build the nine moles and give every hole its tap listener. Handling the
        // tap here keeps all game rules inside GameLogic, so GameActivity needs
        // no listeners of its own.
        for (int i = 0; i < moleViews.size(); i++) {
            final int index = i;
            final Mole mole = new Mole(index, moleViews.get(i));
            moles.add(mole);

            moleViews.get(i).setOnClickListener(v -> {
                // A tap only scores if the game is running and the mol
                // is actually showing in this particular hole.
                if (isGameRunning && index == currentMoleIndex && mole.isVisible()) {
                    currentScore++;
                    hideMole();
                    updateScoreText();
                }
            });
        }
    }

    /**
     * Starts a fresh game: resets the score, starts the countdown and begins
     * the mole loop.
     */
    public void startGame() {
        isGameRunning = true;
        currentScore = 0;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    /**
     * Stops everything that is still scheduled. Called when the activity is
     * paused so that neither the timer nor the mole loop outlives the screen.
     */
    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
        }
    }

    /**
     * Runs the 30 second countdown, updating the timer TextView once per second
     * and moving to PlayerActivity when the time is up.
     */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int) (millisUntilFinished / 1000);
                timerTextView.setText("Time: " + timeRemaining);
            }

            @Override
            public void onFinish() {
                isGameRunning = false;
                timerTextView.setText("Time: 0");
                stopMoleLoop();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, currentScore);
                context.startActivity(intent);
            }
        };
        gameTimer.start();
    }

    /**
     * Posts a repeating task that moves the mole to a new random hole.
     */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }
                hideMole();
                showMole(random.nextInt(moles.size()));
                // Schedule the next move. The gap is longer than the time the
                // mole stays visible, which gives the player a short rest.
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME * 3 / 2);
            }
        };
        moleHandler.post(moleRunnable);
    }

    /**
     * Stops the repeating task and clears any mole that is still showing.
     */
    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
        hideMole();
    }

    /**
     * Shows a mole in the given hole using a randomly chosen colour, and hides
     * it again after MOLE_DISPLAY_TIME unless the player taps it first.
     *
     * @param index hole in which the mole should appear
     */
    private void showMole(int index) {
        currentMoleIndex = index;
        Mole mole = moles.get(index);
        mole.setVisible(true);
        mole.getImageView().setImageResource(
                MOLE_COLOURS[random.nextInt(MOLE_COLOURS.length)]);

        moleHandler.postDelayed(() -> {
            // Only hide the mole we have just shown - by the time this runs the
            // player may already have hit it and a newer mole may be up.
            if (isGameRunning && currentMoleIndex == index) {
                hideMole();
            }
        }, MOLE_DISPLAY_TIME);
    }

    /**
     * Hides whichever mole is currently visible, if any.
     */
    private void hideMole() {
        if (currentMoleIndex < 0 || currentMoleIndex >= moles.size()) {
            currentMoleIndex = -1;
            return;
        }
        moles.get(currentMoleIndex).setVisible(false);
        currentMoleIndex = -1;
    }

    /**
     * Refreshes the score TextView with the current score.
     */
    private void updateScoreText() {
        scoreTextView.setText("Score: " + currentScore);
    }
}
