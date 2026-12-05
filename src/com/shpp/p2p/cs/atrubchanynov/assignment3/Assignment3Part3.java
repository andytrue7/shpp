package com.shpp.p2p.cs.atrubchanynov.assignment3;

import com.shpp.cs.a.console.TextProgram;

/**
 * Contains the method to find the result of raising a number to a power
 */
public class Assignment3Part3 extends TextProgram {

    /**
     * Used to show the program result.
     */
    public static final String PROGRAM_RESULT_MESSAGE = "The result is ";

    /**
     * Asks a user for entering the base number
     */
    public static final String BASE_NUMBER_PROMPT = "Enter the base number: ";

    /**
     * Asks a user for entering the exponent number
     */
    public static final String EXPONENT_NUMBER_PROMPT = "Enter the exponent number: ";

    /**
     * Shows when a user entered the invalid number
     */
    public static final String INVALID_INPUT_MESSAGE = "Invalid input!";

    @Override
    public void run() {
        UserInput input = getUserInput();

        double res = raiseToPower(input.base(), input.exponent());

        println(PROGRAM_RESULT_MESSAGE + res);
    }

    /**
     * Requests base and exponent numbers from a user.
     * Entering extra large base or exponent will cause unusual behavior.
     *
     * @return the record with base and exponent
     */
    private UserInput getUserInput() {
        int exponent;
        double base;

        while (true) {
            try {
                print(BASE_NUMBER_PROMPT);
                base = readDouble();

                print(EXPONENT_NUMBER_PROMPT);
                exponent = readInt();

                break;
            } catch (Exception ignored) {
                println(INVALID_INPUT_MESSAGE);
                readLine();
            }
        }
        return new UserInput(base, exponent);
    }

    /**
     * Collects user input
     *
     * @param base     the number to raise to a pawer
     * @param exponent the power for raising a number
     */
    private record UserInput(double base, int exponent) {
    }

    /**
     * Finds the result of raising a number to a power.
     * The method accepts negative base and negative exponent.
     * In case of negative base the method calculates the follow way: (-2)^2 = 4.
     *
     * @param base     the number to raise to a pawer
     * @param exponent the power for raising a number
     * @return the result of raising a base to an exponent
     */
    private double raiseToPower(double base, int exponent) {
        if (exponent == 0) {
            return 1;
        }

        if (base == 0) {
            return 0;
        }

        if (exponent < 0) {
            exponent = -exponent;
            base = 1 / base;
        }

        double res = 1;

        for (int i = 1; i <= exponent; i++) {
            res *= base;
        }

        return res;
    }
}
