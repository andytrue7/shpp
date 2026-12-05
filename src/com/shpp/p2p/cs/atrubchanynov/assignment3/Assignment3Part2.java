package com.shpp.p2p.cs.atrubchanynov.assignment3;

import com.shpp.cs.a.console.TextProgram;

/**
 * Contains constants and methods used to find a one from a provided number
 */
public class Assignment3Part2 extends TextProgram {

    /**
     * The prompt message asking a user for the action
     */
    private static final String INPUT_PROMPT = "Enter a number: ";

    /**
     * The message used for the validation purposes.
     */
    private static final String INVALID_INPUT_MESSAGE = "Invalid input!";

    /**
     * The message used for the validation purposes.
     */
    private static final String POSITIVE_NUMBER_MESSAGE = "Number must be positive!";

    /**
     * The message stands for the program completion.
     */
    private static final String PROGRAM_COMPLETED_MESSAGE = "Completed.";

    @Override
    public void run() {
        int inputNumber = getInputNumber();

        findOneFromNumber(inputNumber);

        println(PROGRAM_COMPLETED_MESSAGE);
    }

    /**
     * Finds a one from a provided number as a result of arithmetic operations like dividing by 2 if the number is even
     * and multiplying by 3 plus 1 if the number is odd
     *
     * @param inputNumber has to be a positive integer
     */
    private void findOneFromNumber(int inputNumber) {
        if (!isNumberPositive(inputNumber)) {
            return;
        }

        long res = inputNumber;

        while (res != 1) {
            if (res % 2 == 0) {
                println(String.format("%d is even so I take half: %d", res, divideByTwo(res)));
                res = divideByTwo(res);

            } else {
                println(String.format("%d is odd so I make 3n + 1: %d", res, multiplyByThreePlusOne(res)));
                res = multiplyByThreePlusOne(res);
            }
        }
    }

    /**
     * Requests a positive integer value.
     * The program doesn't accept numbers that exceed the max value supported by the integer type.
     *
     * @return input value as integer
     */
    private int getInputNumber() {
        int inputNumber;

        while (true) {
            print(INPUT_PROMPT);

            try {
                inputNumber = readInt();

                if (!isNumberPositive(inputNumber)) {
                    continue;
                }

                break;
            } catch (Exception ignored) {
                println(INVALID_INPUT_MESSAGE);
                readLine();
            }
        }
        return inputNumber;
    }

    /**
     * The helper method used for validation purposes.
     * Checks if a number is positive.
     *
     * @param number
     * @return boolean as a result of checking on if a number is positive
     */
    private boolean isNumberPositive(long number) {
        if (number < 1) {
            println(POSITIVE_NUMBER_MESSAGE);
            return false;
        }

        return true;
    }

    /**
     * The helper method to keep a repeated operation in a single place
     *
     * @param number to perform an operation over it
     * @return the result of the operation of diving number by 2
     */
    private long divideByTwo(long number) {
        return number / 2;
    }

    /**
     * Helper method to keep a repeated operation in a single place
     *
     * @param number to perform an operation over it
     * @return the result of the operation of multiplipling the number by 3 and adding 1
     */
    private long multiplyByThreePlusOne(long number) {
        return number * 3 + 1;
    }
}
