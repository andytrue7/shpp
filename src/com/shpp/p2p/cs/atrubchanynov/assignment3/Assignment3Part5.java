package com.shpp.p2p.cs.atrubchanynov.assignment3;

import acm.util.RandomGenerator;
import com.shpp.cs.a.console.TextProgram;

/**
 * Imitates the lucky man game in the Bernoulli's casino.
 * The prize doubles on each heads, the round ends on tails, play until the total reaches the target
 */
public class Assignment3Part5 extends TextProgram {
    /**
     * The number to reach to exit the game
     */
    private static final int TARGET_PRIZE = 20;

    /**
     * The template to print the final game result
     */
    private static final String RESULT_MESSAGE_TEMPLATE = "It took %d game(s) to earn $%d";

    /**
     * The template to print the total score
     */
    private static final String TOTAL_MESSAGE_TEMPLATE = "Your total is $%d";

    /**
     * The template to print the message in the current round
     */
    private static final String ROUND_MESSAGE_TEMPLATE = "This game you earned $%d";

    /**
     * The initial prize the game starts with
     */
    private static final int INITIAL_PRIZE = 1;

    /**
     * The number the prize multiplies by when heads occurs
     */
    private static final int PRIZE_MULTIPLIER = 2;

    @Override
    public void run() {
        GameResult result = playGame(TARGET_PRIZE, INITIAL_PRIZE, PRIZE_MULTIPLIER);

        println(String.format(RESULT_MESSAGE_TEMPLATE, result.rounds(), result.total()));
    }

    /**
     * The main game logic
     *
     * @param targetPrize     the total amount at which the game ends
     * @param initialPrize    the number to start with
     * @param prizeMultiplier the number to multiply by the prize for every "heads" case
     * @return the game result
     */
    private GameResult playGame(int targetPrize, int initialPrize, int prizeMultiplier) {
        long total = 0;
        int rounds = 0;

        RandomGenerator rgen = RandomGenerator.getInstance();

        while (total < targetPrize) {
            long prize = playRound(rgen, initialPrize, prizeMultiplier);

            total += prize;
            rounds++;

            printRoundResult(prize, total);
        }

        return new GameResult(total, rounds);
    }

    /**
     * Prints the game result of the round
     *
     * @param prize the amount of money collected in the round
     * @param total the amount of money collected throughout the game
     */
    private void printRoundResult(long prize, long total) {
        println(String.format(ROUND_MESSAGE_TEMPLATE, prize));
        println(String.format(TOTAL_MESSAGE_TEMPLATE, total));
    }

    /**
     * Simulates the game round
     *
     * @param rgen            to simulate a coin flip
     * @param initialPrize    the number to start with
     * @param prizeMultiplier the number to multiply by the prize for every "heads" case
     * @return the amount of money collected in the one game round
     */
    private int playRound(RandomGenerator rgen, int initialPrize, int prizeMultiplier) {
        int prize = initialPrize;

        while (rgen.nextBoolean()) {
            prize *= prizeMultiplier;
        }
        return prize;
    }

    /**
     * Holds the game result
     *
     * @param total  the amount of money the lucky man won
     * @param rounds the number of rounds played to reach the target to quit the game
     */
    private record GameResult(long total, int rounds) {
    }
}
