package com.shpp.p2p.cs.atrubchanynov.assignment2;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

/**
 * Constains constants and methods to create an illusion of rectangles displayed in a table view
 */
public class Assignment2Part5 extends WindowProgram {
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
        drawBoxes(NUM_ROWS, NUM_COLS, BOX_SIZE, BOX_SPACING);
    }

    /**
     * Draws boxes in a table view
     *
     * @param rows       the number of rows
     * @param cols       the number of cols
     * @param boxSize    the boxsize
     * @param boxSpacing the box spacing
     */
    private void drawBoxes(int rows, int cols, double boxSize, double boxSpacing) {
        double posX = (getWidth() - (boxSize + boxSpacing) * cols) / 2;
        double posY = (getHeight() - (boxSize + boxSpacing) * rows) / 2;

        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                drawBox(posX + (boxSize + boxSpacing) * col, posY + (boxSize + boxSpacing) * row, boxSize, boxSize);
            }
        }
    }

    /**
     * Draws a rectancle based on the provided x, y coordinates
     *
     * @param posX   The x coord of the up-left corner of the box
     * @param posY   The y coord of the up-left corner of the box
     * @param width  The box width
     * @param height The box height
     */
    private void drawBox(double posX, double posY, double width, double height) {
        GRect rect = new GRect(posX, posY, width, height);
        rect.setFilled(true);
        add(rect);
    }
}
