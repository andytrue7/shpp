package com.shpp.p2p.cs.atrubchanynov.assignment3;

import com.shpp.cs.a.console.TextProgram;

import java.util.InputMismatchException;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * The class helper.
 * Contains a method to read input data
 */
final class InputReader {
    private InputReader() {
    }

    /**
     * Reads input data
     *
     * @param program
     * @param prompt         the question to answer on input
     * @param reader         the function to read a value
     * @param condition      to validate the input
     * @param invalidMessage to show in case of invalid input
     * @param <T>
     * @return data received from input
     */
    static <T> T read(
            TextProgram program,
            String prompt,
            Function<String, T> reader,
            Predicate<T> condition,
            String invalidMessage
    ) {
        while (true) {
            try {
                T value = reader.apply(prompt);
                if (condition.test(value)) {
                    return value;
                }
            } catch (InputMismatchException _) {
                program.readLine();
            }
            program.println(invalidMessage);
        }
    }
}
