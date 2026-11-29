package com.shpp.p2p.cs.atrubchanynov.assignment2;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

/**
 * Contains constants and methods to create an illusion of rectangles displayed in a table view.
 * This is the Hermann grid.
 */
public class Assignment2Part5 extends WindowProgram {
    /**
     * The default W of the window. This constant will tell Java to
     * create a window whose width is *approximately* given by this constant. You should
     * not directly use this constant in your program; instead, use getWidth()
     * which return the *exact* width of the window.
     */
    public static final int APPLICATION_WIDTH = 300;

    /**
     * The default H of the window. This constant will tell Java to
     * create a window whose height is *approximately* given by this constant. You should
     * not directly use this constant in your program; instead, use getHeight(),
     * which return the *exact* height of the window.
     */
    public static final int APPLICATION_HEIGHT = 300;

    /**
     * Maximum share of the window width and height the grid may take
     */
    private static final double GRID_RATIO = 0.8;

    /**
     * The number of rows in the grid
     */
    private static final int NUM_ROWS = 5;

    /**
     * The number of columns in the grid
     */
    private static final int NUM_COLS = 6;

    /**
     * The width and height of the box.
     */
    private static final double BOX_SIZE = 40;

    /**
     * The horizontal and vertical spacing between the boxes.
     */
    private static final double BOX_SPACING = 10;

    @Override
    public void run() {
        double scale = Math.min(
                getWidth() * GRID_RATIO / gridLength(NUM_COLS, BOX_SIZE, BOX_SPACING),
                getHeight() * GRID_RATIO / gridLength(NUM_ROWS, BOX_SIZE, BOX_SPACING)
        );

        drawBoxes(NUM_ROWS, NUM_COLS, BOX_SIZE * scale, BOX_SPACING * scale);
    }

    /**
     * Draws boxes in a table view
     *
     * @param rows       The number of rows
     * @param cols       The number of cols
     * @param boxSize    The box size
     * @param boxSpacing The gap between neighboring boxes, horizontally and vertically
     */
    private void drawBoxes(int rows, int cols, double boxSize, double boxSpacing) {
        double posX = (getWidth() - gridLength(cols, boxSize, boxSpacing)) / 2;
        double posY = (getHeight() - gridLength(rows, boxSize, boxSpacing)) / 2;

        double step = boxSize + boxSpacing;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                drawRect(posX + step * col, posY + step * row, boxSize, boxSize);
            }
        }
    }

    /**
     * Draws a rectangle based on the provided x, y coordinates
     *
     * @param posX   The x coord of the up-left corner of the rectangle
     * @param posY   The y coord of the up-left corner of the rectangle
     * @param width  The rectangle width
     * @param height The rectangle height
     */
    private void drawRect(double posX, double posY, double width, double height) {
        GRect rect = new GRect(posX, posY, width, height);
        rect.setFilled(true);
        add(rect);
    }

    /**
     * Calculates the grid width and height
     *
     * @param count      The count of cols or rows which cals width or height respectively
     * @param boxSize    The box size
     * @param boxSpacing The gap between neighboring boxes, horizontally and vertically
     * @return The grid width or height counting count of cols or rows, box size and box spacing
     */
    private double gridLength(int count, double boxSize, double boxSpacing) {
        return count * boxSize + (count - 1) * boxSpacing;
    }
}
