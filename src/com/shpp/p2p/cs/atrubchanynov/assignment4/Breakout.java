package com.shpp.p2p.cs.atrubchanynov.assignment4;

import acm.graphics.GLabel;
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
     * The width of application window in pixels
     */
    public static final int APPLICATION_WIDTH = 400;

    /**
     * The height of application window in pixels
     */
    public static final int APPLICATION_HEIGHT = 600;

    /**
     * The width of the paddle
     */
    private static final int PADDLE_WIDTH = 60;

    /**
     * The height of the paddle
     */
    private static final int PADDLE_HEIGHT = 10;

    /**
     * Offset of the paddle up from the bottom
     */
    private static final int PADDLE_OFFSET_Y = 50;

    /**
     * Number of bricks per row
     */
    private static final int BRICKS_PER_ROW = 10;

    /**
     * Number of rows of bricks
     */
    private static final int BRICK_ROWS = 10;

    /**
     * Separation between bricks
     */
    private static final int BRICK_SPACING = 4;

    /**
     * Height of a brick
     */
    private static final int BRICK_HEIGHT = 8;

    /**
     * The diameter of the ball in pixels
     */
    private static final int BALL_DIAMETER = 10;

    /**
     * Offset of the top brick row from the top
     */
    private static final int WALL_OFFSET_Y = 70;

    /**
     * Number of attempts a user has to win the game
     */
    private static final int TURNS = 3;

    /**
     * The text shown in case of winning
     */
    private static final String WIN_TEMPLATE = "Congratulations! Your score: %d";

    /**
     * The text shown in case of losing
     */
    private static final String LOSE_TEMPLATE = "Game over! Your score: %d";

    /**
     * Format of the turns label
     */
    private static final String TURNS_TEMPLATE = "Turns: %d";

    /**
     * Format of the score label
     */
    private static final String SCORE_TEMPLATE = "Score: %d";

    /**
     * The delay in milliseconds between frames
     */
    private static final double PAUSE_TIME = 10;

    /**
     * The label font size
     */
    private static final int LABEL_FONT_SIZE = 20;

    /**
     * The label font name
     */
    private static final String LABEL_FONT_NAME = "Arial";

    /**
     * The points for the red brick elimination
     */
    private static final int RED_POINTS = 50;

    /**
     * The points for the orange brick elimination
     */
    private static final int ORANGE_POINTS = 40;

    /**
     * The points for the yellow brick elimination
     */
    private static final int YELLOW_POINTS = 30;

    /**
     * The points for the green brick elimination
     */
    private static final int GREEN_POINTS = 20;

    /**
     * The points for the cyan brick elimination
     */
    private static final int CYAN_POINTS = 10;

    /**
     * The number of rows per color in the wall
     */
    private static final int ROWS_PER_COLOR = 2;

    /**
     * The minimal horizontal ball speed
     */
    private static final double MIN_BALL_SPEED_X = 1.0;

    /**
     * The maximal horizontal ball speed
     */
    private static final double MAX_BALL_SPEED_X = 3.0;

    /**
     * The paddle
     */
    private GRect paddle;

    /**
     * The horizontal ball speed in pixels per frame.
     * It generated randomly
     */
    private double vx;

    /**
     * The vertical ball speed in pixels per frame
     */
    private double vy = 3.0;

    /**
     * The number of bricks left in the game
     */
    private int bricksLeft;

    /**
     * The game score
     */
    private int score;

    /**
     * The ball
     */
    private GOval ball;

    /**
     * The turns label
     */
    private GLabel turnsLabel;

    /**
     * The score label
     */
    private GLabel scoreLabel;

    /**
     * The generator instance
     */
    private final RandomGenerator rgen = RandomGenerator.getInstance();


    @Override
    public void run() {
        setUpGame();
        playGame();
        String template = bricksLeft == 0 ? WIN_TEMPLATE : LOSE_TEMPLATE;
        printResult(String.format(template, score));
    }

    /**
     * Moves the paddle to follow the mouse stopping at the horizontal window sides.
     * Clamps the position so the paddle stays inside the window even if the mouse moves fast or leaves it.
     *
     * @param mouseEvent the event to be processed
     */
    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        double x = mouseEvent.getX() - paddle.getWidth() / 2;

        x = Math.clamp(x, 0, getWidth() - paddle.getWidth());
        paddle.setLocation(x, paddle.getY());
    }

    /**
     * Creates all the needed game objects and add listeners
     */
    private void setUpGame() {
        double brickWidth = (double) (getWidth() - (BRICKS_PER_ROW - 1) * BRICK_SPACING) / BRICKS_PER_ROW;

        createPaddle(
                (getWidth() - PADDLE_WIDTH) / 2,
                getHeight() - PADDLE_OFFSET_Y - PADDLE_HEIGHT,
                PADDLE_WIDTH,
                PADDLE_HEIGHT
        );
        createBrickWall(
                brickWidth,
                BRICK_HEIGHT,
                BRICK_SPACING,
                BRICK_ROWS,
                BRICKS_PER_ROW,
                WALL_OFFSET_Y
        );
        createBall(
                (getWidth() - BALL_DIAMETER) / 2.0,
                (getHeight() - BALL_DIAMETER) / 2.0,
                BALL_DIAMETER);
        createLabels();
        addMouseListeners();
    }

    /**
     * Creates labels with the information e.g. turns left and score
     */
    private void createLabels() {
        turnsLabel = createLabel("");
        scoreLabel = createLabel("");

        updateLabels(TURNS);
    }

    /**
     * Prints the game result
     *
     * @param text to print
     */
    private void printResult(String text) {
        GLabel resultLabel = createLabel(text);
        resultLabel.setLocation((getWidth() - resultLabel.getWidth()) / 2, (getHeight() - resultLabel.getHeight()) / 2);
    }

    /**
     * Generates the random x velocity
     */
    private void generateVelocityX() {
        vx = rgen.nextDouble(MIN_BALL_SPEED_X, MAX_BALL_SPEED_X);
        if (rgen.nextBoolean())
            vx = -vx;
    }

    /**
     * Runs the main game loop until all turns are used or all bricks are eliminated.
     * Each serve waits for a mouse click. On every frame the method moves the ball,
     * handles collisions with the walls and game objects, and refreshes the labels.
     * The player loses a turn when the ball reaches the bottom of the window.
     */
    private void playGame() {
        int turnsLeft = TURNS;
        serveBall();

        while (turnsLeft > 0 && bricksLeft > 0) {
            ball.move(vx, vy);
            bounceOffWalls();
            handleCollision();

            boolean isBallBelowWindow = ball.getY() + ball.getHeight() >= getHeight();
            if (isBallBelowWindow) {
                turnsLeft--;
                if (turnsLeft > 0) {
                    updateLabels(turnsLeft);
                    serveBall();
                }
            }

            updateLabels(turnsLeft);
            pause(PAUSE_TIME);
        }
    }

    /**
     * Resets the ball each failed turn
     */
    private void serveBall() {
        ball.setLocation((getWidth() - BALL_DIAMETER) / 2.0, (getHeight() - BALL_DIAMETER) / 2.0);
        generateVelocityX();
        waitForClick();
    }

    /**
     * Updates labels
     *
     * @param turnsLeft the number of turns left
     */
    private void updateLabels(int turnsLeft) {
        turnsLabel.setLabel(String.format(TURNS_TEMPLATE, turnsLeft));
        turnsLabel.setLocation(getWidth() - turnsLabel.getWidth(), turnsLabel.getAscent());

        scoreLabel.setLabel(String.format(SCORE_TEMPLATE, score));
        scoreLabel.setLocation((getWidth() - scoreLabel.getWidth()) / 2, getHeight() - scoreLabel.getDescent());
    }

    /**
     * Describes the interaction with the window sides
     */
    private void bounceOffWalls() {
        if (ball.getX() <= 0) {
            vx = Math.abs(vx);
        } else if (ball.getX() + ball.getWidth() >= getWidth()) {
            vx = -Math.abs(vx);
        }

        if (ball.getY() <= 0) {
            vy = Math.abs(vy);
        }
    }

    /**
     * Describes the interaction with the colliding object
     */
    private void handleCollision() {
        GObject collider = getCollidingObject();

        if (collider == paddle) {
            handlePaddleCollision();
        } else if (collider instanceof GRect) {
            handleBrickCollision(collider);
        }
    }

    /**
     * Contains the logic when the ball hits the paddle.
     * Uses Math.abs when bouncing off the paddle so the ball doesn't get stuck sliding on it.
     */
    private void handlePaddleCollision() {
        double overlapLeft = ball.getX() + ball.getWidth() - paddle.getX();
        double overlapRight = paddle.getX() + paddle.getWidth() - ball.getX();
        double overlapTop = ball.getY() + ball.getHeight() - paddle.getY();

        double minXOverlap = Math.min(overlapLeft, overlapRight);
        if (minXOverlap < overlapTop) {
            if (overlapLeft < overlapRight) {
                vx = -Math.abs(vx);
                ball.setLocation(paddle.getX() - ball.getWidth(), ball.getY());
            } else {
                vx = Math.abs(vx);
                ball.setLocation(paddle.getX() + paddle.getWidth(), ball.getY());
            }
        } else {
            vy = -Math.abs(vy);
            ball.setLocation(ball.getX(), paddle.getY() - ball.getHeight());
        }
    }

    /**
     * Contains the logic when the ball hits the brick
     *
     * @param brick the brick that was hit
     */
    private void handleBrickCollision(GObject brick) {
        score += BrickType.pointsOf(brick.getColor());
        remove(brick);
        bricksLeft--;
        vy = -vy;
    }

    /**
     * Searches for the colliding object with the ball
     *
     * @return the colliding object or null
     */
    private GObject getCollidingObject() {
        GObject collidingObject;

        double[] xs = {ball.getX(), ball.getX() + ball.getWidth()};
        double[] ys = {ball.getY(), ball.getY() + ball.getHeight()};

        for (double y : ys) {
            for (double x : xs) {
                collidingObject = getElementAt(x, y);

                if (collidingObject != null) {
                    return collidingObject;
                }
            }
        }

        return null;
    }

    /**
     * Creates the wall of bricks
     *
     * @param brickWidth   the brick width
     * @param brickHeight  the brick height
     * @param brickSpacing the brick spacing
     * @param brickRows    the number of brick rows
     * @param brickCols    the number of bricks in a row
     * @param wallOffsetY  the number the wall is placed from the window boundary vertically
     */
    private void createBrickWall(
            double brickWidth,
            double brickHeight,
            double brickSpacing,
            int brickRows,
            int brickCols,
            int wallOffsetY
    ) {
        double x = (getWidth() - (brickCols * brickWidth + (brickCols - 1) * brickSpacing)) / 2;
        BrickType[] types = BrickType.values();

        for (int row = 0; row < brickRows; row++) {
            for (int col = 0; col < brickCols; col++) {
                createBrick(
                        x + (brickWidth + brickSpacing) * col,
                        wallOffsetY + (brickHeight + brickSpacing) * row,
                        brickWidth,
                        brickHeight,
                        types[(row / ROWS_PER_COLOR) % types.length].color
                );

                bricksLeft++;
            }
        }
    }

    /**
     * Creates a paddle
     *
     * @param x      the x coordinate of the upper left corner
     * @param y      the y coordinate of the upper left corner
     * @param width  the paddle width
     * @param height the paddle height
     */
    private void createPaddle(int x, int y, int width, int height) {
        paddle = new GRect(x, y, width, height);
        paddle.setFilled(true);
        add(paddle);
    }

    /**
     * Creates a ball
     *
     * @param x        the x coordinate of the upper left corner of the bounding box
     * @param y        the y coordinate of the upper left corner of the bounding box
     * @param diameter the ball diameter
     */
    private void createBall(double x, double y, double diameter) {
        ball = new GOval(x, y, diameter, diameter);
        ball.setFilled(true);
        add(ball);
    }

    /**
     * Creates a brick
     *
     * @param x      the x coordinate of the upper left corner
     * @param y      the y coordinate of the upper left corner
     * @param width  the brick width
     * @param height the brick height
     * @param color  the brick color
     */
    private void createBrick(double x, double y, double width, double height, Color color) {
        GRect brick = new GRect(x, y, width, height);
        brick.setFilled(true);
        brick.setColor(color);
        add(brick);
    }

    /**
     * Creates a label
     *
     * @param text to show as a label
     * @return a label
     */
    private GLabel createLabel(String text) {
        GLabel label = new GLabel(text);
        label.setFont(new Font(LABEL_FONT_NAME, Font.BOLD, LABEL_FONT_SIZE));
        add(label);

        return label;
    }

    /**
     * Holds colors with their points
     */
    private enum BrickType {
        RED(Color.RED, RED_POINTS), ORANGE(Color.ORANGE, ORANGE_POINTS), YELLOW(Color.YELLOW, YELLOW_POINTS),
        GREEN(Color.GREEN, GREEN_POINTS), CYAN(Color.CYAN, CYAN_POINTS);

        private final Color color;
        private final int points;

        BrickType(Color color, int points) {
            this.color = color;
            this.points = points;
        }

        static int pointsOf(Color color) {
            for (BrickType type : values()) {
                if (type.color.equals(color)) {
                    return type.points;
                }
            }
            return 0;
        }
    }
}
