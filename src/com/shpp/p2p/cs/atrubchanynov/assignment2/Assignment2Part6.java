package com.shpp.p2p.cs.atrubchanynov.assignment2;

import acm.graphics.GOval;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.Color;


/**
 * Contains constants and methods to draw a Caterpillar on the window
 */
public class Assignment2Part6 extends WindowProgram {
    /**
     * The segment diameter
     */
    private static final double SEGMENT_DIAMETER = 90;

    /**
     * The number of ovals the Caterpillar consists of
     */
    private static final int NUM_SEGMENTS = 6;

    /**
     * The initial X coordinate which is a starting point for the Caterpillar positioning
     */
    private static final double START_X = 20;

    /**
     * The initial Y coordinate which is a starting point for the Caterpillar positioning
     */
    private static final double START_Y = 100;

    /**
     * The relative X position of the oval to the previous one
     */
    private static final double SEGMENT_OFFSET_X = 60;

    /**
     * How far every second segment is raised above the others
     */
    private static final double SEGMENT_OFFSET_Y = 30;

    /**
     * The segment fill color
     */
    private static final Color SEGMENT_FILL_COLOR = Color.GREEN;

    /**
     * The segment border color
     */
    private static final Color SEGMENT_BORDER_COLOR = Color.RED;

    @Override
    public void run() {
        drawCaterpillar(
                START_X,
                START_Y,
                SEGMENT_OFFSET_X,
                SEGMENT_OFFSET_Y,
                SEGMENT_DIAMETER,
                NUM_SEGMENTS,
                SEGMENT_FILL_COLOR,
                SEGMENT_BORDER_COLOR
        );
    }

    /**
     * Draws a Caterpillar
     *
     * @param posX         The initial x coord of the oval to start drawing from
     * @param posY         The initial y coord of the oval to start drawing from
     * @param offsetX      The x coord the oval should be moved from the previous one
     * @param offsetY      The y coord the oval should be moved from the previous one
     * @param diameter     The oval diameter
     * @param segmentCount The number of ovals the Caterpillar consists of
     * @param fillColor    The fill color
     * @param borderColor  The border color
     */
    private void drawCaterpillar(
            double posX,
            double posY,
            double offsetX,
            double offsetY,
            double diameter,
            int segmentCount,
            Color fillColor,
            Color borderColor
    ) {
        for (int i = 0; i < segmentCount; i++) {
            boolean isRaised = i % 2 != 0;
            double segmentY = isRaised ? posY - offsetY : posY;
            drawOval(posX + offsetX * i, segmentY, diameter, fillColor, borderColor);
        }
    }

    /**
     * Draws an oval based on the provided coordinates.
     *
     * @param posX        The x coord of the upper-left corner of the bounding box for the oval
     * @param posY        The y coord of the upper-left corner of the bounding box for the oval
     * @param diameter    The oval diameter
     * @param fillColor   The fill color
     * @param borderColor The border color
     */
    private void drawOval(double posX, double posY, double diameter, Color fillColor, Color borderColor) {
        GOval oval = new GOval(posX, posY, diameter, diameter);
        oval.setFilled(true);
        oval.setColor(borderColor);
        oval.setFillColor(fillColor);

        add(oval);
    }
}
