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
        drawPyramid(
                BRICK_WIDTH,
                BRICK_HEIGHT,
                BRICKS_IN_BASE,
                BRICK_FILL_COLOR,
                BRICK_OUTLINE_COLOR
        );
    }

    /**
     * Draws a pyramid
     *
     * @param brickWidth   the brick width
     * @param brickHeight  the brick height
     * @param bricksInBase the number of bricks in the pyramid base
     * @param fillColor    the brick fill color
     * @param outlineColor the brick outline color
     */
    private void drawPyramid(
            double brickWidth,
            double brickHeight,
            int bricksInBase,
            Color fillColor,
            Color outlineColor
    ) {
        for (int row = bricksInBase - 1; row >= 0; row--) {
            double rowFromBottom = bricksInBase - row;
            double rowX = (getWidth() - brickWidth * row) / 2.0;
            double rowY = getHeight() - brickHeight * rowFromBottom;

            for (int col = 0; col <= row; col++) {
                drawBrick(
                        rowX + brickWidth * col,
                        rowY,
                        brickWidth,
                        brickHeight,
                        fillColor,
                        outlineColor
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
