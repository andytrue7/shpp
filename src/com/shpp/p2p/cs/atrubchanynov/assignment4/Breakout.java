package com.shpp.p2p.cs.atrubchanynov.assignment4;

import acm.graphics.GLabel;
import acm.graphics.GObject;
import acm.graphics.GOval;
import acm.graphics.GRect;
import acm.util.RandomGenerator;
import com.shpp.cs.a.graphics.WindowProgram;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.Map;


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
    private static final int NBRICKS_PER_ROW = 10;

    /**
     * Number of rows of bricks
     */
    private static final int NBRICK_ROWS = 10;

    /**
     * Separation between bricks
     */
    private static final int BRICK_SEP = 4;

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
     * Number of turns
     */
    private static final int NTURNS = 3;

    /**
     * The collection of brick colors
     */
    private static final Color[] brickColors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN};

    /**
     * The number of score a user can get for the certain brick
     */
    private static final Map<Color, Integer> bricksValue = new HashMap<Color, Integer>();

    static {
        bricksValue.put(Color.RED, 50);
        bricksValue.put(Color.ORANGE, 40);
        bricksValue.put(Color.YELLOW, 30);
        bricksValue.put(Color.GREEN, 20);
        bricksValue.put(Color.CYAN, 10);
    }

    /**
     * The text shown in case of winning
     */
    private static final String GAME_WIN_TEMPLATE = "Congratulations! Your score: ";

    /**
     * The text shown in case of losing
     */
    private static final String GAME_OVER_TEMPLATE = "Game over! Your score: ";

    /**
     * The delay in milliseconds between frames
     */
    private static final double PAUSE_TIME = 10;

    /**
     * The paddle
     */
    private GRect paddle;


    /**
     * The velocity x
     */
    private double vx;

    /**
     * The velocity y
     */
    private double vy = 3.0;

    /**
     * The number of bricks in the game
     */
    private int bricksNum = 0;

    /**
     * The game score
     */
    private int gameScore = 0;

    @Override
    public void run() {
        double brickWidth = (double) (getWidth() - (NBRICKS_PER_ROW - 1) * BRICK_SEP) / NBRICKS_PER_ROW;

        addMouseListeners();
        createPaddle(
                (getWidth() - PADDLE_WIDTH) / 2,
                getHeight() - PADDLE_OFFSET_Y - PADDLE_HEIGHT,
                PADDLE_WIDTH,
                PADDLE_HEIGHT
        );
        GOval ball = createBall(
                (double) (getWidth() - BALL_DIAMETER) / 2,
                (double) (getHeight() - BALL_DIAMETER) / 2,
                BALL_DIAMETER);
        createBrickWall(
                brickWidth,
                BRICK_HEIGHT,
                BRICK_SEP,
                NBRICK_ROWS,
                NBRICKS_PER_ROW,
                WALL_OFFSET_Y,
                brickColors
        );
        GLabel livesLabel = createLabel("Lives: " + NTURNS);
        livesLabel.setLocation(getWidth() - livesLabel.getWidth(), livesLabel.getHeight());

        GLabel scoreLabel = createLabel("Score: " + gameScore);
        scoreLabel.setLocation((getWidth() - scoreLabel.getWidth()) / 2, getHeight() - scoreLabel.getDescent());

        generateVelocityX();
        waitForClick();

        boolean isWin = playGame(ball, NTURNS, livesLabel, scoreLabel);

        if (isWin) {
            printResult(GAME_WIN_TEMPLATE);
        } else {
            printResult(GAME_OVER_TEMPLATE);
        }
    }

    /**
     * Moves the paddle to follow the mouse stopping at the horizontal window sides
     *
     * @param mouseEvent the event to be processed
     */
    public void mouseMoved(MouseEvent mouseEvent) {
        double mousePositionX = mouseEvent.getX() - paddle.getWidth() / 2;

        if (mousePositionX >= 0 && (mouseEvent.getX() + paddle.getWidth() / 2) <= getWidth()) {
            paddle.setLocation(mousePositionX, paddle.getY());
        }
    }

    /**
     * Prints the game result
     *
     * @param text to print
     */
    private void printResult(String text) {
        GLabel resultLabel = createLabel(text + gameScore);
        resultLabel.setLocation((getWidth() - resultLabel.getWidth()) / 2, (getHeight() - resultLabel.getHeight()) / 2);
    }

    /**
     * Generates the random x velocity
     */
    private void generateVelocityX() {
        RandomGenerator rgen = RandomGenerator.getInstance();
        vx = rgen.nextDouble(1.0, 3.0);
        if (rgen.nextBoolean(0.5))
            vx = -vx;
    }

    /**
     * Describes the game logic
     *
     * @param ball       the game object to eliminate bricks
     * @param livesLabel to display the number of attempts a user has in a game
     * @param scoreLabel to display the number of score a user gets during the game
     * @return
     */
    private boolean playGame(GOval ball, int totalTurns, GLabel livesLabel, GLabel scoreLabel) {
        int turns = totalTurns;

        while (turns > 0 && bricksNum > 0) {
            ball.move(vx, vy);
            GObject collider = getCollidingObject(ball);

            interactWithCollidingObject(collider);
            turns = interactWithWalls(ball) ? turns - 1 : turns;

            livesLabel.setLabel("Lives: " + (turns));
            scoreLabel.setLabel("Score: " + (gameScore));


            pause(PAUSE_TIME);
        }

        return bricksNum == 0;
    }

    /**
     * Describes the interaction with the window sides
     *
     * @param ball the object which interacts with the window sides
     * @return boolean if the object hits the bottom line which means the game resets and the player loses one attempt
     */
    private boolean interactWithWalls(GOval ball) {
        boolean isBottomLineHit = false;

        if (ball.getX() <= 0 || ball.getX() + ball.getWidth() >= getWidth()) {
            vx = -vx;
        }

        if (ball.getY() <= 0) {
            vy = -vy;
        }

        if (ball.getY() + ball.getHeight() >= getHeight()) {
            isBottomLineHit = true;
            ball.setLocation((double) (getWidth() - BALL_DIAMETER) / 2, (double) (getHeight() - BALL_DIAMETER) / 2);
        }

        return isBottomLineHit;
    }

    /**
     * Describes the interaction with the colliding object
     *
     * @param collider
     */
    private void interactWithCollidingObject(GObject collider) {
        if (collider == paddle) {
            vy = -Math.abs(vy);
        } else if (collider instanceof GRect) {
            gameScore += bricksValue.get(collider.getColor());
            remove(collider);
            bricksNum--;
            vy = -vy;
        }
    }

    /**
     * Gets the colliding object at the coordinates of the collisionBox side
     *
     * @param collisionBox the object which collides to
     * @return the colliding object or null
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
     * Creates the wall of bricks
     *
     * @param brickWidth   the brick width
     * @param brickHeight  the brick height
     * @param brickSpacing the brick spacing
     * @param brickRows    the number of brick rows
     * @param brickCols    the number of bricks in a row
     * @param wallOffsetY  the number the wall is placed from the window boundary vertically
     * @param brickColors  the array of brick colors
     */
    private void createBrickWall(
            double brickWidth,
            double brickHeight,
            double brickSpacing,
            int brickRows,
            int brickCols,
            int wallOffsetY,
            Color[] brickColors
    ) {
        double x = (getWidth() - (brickCols * brickWidth + (brickCols - 1) * brickSpacing)) / 2;

        for (int row = 0; row < brickRows; row++) {
            for (int col = 0; col < brickCols; col++) {
                createBrick(
                        x + (brickWidth + brickSpacing) * col,
                        wallOffsetY + (brickHeight + brickSpacing) * row,
                        brickWidth,
                        brickHeight,
                        brickColors[row / 2]
                );

                bricksNum++;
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
     * @return a ball
     */
    private GOval createBall(double x, double y, double diameter) {
        GOval ball = new GOval(x, y, diameter, diameter);
        ball.setFilled(true);
        add(ball);

        return ball;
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
        label.setFont(new Font("Arial", Font.BOLD, 20));
        add(label);

        return label;
    }
}
