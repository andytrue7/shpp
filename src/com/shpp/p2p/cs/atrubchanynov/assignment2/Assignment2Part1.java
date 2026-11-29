package com.shpp.p2p.cs.atrubchanynov.assignment2;

import com.shpp.cs.a.console.TextProgram;

import java.util.Locale;

/**
 * Contains methods to find square roots in a square equation based on the input values
 */
public class Assignment2Part1 extends TextProgram {
    /**
     * The number of coefficients required to get from the user input
     */
    private static final int NUM_OF_COEFFICIENTS = 3;

    /**
     * The console input template as a hint for the user
     */
    private static final String INPUT_DATA_TEMPLATE = "Please enter %s: ";

    /**
     * The console output template used in case of two roots found
     */
    private static final String TWO_ROOTS_TEMPLATE = "There are two roots: %.1f and %.1f";

    /**
     * The console output template used in case of one root found
     */
    private static final String ONE_ROOT_TEMPLATE = "There is one root: %.1f";

    /**
     * The console output template used in case of no roots found
     */
    private static final String ZERO_ROOT_TEMPLATE = "There are no real roots";

    /**
     * The coefficients names as a part of console input template
     */
    private static final String[] coefficientsNames = {"a", "b", "c"};

    @Override
    public void run() {
        Locale.setDefault(Locale.forLanguageTag("en-US"));

        double[] coefficients = getCoefficientsFromInput();
        double[] roots = findSquareRoots(coefficients);

        printRoots(roots);
    }

    /**
     * Prints found roots to the console.
     *
     * @param roots found roots
     */
    private void printRoots(double[] roots) {
        switch (roots.length) {
            case 1:
                print(String.format(ONE_ROOT_TEMPLATE, roots[0]));
                break;
            case 2:
                print(String.format(TWO_ROOTS_TEMPLATE, roots[0], roots[1]));
                break;
            default:
                print(ZERO_ROOT_TEMPLATE);
        }
    }

    /**
     * Requests coefficients from a user input
     *
     * @return coefficients from the user input as an array of doubles
     */
    private double[] getCoefficientsFromInput() {
        double[] coefficients = new double[NUM_OF_COEFFICIENTS];
        int i = 0;
        while (i < NUM_OF_COEFFICIENTS) {
            print(String.format(INPUT_DATA_TEMPLATE, coefficientsNames[i]));

            try {
                double inputValue = readDouble();

                if (Double.isNaN(inputValue) || Double.isInfinite(inputValue)) {
                    continue;
                }

                coefficients[i] = inputValue;
                i++;
            } catch (Exception ignored) {
                readLine();
            }
        }

        return coefficients;
    }

    /**
     * Finds square roots of an equation based on coefficients and discriminant.
     *
     * @param coefficients user-input coefficients collected as an array of doubles
     * @return The array containing roots. If no roots found it returns an empty array
     */
    private double[] findSquareRoots(double[] coefficients) {
        double a = coefficients[0];

        if (a == 0) {
            throw new IllegalArgumentException("Leading coefficient (a) can't be zero");
        }

        double b = coefficients[1];
        double c = coefficients[2];
        double discriminant = b * b - 4 * a * c;

        if (discriminant > 0) {
            double sqrtD = Math.sqrt(discriminant);
            double twoA = 2 * a;

            return new double[]{(-b + sqrtD) / twoA + 0.0, (-b - sqrtD) / twoA + 0.0};
        } else if (discriminant == 0) {
            return new double[]{-b / 2 * a + 0.0};
        } else {
            return new double[0];
        }
    }
}