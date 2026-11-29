package com.shpp.p2p.cs.atrubchanynov.assignment2;

import acm.graphics.GOval;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Contains constants, methods to create an optic illusion with circles and a rectangle
 */
public class Assignment2Part2 extends WindowProgram {

    /**
     * The default W of the window. This constant will tell Java to
     * create a window whose width is *approximately* given by this constant. You should
     * not directly use this constant in your program; instead, use getWidth()
     * which return the *exact* width of the window.
     */
    public static final int APPLICATION_WIDTH = 100;

    /**
     * The default H of the window. This constant will tell Java to
     * create a window whose height is *approximately* given by this constant. You should
     * not directly use this constant in your program; instead, use getHeight(),
     * which return the *exact* height of the window.
     */
    public static final int APPLICATION_HEIGHT = 300;

    /**
     * The circle diameter ratio to define a diameter based on the smaller side
     */
    private static final double CIRCLE_DIAMETER_RATIO = 0.3;

    /**
     * The number of rows to display circles
     */
    private static final int NUM_ROWS = 2;

    /**
     * The number of cols to display circles
     */
    private static final int NUM_COLS = 2;

    @Override
    public void run() {
        double diameter = Math.min(getWidth(), getHeight()) * CIRCLE_DIAMETER_RATIO;
        double radius = diameter / 2;


        for (int row = 0; row < NUM_ROWS; row++) {
            for (int col = 0; col < NUM_COLS; col++) {
                double posX = col == 0 ? 0 : getWidth() - diameter;
                double posY = row == 0 ? 0 : getHeight() - diameter;

                drawCircle(posX, posY, diameter, diameter);
            }
        }

        drawRect(radius, radius, getWidth() - diameter, getHeight() - diameter);
    }

    /**
     * Draws a circle
     *
     * @param x The x coord of the up-left corner of the bounding box for the circle
     * @param y The y coord of the up-left corner of the bounding box for the circle
     */
    private void drawCircle(double x, double y, double width, double height) {
        GOval circle = new GOval(x, y, width, height);
        circle.setFilled(true);
        circle.setColor(Color.BLACK);
        add(circle);
    }

    /**
     * Draws a rectangle
     *
     * @param x      The x coord of the up-left corner of the rectangle
     * @param y      The y coord of the up-left corner of the rectangle
     * @param width  The rectangle width as double
     * @param height The rectangle height as double
     */
    private void drawRect(double x, double y, double width, double height) {
        GRect rect = new GRect(x, y, width, height);
        rect.setFilled(true);
        rect.setColor(getBackground());
        add(rect);
    }
}
