package com.shpp.p2p.cs.atrubchanynov.assignment3;

import com.shpp.cs.a.console.TextProgram;

import java.util.InputMismatchException;
import java.util.function.Function;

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
    private static final int INIT_BASE = 1;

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
        double base = readNumber(BASE_NUMBER_PROMPT, this::readDouble);
        int exponent = readNumber(EXPONENT_NUMBER_PROMPT, this::readInt);

        return new PowerOperands(base, exponent);
    }

    /**
     * The generic helper method reads a number
     *
     * @param prompt asks a user to enter a number
     * @param reader reads the number of the certain type
     * @param <T>    the generic parameter covers the return type as extended from Number
     * @return the requested number
     */
    private <T extends Number> T readNumber(String prompt, Function<String, T> reader) {
        while (true) {
            try {
                return reader.apply(prompt);
            } catch (InputMismatchException ignored) {
                println(INVALID_INPUT_MESSAGE);
                readLine();
            }
        }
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
    private double power(double base, long exponent) {
        if (exponent == 0) {
            return 1;
        }

        double localBase = base;
        double result = INIT_BASE;

        if (exponent < 0) {
            localBase = 1 / base;
        }

        long positiveExponent = Math.abs(exponent);

        for (int i = 0; i < positiveExponent; i++) {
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
