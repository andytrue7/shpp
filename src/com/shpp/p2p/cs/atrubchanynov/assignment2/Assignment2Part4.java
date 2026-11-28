package com.shpp.p2p.cs.atrubchanynov.assignment2;

import acm.graphics.GLabel;
import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;

/**
 * Contains constants and methods to draw a tricolor flag with a label.
 */
public class Assignment2Part4 extends WindowProgram {
    /**
     * The default W of the window. This constant will tell Java to
     * create a window whose width is *approximately* given by this constant. You should
     * not directly use this constant in your program; instead, use getWidth()
     * which return the *exact* width of the window.
     */
    public static final int APPLICATION_WIDTH = 400;

    /**
     * The default H of the window. This constant will tell Java to
     * create a window whose height is *approximately* given by this constant. You should
     * not directly use this constant in your program; instead, use getHeight(),
     * which return the *exact* height of the window.
     */
    public static final int APPLICATION_HEIGHT = 300;

    /**
     * The maximum share of the window width the flag may take
     */
    private static final double FLAG_WIDTH_RATIO = 0.6;

    /**
     * The maximum share of the window height the flag may take
     */
    private static final double FLAG_HEIGHT_RATIO = 0.5;

    /**
     * Flag aspect ratio to avoid flag stretching and keep proportions based on the window size.
     * The ratio goes height to width
     */
    private static final double FLAG_ASPECT_RATIO = 13.0 / 15;

    /**
     * The label text
     */
    private static final String FLAG_LABEL_TEXT = "Flag of Belgium";

    /**
     * The label font name
     */
    private static final String FLAG_LABEL_FONT_NAME = "Arial";

    /**
     * The font size as a share of the flag height
     */
    private static final double FLAG_LABEL_FONT_SIZE_RATIO = 0.12;

    /**
     * Smallest label font size, so the label stays readable in small windows
     */
    private static final int FLAG_LABEL_MIN_FONT_SIZE = 8;

    /**
     * Colors used for the flag
     */
    private static final Color[] FLAG_COLORS = {
            Color.BLACK,
            Color.YELLOW,
            Color.RED,
    };

    @Override
    public void run() {
        double maxWidth = getWidth() * FLAG_WIDTH_RATIO;
        double maxHeight = getHeight() * FLAG_HEIGHT_RATIO;

        double flagWidth = Math.min(maxWidth, maxHeight / FLAG_ASPECT_RATIO);
        double flagHeight = flagWidth * FLAG_ASPECT_RATIO;

        double posX = (getWidth() - flagWidth) / 2;
        double posY = (getHeight() - flagHeight) / 2;

        int fontSize = (int) Math.max(FLAG_LABEL_MIN_FONT_SIZE, (flagHeight * FLAG_LABEL_FONT_SIZE_RATIO));

        drawFlag(posX, posY, flagWidth, flagHeight, FLAG_COLORS);
        drawLabel(FLAG_LABEL_TEXT, FLAG_LABEL_FONT_NAME, fontSize);
    }

    /**
     * Draws a flag
     *
     * @param posX       The x coord of the up-left corner of the flag
     * @param posY       The y coord of the up-left corner
     * @param flagWidth  The flag  width
     * @param flagHeight The flag height
     * @param colors     The flag colors
     */
    private void drawFlag(double posX, double posY, double flagWidth, double flagHeight, Color[] colors) {
        double stripeWidth = flagWidth / colors.length;

        for (int i = 0; i < colors.length; i++) {
            drawRect(posX + stripeWidth * i, posY, stripeWidth, flagHeight, colors[i]);
        }
    }

    /**
     * Draws a rectangle
     *
     * @param posX   The x coord of the up-left corner of the rectangle
     * @param posY   The y coord of the up-left corner
     * @param width  The rect width
     * @param height The rect height
     * @param color  The color of the rectangle
     */
    private void drawRect(double posX, double posY, double width, double height, Color color) {
        GRect rect = new GRect(posX, posY, width, height);
        rect.setFilled(true);
        rect.setColor(color);
        add(rect);
    }

    /**
     * Draws a flag label
     *
     * @param text     The label text
     * @param fontName The label font name. If the font is not installed on the machine, the default one used
     * @param fontSize The label font size
     */
    private void drawLabel(String text, String fontName, int fontSize) {
        GLabel label = new GLabel(text);
        label.setFont(new Font(fontName, Font.BOLD, fontSize));
        label.setLocation(getWidth() - label.getWidth(), getHeight() - label.getDescent());

        add(label);
    }
}
