package com.shpp.p2p.cs.atrubchanynov.assignment3;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.Color;

/**
 * Draws a pyramid of bricks centered at the bottom of the window, scaled to fit it.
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
     * Defines the brick height to width proportion
     */
    private static final double BRICK_HEIGHT_TO_WIDTH_RATIO = 30.0 / 50.0;

    /**
     * The brick outline color
     */
    private static final Color BRICK_OUTLINE_COLOR = Color.BLACK;

    /**
     * The brick fill color
     */
    private static final Color BRICK_FILL_COLOR = Color.ORANGE;

    /**
     * Maximum share of the window width the pyramid may occupy (0 to 1)
     */
    private static final double MAX_PYRAMID_WIDTH_RATIO = 0.6;

    /**
     * Maximum share of the window height the pyramid may occupy (0 to 1)
     */
    private static final double MAX_PYRAMID_HEIGHT_RATIO = 0.4;

    @Override
    public void run() {
        BrickSize brickSize = calcBrickSize(
                BRICK_HEIGHT_TO_WIDTH_RATIO,
                MAX_PYRAMID_WIDTH_RATIO,
                MAX_PYRAMID_HEIGHT_RATIO,
                BRICKS_IN_BASE
        );
        drawPyramid(
                brickSize.width(),
                brickSize.height(),
                BRICKS_IN_BASE,
                BRICK_FILL_COLOR,
                BRICK_OUTLINE_COLOR
        );
    }

    /**
     * Calculates the largest brick size that keeps the pyramid within the allowed share of the window
     *
     * @param heightToWidthRatio         brick height divided by brick width
     * @param pyramidWidthRatio  maximum share of the window width the pyramid may occupy
     * @param pyramidHeightRatio maximum share of the window height the pyramid may occupy
     * @param bricksInBase       the number of bricks in the pyramid base
     * @return the brick size
     */
    private BrickSize calcBrickSize(
            double heightToWidthRatio,
            double pyramidWidthRatio,
            double pyramidHeightRatio,
            int bricksInBase
    ) {
        double maxPyramidWidth = getWidth() * pyramidWidthRatio;
        double maxPyramidHeight = getHeight() * pyramidHeightRatio;

        double maxBrickWidth = maxPyramidWidth / bricksInBase;
        double maxBrickHeight = maxPyramidHeight / bricksInBase;

        double brickWidth = Math.min(maxBrickWidth, maxBrickHeight / heightToWidthRatio);
        double brickHeight = brickWidth * heightToWidthRatio;

        return new BrickSize(brickWidth, brickHeight);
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
        for (int row = bricksInBase; row > 0; row--) {
            double rowFromBottom = bricksInBase - row + 1;
            double rowX = (getWidth() - brickWidth * row) / 2;
            double rowY = getHeight() - brickHeight * rowFromBottom;

            for (int col = 0; col < row; col++) {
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

    /**
     * Holds the brick width and height
     *
     * @param width  the brick width
     * @param height the brick height
     */
    private record BrickSize(double width, double height) {
    }
}
