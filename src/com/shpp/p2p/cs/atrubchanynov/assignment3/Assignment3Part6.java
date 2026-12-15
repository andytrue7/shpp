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

    /**
     * The colors the circles use during the animation
     */
    private static final Color[] COLORS = new Color[]{Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE, Color.PINK};

    @Override
    public void run() {
        ArrayList<GOval> circles = createCircles(DIAMETER);

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < TOTAL_FRAMES; i++) {
            for (GOval circle : circles) {
                updateCircle(
                        circle,
                        TOTAL_FRAMES - i,
                        COLORS[(i / FRAMES_PER_COLOR) % COLORS.length],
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
     * @param diameter the circle diameter
     * @return the list of circles
     */
    private ArrayList<GOval> createCircles(double diameter) {
        ArrayList<GOval> circles = new ArrayList<>();

        double[] xs = {0, getWidth() - diameter};
        double[] ys = {0, getHeight() - diameter};

        for (double y : ys) {
            for (double x : xs) {
                circles.add(createCircle(x, y, diameter));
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
