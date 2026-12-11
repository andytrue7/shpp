package com.shpp.p2p.cs.atrubchanynov.assignment4;

import acm.graphics.GRect;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.event.MouseEvent;

/**
 * Implement the game "Breakout"
 */
public class Breakout extends WindowProgram {

    /**
     * Width and height of application window in pixels
     */
    public static final int APPLICATION_WIDTH = 400;
    public static final int APPLICATION_HEIGHT = 600;

    /**
     * Dimensions of the paddle
     */
    private static final int PADDLE_WIDTH = 60;
    private static final int PADDLE_HEIGHT = 10;

    /**
     * Offset of the paddle up from the bottom
     */
    private static final int PADDLE_Y_OFFSET = 30;

    /**
     * Number of bricks per row
     */
    private static final int NBRICKS_PER_ROW = 10;

    /**
     * Number of rows of bricks
     */
    private static final int NBRICK_ROWS = 10;

    /**
     * Separation between bricks
     */
    private static final int BRICK_SEP = 4;

    /** It's a bad idea to calculate brick width from APPLICATION_WIDTH */
    // private static final int BRICK_WIDTH =
    //        (APPLICATION_WIDTH - (NBRICKS_PER_ROW - 1) * BRICK_SEP) / NBRICKS_PER_ROW;

    /**
     * Height of a brick
     */
    private static final int BRICK_HEIGHT = 8;

    /**
     * Radius of the ball in pixels
     */
    private static final int BALL_RADIUS = 10;

    /**
     * Offset of the top brick row from the top
     */
    private static final int BRICK_Y_OFFSET = 70;

    /**
     * Number of turns
     */
    private static final int NTURNS = 3;

    /**
     *
     */
    private static GRect paddle;

    @Override
    public void run() {
        createPaddle((getWidth() - PADDLE_WIDTH) / 2, getHeight() - PADDLE_HEIGHT * 5, PADDLE_WIDTH, PADDLE_HEIGHT);
        addMouseListeners();
    }

    private void createPaddle(int x, int y, int paddleWidth, int paddleHeight) {
        paddle = new GRect(x, y, paddleWidth, paddleHeight);
        paddle.setFilled(true);
        add(paddle);
    }

    public void mouseMoved(MouseEvent mouseEvent) {
        double x = mouseEvent.getX() - paddle.getWidth() / 2;
        println("MouseEvent getX:" + mouseEvent.getX());
        println("X: " + x);
        println("getWidth: " + getWidth());

        if (x >= 0 && (mouseEvent.getX() + paddle.getWidth() / 2) <= getWidth()) {
            paddle.setLocation(x, paddle.getY());
        }
    }
}
