package com.shpp.p2p.cs.atrubchanynov.assignment3;

import acm.graphics.GOval;

import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.Color;
import java.util.ArrayList;

/**
 * Implements the animation.
 * Four circles move from the corners to the center.
 */
public class Assignment3Part6 extends WindowProgram {

    /**
     * The number of pictures shown during the animation
     */
    private static final int TOTAL_FRAMES = 50;

    /**
     * The amount of time to pause between frames
     */
    private static final double PAUSE_TIME = 1000.0 / 10;

    /**
     * The circle diameter
     */
    private static final double DIAMETER = 100;

    /**
     * The target diameter after resizing
     */
    private static final double END_DIAMETER = 40;

    /**
     * The number of rows to place the circles
     */
    private static final int NUM_ROWS = 2;

    /**
     * The number of columns to place the circles
     */
    private static final int NUM_COLS = 2;

    /**
     * The divider to find the center of the area
     */
    private static final int CENTER_DIVIDER = 2;

    /**
     * Used to pick a color after certain amount of frames
     */
    private static final int FRAMES_PER_COLOR = 10;

    /**
     * The message template used for showing the animation duration time
     */
    private static final String ANIMATION_DURATION_MESSAGE_TEMPLATE = "Animation duration time: %d";

    @Override
    public void run() {
        Color[] colors = new Color[]{Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.PINK};

        ArrayList<GOval> circles = createCircles(NUM_ROWS, NUM_COLS, DIAMETER);

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < TOTAL_FRAMES; i++) {
            for (GOval circle : circles) {
                updateCircle(
                        circle,
                        TOTAL_FRAMES - i,
                        colors[(i / FRAMES_PER_COLOR) % colors.length],
                        END_DIAMETER
                );
            }

            double deadline = startTime + (i + 1) * PAUSE_TIME;
            double timeLeft = deadline - System.currentTimeMillis();

            if (timeLeft > 0) {
                pause(timeLeft);
            }
        }

        println(String.format(ANIMATION_DURATION_MESSAGE_TEMPLATE, System.currentTimeMillis() - startTime));
    }

    /**
     * Creates circles in the window and put them in the list
     *
     * @param rows     the number of rows to place the circles
     * @param cols     the number of columns to place the circles
     * @param diameter the circle diameter
     * @return the list of circles
     */
    private ArrayList<GOval> createCircles(int rows, int cols, double diameter) {
        ArrayList<GOval> circles = new ArrayList<>();

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                double posX = col == 0 ? 0 : getWidth() - diameter;
                double posY = row == 0 ? 0 : getHeight() - diameter;

                circles.add(createCircle(posX, posY, diameter));
            }
        }
        return circles;
    }

    /**
     * Creates a single circle
     *
     * @param x        the x-coordinate of the upper left corner of the bounded box
     * @param y        the y-coordinate of the upper left corner of the bounded box
     * @param diameter the circle diameter
     * @return the created circle
     */
    private GOval createCircle(double x, double y, double diameter) {
        GOval oval = new GOval(x, y, diameter, diameter);
        oval.setFilled(true);
        add(oval);
        return oval;
    }

    /**
     * Updates circle's attributes
     *
     * @param circle      the figure to update its attributes
     * @param framesLeft  the number of pictures left to be shown during the animation
     * @param color       the color to set for the circle
     * @param endDiameter the target circle diameter as the result of resizing
     */
    private void updateCircle(GOval circle, int framesLeft, Color color, double endDiameter) {
        circle.setSize(
                circle.getWidth() + (endDiameter - circle.getWidth()) / framesLeft,
                circle.getHeight() + (endDiameter - circle.getHeight()) / framesLeft
        );

        circle.setLocation(
                circle.getX() + (((getWidth() - circle.getWidth()) / CENTER_DIVIDER) - circle.getX()) / framesLeft,
                circle.getY() + (((getHeight() - circle.getHeight()) / CENTER_DIVIDER) - circle.getY()) / framesLeft
        );

        circle.setColor(color);
    }
}
