package com.shpp.p2p.cs.atrubchanynov.assignment3;

import com.shpp.cs.a.console.TextProgram;

/**
 * Contains the methods to read base and exponent numbers and find the result of raising the base to the exponent
 */
public class Assignment3Part3 extends TextProgram {

    /**
     * Used to show the program result.
     */
    private static final String RESULT_MESSAGE = "The result is ";

    /**
     * Asks a user for entering the base number
     */
    private static final String BASE_NUMBER_PROMPT = "Enter the base number: ";

    /**
     * Asks a user for entering the exponent number
     */
    private static final String EXPONENT_NUMBER_PROMPT = "Enter the exponent number: ";

    /**
     * Shows when a user entered the invalid number
     */
    private static final String INVALID_INPUT_MESSAGE = "Invalid input!";

    /**
     * The number the raising to power starts from
     */
    private static final int INITIAL_RESULT = 1;

    @Override
    public void run() {
        PowerOperands input = readInput();

        double result = power(input.base(), input.exponent());

        println(RESULT_MESSAGE + result);
    }

    /**
     * Requests base and exponent numbers from a user.
     * It loops until the input is valid.
     *
     * @return the record with base and exponent
     */
    private PowerOperands readInput() {
        double base = InputReader.read(
                this,
                BASE_NUMBER_PROMPT,
                this::readDouble,
                b -> !Double.isNaN(b) && !Double.isInfinite(b),
                INVALID_INPUT_MESSAGE
        );
        int exponent = InputReader.read(
                this,
                EXPONENT_NUMBER_PROMPT,
                this::readInt,
                e -> true,
                INVALID_INPUT_MESSAGE
        );

        return new PowerOperands(base, exponent);
    }

    /**
     * Calculates the result of raising a number to a power.
     * The method can accept negative base and negative exponent. In case of negative exponent: a^-n == (1/a)^n
     * Zero raised to a negative power returns Infinity.
     * The exponent has a long type which protects from the overflow.
     *
     * @param base     the number to raise to a power
     * @param exponent the power for raising a number
     * @return the result of raising a base to an exponent
     */
    private double power(double base, int exponent) {
        double localBase = base;
        double result = INITIAL_RESULT;

        int absoluteExponent = exponent;

        if (exponent < 0) {
            absoluteExponent = Math.abs(exponent);
            localBase = 1 / base;
        }

        for (int i = 0; i < absoluteExponent; i++) {
            result *= localBase;
        }

        return result;
    }

    /**
     * Holds the base and exponent entered by the user.
     *
     * @param base     the number to raise to a power
     * @param exponent the power for raising a number
     */
    private record PowerOperands(double base, int exponent) {
    }
}
