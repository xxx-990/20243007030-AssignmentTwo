package com.example.whackamole;

import android.widget.ImageView;

/**
 * Represents a single mole hole on the 3x3 game grid.
 *
 * A mole knows which hole it belongs to, which ImageView displays it, and
 * whether it is currently visible. Turning it on or off simply swaps the
 * hole image for the "with mole" or "without mole" drawable.
 */
public class Mole {

    private int index;
    private ImageView imageView;
    private boolean isVisible;

    /**
     * @param index     position of this mole in the 3x3 grid (0 to 8)
     * @param imageView the ImageView that draws this hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        setVisible(false);
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Shows or hides the mole. When it is visible the hole displays a mole,
     * otherwise it displays the plain hole image.
     *
     * @param visible true to show the mole, false to hide it
     */
    public void setVisible(boolean visible) {
        isVisible = visible;
        if (visible) {
            imageView.setImageResource(R.drawable.img_with_mole);
        } else {
            imageView.setImageResource(R.drawable.img_without_mole);
        }
    }
}

