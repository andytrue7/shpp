package com.shpp.p2p.cs.atrubchanynov.assignment3;

import com.shpp.cs.a.console.TextProgram;

import java.util.InputMismatchException;

/**
 * Prints the Collatz sequence for a number entered by the user until it reaches 1
 */
public class Assignment3Part2 extends TextProgram {

    /**
     * The prompt message asking a user for a number
     */
    private static final String INPUT_PROMPT = "Enter a number: ";

    /**
     * Shown when the input is not an integer
     */
    private static final String NOT_A_NUMBER_MESSAGE = "Invalid input!";

    /**
     * Shown when the input is zero or negative"
     */
    private static final String NOT_POSITIVE_MESSAGE = "Number must be positive!";

    /**
     * Shown when the sequence has reached 1
     */
    private static final String PROGRAM_COMPLETED_MESSAGE = "Completed.";

    /**
     * Used to print a step when the current number is even
     */
    private static final String EVEN_NUMBER_TEMPLATE = "%d is even so I take half: %d";

    /**
     * Used to print a step when the current number is odd
     */
    private static final String ODD_NUMBER_TEMPLATE = "%d is odd so I make 3n + 1: %d";

    @Override
    public void run() {
        int startNumber = readPositiveInt();

        printCollatzSequence(startNumber);

        println(PROGRAM_COMPLETED_MESSAGE);
    }

    /**
     * Prints each step of the Collatz sequence, starting from startNumber, until it reaches 1
     *
     * @param startNumber the number to start a sequence from
     */
    private void printCollatzSequence(int startNumber) {
        long current = startNumber;

        while (current != 1) {
            long next = nextCollatzValue(current);
            printStep(current, next);
            current = next;
        }
    }

    /**
     * Prints the current step of the sequence
     *
     * @param current the number calculated at the current step
     * @param next    the number to be calculated next
     */
    private void printStep(long current, long next) {
        String template = isEven(current) ? EVEN_NUMBER_TEMPLATE : ODD_NUMBER_TEMPLATE;
        println(String.format(template, current, next));
    }


    /**
     * Calculates the next value of the Collatz sequence:
     * half of the number if it is even, otherwise three times the number plus one.
     * Uses long so that 3n + 1 doesn't overflow even when the sequence starts from Integer.MAX_VALUE
     *
     * @param number the current value of the sequence
     * @return the next value of the sequence
     */
    private long nextCollatzValue(long number) {
        return isEven(number) ? number / 2 : number * 3 + 1;
    }

    /**
     * Requests a positive integer value.
     * The program doesn't accept numbers that exceed the max value supported by the integer type.
     * It loops until the input is valid.
     *
     * @return input value as integer
     */
    private int readPositiveInt() {
        while (true) {
            try {
                int value = readInt(INPUT_PROMPT);

                if (isPositive(value)) {
                    return value;
                }

                println(NOT_POSITIVE_MESSAGE);
            } catch (InputMismatchException ignored) {
                println(NOT_A_NUMBER_MESSAGE);
                readLine();
            }
        }
    }

    /**
     * Checks whether a number is greater than zero
     *
     * @param number the number to validate
     * @return true if the number is positive
     */
    private boolean isPositive(long number) {
        return number > 0;
    }

    /**
     * Defines whether the number is even
     *
     * @param number to check whether it is even
     * @return a boolean value
     */
    private boolean isEven(long number) {
        return number % 2 == 0;
    }
}
