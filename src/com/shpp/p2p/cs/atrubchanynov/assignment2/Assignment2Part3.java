package com.shpp.p2p.cs.atrubchanynov.assignment2;

import acm.graphics.GOval;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Contains constants and methods to draw pawprints on the window.
 */
public class Assignment2Part3 extends WindowProgram {
    /**
     * Constant controlling the X relative position of the
     * first toe to the upper-left corner of the pawprint.
     */
    private static final double FIRST_TOE_OFFSET_X = 0;

    /**
     * Constant controlling the Y relative position of the
     * first toe to the upper-left corner of the pawprint.
     */
    private static final double FIRST_TOE_OFFSET_Y = 20;

    /**
     * Constant controlling the X relative position of the
     * second toe to the upper-left corner of the pawprint.
     */
    private static final double SECOND_TOE_OFFSET_X = 30;

    /**
     * Constant controlling the Y relative position of the
     * second toe to the upper-left corner of the pawprint.
     */
    private static final double SECOND_TOE_OFFSET_Y = 0;

    /**
     * Constant controlling the X relative position of the
     * third toe to the upper-left corner of the pawprint.
     */
    private static final double THIRD_TOE_OFFSET_X = 60;

    /**
     * Constant controlling the Y relative position of the
     * third toe to the upper-left corner of the pawprint.
     */
    private static final double THIRD_TOE_OFFSET_Y = 20;

    /**
     * The X pos of the heel relative to the upper-left
     * corner of the pawprint.
     */
    private static final double HEEL_OFFSET_X = 20;

    /**
     * The Y pos of the heel relative to the upper-left
     * corner of the pawprint.
     */
    private static final double HEEL_OFFSET_Y = 40;

    /**
     * Toe width
     */
    private static final double TOE_WIDTH = 20;

    /**
     * Toe height
     */
    private static final double TOE_HEIGHT = 30;

    /**
     * The heel width.
     */
    private static final double HEEL_WIDTH = 40;

    /**
     * The heel height.
     */
    private static final double HEEL_HEIGHT = 60;

    /**
     * Toe positions relative to the upper-left corner of the pawprint
     */
    private static final Toe[] TOES = {
            new Toe(FIRST_TOE_OFFSET_X, FIRST_TOE_OFFSET_Y),
            new Toe(SECOND_TOE_OFFSET_X, SECOND_TOE_OFFSET_Y),
            new Toe(THIRD_TOE_OFFSET_X, THIRD_TOE_OFFSET_Y),
    };

    /**
     * The default width of the window. This constant will tell Java to
     * create a window whose size is *approximately* given by this dimension. You should
     * not directly use these constants in your program; instead, use getWidth(),
     * which return the *exact* width of the window.
     */
    public static final int APPLICATION_WIDTH = 270;

    /**
     * The default height of the window. These constants will tell Java to
     * create a window whose size is *approximately* given by this dimension. You should
     * not directly use these constants in your program; instead, use
     * getHeight(), which return the *exact* height of the window.
     */
    public static final int APPLICATION_HEIGHT = 220;

    @Override
    public void run() {
        drawPaw(20, 20);
        drawPaw(180, 70);
    }

    /**
     * Draws a pawprint. The parameters should specify the upper-left corner of the
     * bounding box containing that pawprint.
     *
     * @param posX The x coord of the up-left corner of the bounding box for the pawprint.
     * @param posY The y coord of the up-left corner
     */
    void drawPaw(double posX, double posY) {
        drawOval(posX + HEEL_OFFSET_X, posY + HEEL_OFFSET_Y, HEEL_WIDTH, HEEL_HEIGHT);

        for (Toe toe : TOES) {
            drawOval(posX + toe.offsetX, posY + toe.offsetY, TOE_WIDTH, TOE_HEIGHT);
        }
    }

    /**
     * Draws a single toe of the pawprint
     *
     * @param posX   The x coord of the up-left corner of the bounding box.
     * @param posY   The y coord of the up-left corner
     * @param width  The width of the oval
     * @param height The height of the oval
     */
    private void drawOval(double posX, double posY, double width, double height) {
        GOval oval = new GOval(posX, posY, width, height);
        oval.setFilled(true);
        add(oval);
    }

    /**
     * A toe's offset from the upper-left corner of the pawprint
     */
    private record Toe(double offsetX, double offsetY) {
    }
}
