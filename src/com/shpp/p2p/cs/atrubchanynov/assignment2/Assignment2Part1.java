package com.shpp.p2p.cs.atrubchanynov.assignment2;

import com.shpp.cs.a.console.TextProgram;

/**
 * Contains methods to find square roots in a square equation based on the input values
 */
public class Assignment2Part1 extends TextProgram {
    private static final int NUM_OF_COEFFICIENTS = 3;
    private static final String INPUT_DATA_TEMPLATE = "Please enter %s: ";
    private static final String TWO_ROOTS_TEMPLATE = "There are two roots: %.1f and %.1f";
    private static final String ONE_ROOT_TEMPLATE = "There is one root: %.1f";
    private static final String ZERO_ROOT_TEMPLATE = "There are no real roots";

    private static final String[] coefficientsNames = {"a", "b", "c"};

    @Override
    public void run() {
        double[] coefficients = getCoefficientsFromInput();
        double[] roots = findSquareRoots(coefficients);

        printRoots(roots);
    }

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

    private double[] getCoefficientsFromInput() {
        double[] coefficients = new double[NUM_OF_COEFFICIENTS];
        int i = 0;
        while (i < NUM_OF_COEFFICIENTS) {
            print(String.format(INPUT_DATA_TEMPLATE, coefficientsNames[i]));
            coefficients[i] = readDouble();
            i++;
        }

        return coefficients;
    }

    /**
     * Finds square roots of an equation based on coefficients and discriminant.
     *
     * @param coefficients user-input coefficients collected as an array of doubles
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
            return calcRoots(discriminant, a, b);
        } else if (discriminant == 0) {
            return new double[]{calcRoots(discriminant, a, b)[0]};
        } else {
            return new double[0];
        }
    }

    /**
     * Calculates the roots
     * Adding 0.0 to the first root to avoid -0.0 case in the result
     *
     * @param discriminant discriminant
     * @param a            first coefficient
     * @param b            second coefficient
     * @return the result of applied formula as a double
     */
    private double[] calcRoots(double discriminant, double a, double b) {
        double sqrtD = Math.sqrt(discriminant);
        double twoA = 2 * a;

        return new double[]{(-b + sqrtD) / twoA + 0.0, (-b - sqrtD) / twoA};
    }
}