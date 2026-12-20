package com.shpp.p2p.cs.atrubchanynov.assignment3;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.Color;

/**
 * Draws a pyramid of bricks centered at the bottom of the window.
 */
public class Assignment3Part4 extends WindowProgram {
    /**
     * The default W of the window. This constant will tell Java to
     * create a window whose width is *approximately* given by this constant. You should
     * not directly use this constant in your program; instead, use getWidth()
     * which return the *exact* width of the window.
     */
    public static final int APPLICATION_WIDTH = 500;

    /**
     * The default H of the window. This constant will tell Java to
     * create a window whose height is *approximately* given by this constant. You should
     * not directly use this constant in your program; instead, use getHeight(),
     * which return the *exact* height of the window.
     */
    public static final int APPLICATION_HEIGHT = 500;

    /**
     * The number of bricks placed in the pyramid base
     */
    private static final int BRICKS_IN_BASE = 5;

    /**
     * The brick width
     */
    private static final double BRICK_WIDTH = 50;

    /**
     * The brick height
     */
    private static final double BRICK_HEIGHT = 30;

    /**
     * The brick outline color
     */
    private static final Color BRICK_OUTLINE_COLOR = Color.BLACK;

    /**
     * The brick fill color
     */
    private static final Color BRICK_FILL_COLOR = Color.ORANGE;

    @Override
    public void run() {
        drawPyramid();
    }

    /**
     * Draws a pyramid
     */
    private void drawPyramid() {
        for (int row = BRICKS_IN_BASE; row > 0; row--) {
            double rowFromBottom = BRICKS_IN_BASE - row + 1.0;
            double rowX = (getWidth() - BRICK_WIDTH * row) / 2.0;
            double rowY = getHeight() - BRICK_HEIGHT * rowFromBottom;

            for (int col = 0; col < row; col++) {
                drawBrick(
                        rowX + BRICK_WIDTH * col,
                        rowY,
                        BRICK_WIDTH,
                        BRICK_HEIGHT,
                        BRICK_FILL_COLOR,
                        BRICK_OUTLINE_COLOR
                );
            }
        }
    }

    /**
     * Draws a brick
     *
     * @param x            x coordinate of the upper left corner
     * @param y            y coordinate of the upper left corner
     * @param width        the brick width
     * @param height       the brick height
     * @param fillColor    the brick fill color
     * @param outlineColor the brick outline color
     */
    private void drawBrick(double x, double y, double width, double height, Color fillColor, Color outlineColor) {
        GRect brick = new GRect(x, y, width, height);
        brick.setFilled(true);
        brick.setFillColor(fillColor);
        brick.setColor(outlineColor);
        add(brick);
    }
}
