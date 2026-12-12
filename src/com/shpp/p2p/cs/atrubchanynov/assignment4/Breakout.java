package com.shpp.p2p.cs.atrubchanynov.assignment4;

import acm.graphics.GObject;
import acm.graphics.GOval;
import acm.graphics.GRect;
import acm.util.RandomGenerator;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;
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
    private static final Color[] brickColors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN};

    /**
     *
     */
    private GRect paddle;

    /**
     *
     */
    private double vx;

    /**
     *
     */
    private double vy = 3.0;

    @Override
    public void run() {
        addMouseListeners();
        createPaddle((getWidth() - PADDLE_WIDTH) / 2, getHeight() - PADDLE_HEIGHT * 5, PADDLE_WIDTH, PADDLE_HEIGHT);

        RandomGenerator rgen = RandomGenerator.getInstance();
        vx = rgen.nextDouble(1.0, 3.0);
        if (rgen.nextBoolean(0.5))
            vx = -vx;

        GOval ball = createBall();

        createBrickWall();

        while (true) {
            ball.move(vx, vy);

            if (ball.getX() <= 0 || ball.getX() + ball.getWidth() >= getWidth()) {
                vx = -vx;
            }

            if (ball.getY() <= 0 || ball.getY() + ball.getHeight() >= getHeight()) {
                vy = -vy;
            }

            GObject collider = getCollidingObject(ball);

            if (collider == paddle) {
                vy = -vy;
            } else if (collider != null) {
                remove(collider);
                vy = -vy;
            }

            pause(10);
        }
    }

    /**
     *
     * @param mouseEvent the event to be processed
     */
    public void mouseMoved(MouseEvent mouseEvent) {
        double x = mouseEvent.getX() - paddle.getWidth() / 2;

        if (x >= 0 && (mouseEvent.getX() + paddle.getWidth() / 2) <= getWidth()) {
            paddle.setLocation(x, paddle.getY());
        }
    }

    /**
     *
     */
    private void createBrickWall() {
        double brickWidth = (double) (getWidth() - (NBRICKS_PER_ROW - 1) * BRICK_SEP) / NBRICKS_PER_ROW;
        double x = (getWidth() - (NBRICKS_PER_ROW * brickWidth + (NBRICKS_PER_ROW - 1) * BRICK_SEP)) / 2;

        for (int row = 0; row < NBRICK_ROWS; row++) {
            for (int col = 0; col < NBRICKS_PER_ROW; col++) {
                GRect brick = new GRect(x + (brickWidth + BRICK_SEP) * col, BRICK_Y_OFFSET + (BRICK_HEIGHT + BRICK_SEP) * row, brickWidth, BRICK_HEIGHT);
                brick.setFilled(true);
                brick.setColor(brickColors[row / 2]);
                add(brick);
            }
        }
    }

    /**
     *
     * @param collisionBox
     * @return
     */
    private GObject getCollidingObject(GObject collisionBox) {
        GObject collidingObject;

        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 2; col++) {
                double x = col == 0 ? collisionBox.getX() : collisionBox.getX() + collisionBox.getWidth();
                double y = row == 0 ? collisionBox.getY() : collisionBox.getY() + collisionBox.getHeight();

                collidingObject = getElementAt(x, y);

                if (collidingObject != null) {
                    return collidingObject;
                }
            }
        }

        return null;
    }

    /**
     *
     * @param x
     * @param y
     * @param paddleWidth
     * @param paddleHeight
     */
    private void createPaddle(int x, int y, int paddleWidth, int paddleHeight) {
        paddle = new GRect(x, y, paddleWidth, paddleHeight);
        paddle.setFilled(true);
        add(paddle);
    }

    /**
     *
     * @return
     */
    private GOval createBall() {
        GOval ball = new GOval((getWidth() - 10) / 2.0, (getHeight() - 10) / 2.0, 10, 10);
        ball.setFilled(true);
        add(ball);

        return ball;
    }
}
