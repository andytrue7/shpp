package com.shpp.p2p.cs.atrubchanynov.assignment3;

import com.shpp.cs.a.console.TextProgram;

import java.util.InputMismatchException;

/**
 * Contains constants and methods to track the recommended training effort and print the summary
 */
public class Assignment3Part1 extends TextProgram {

    /**
     * The question to answer during the poll
     */
    private static final String MINUTES_PROMPT_TEMPLATE = "How many minutes did you do on day %d? ";

    /**
     * The title of the message about the training result for the cardio health
     */
    private static final String CARDIO_TITLE = "Cardiovascular health:";

    /**
     * The text which is used as a part of the message about the training result
     */
    private static final String CARDIO_PURPOSE_TEXT = "for cardiovascular health.";

    /**
     * The title of the message about the training result for the blood pressure health
     */
    private static final String BLOOD_PRESSURE_TITLE = "Blood pressure:";

    /**
     * The text which is used as a part of the message about the training result
     */
    private static final String BLOOD_PRESSURE_PURPOSE_TEXT = "to keep a low blood pressure.";

    /**
     * The template for the congratulation message
     */
    private static final String SUCCESSFUL_TRAINING_RESULT_TEMPLATE = " Great job! You've done enough exercise %s";

    /**
     * The template for the recommendations message
     */
    private static final String NOT_ENOUGH_DAYS_TEMPLATE = " You needed to train hard for at least %d more day(s) a week!";

    /**
     * The recommended number of days to train for the good cardio health
     */
    private static final int CARDIO_MIN_DAYS = 5;

    /**
     * The recommended number of minutes to train for the good cardio health
     */
    private static final int CARDIO_MIN_MINUTES = 30;

    /**
     * The recommended number of days to train for the healthy blood pressure
     */
    private static final int BLOOD_PRESSURE_MIN_DAYS = 3;

    /**
     * The recommended number of minutes to train for the healthy blood pressure
     */
    private static final int BLOOD_PRESSURE_MIN_MINUTES = 40;

    /**
     * Message shown when the entered number of minutes is invalid
     */
    private static final String INVALID_INPUT_ERROR_MESSAGE = "Invalid input! Try again.";

    /**
     * Used for the input validation purpose as a max value for the minutes to track
     */
    private static final int MINUTES_IN_DAY = 24 * 60;

    /**
     * The number of times to poll a user. Reflects the number of days
     */
    private static final int NUMBER_OF_DAYS_TO_POLL = 7;

    /**
     * The health goals a user needs to achieve
     */
    private static final HealthGoal[] HEALTH_GOALS = {
            new HealthGoal(
                    CARDIO_TITLE,
                    CARDIO_PURPOSE_TEXT,
                    CARDIO_MIN_MINUTES,
                    CARDIO_MIN_DAYS
            ),
            new HealthGoal(
                    BLOOD_PRESSURE_TITLE,
                    BLOOD_PRESSURE_PURPOSE_TEXT,
                    BLOOD_PRESSURE_MIN_MINUTES,
                    BLOOD_PRESSURE_MIN_DAYS
            )
    };

    @Override
    public void run() {
        double[] weeklyMinutes = readWeeklyMinutes();

        for (HealthGoal goal : HEALTH_GOALS) {
            int missingDays = goal.minDays() - countDaysWithAtLeast(weeklyMinutes, goal.minMinutes());
            printGoalResult(goal.title(), goal.purpose(), missingDays);
        }
    }

    /**
     * Polls a user about training time they spent during a week
     *
     * @return an array of the number of minutes
     */
    private double[] readWeeklyMinutes() {
        double[] weeklyMinutes = new double[NUMBER_OF_DAYS_TO_POLL];

        for (int day = 0; day < weeklyMinutes.length; day++) {
            weeklyMinutes[day] = readMinutes(day + 1);
        }

        return weeklyMinutes;
    }

    /**
     * Reads number of minutes a user trained for the certain day.
     * It loops until the input is valid.
     *
     * @param dayNumber The number of day of the week
     * @return minutes a user trained
     */
    private double readMinutes(int dayNumber) {
        while (true) {
            try {
                double minutes = readInt(MINUTES_PROMPT_TEMPLATE.formatted(dayNumber));

                if (minutes >= 0 && minutes <= MINUTES_IN_DAY) {
                    return minutes;
                }

                println(INVALID_INPUT_ERROR_MESSAGE);
            } catch (InputMismatchException _) {
                println(INVALID_INPUT_ERROR_MESSAGE);
                readLine();
            }
        }
    }

    /**
     * Counts the days a user trained at least the recommended number of minutes
     *
     * @param weeklyMinutes an array of minutes a user trained during the week
     * @param minMinutes    the recommended number of minutes to train
     * @return the number of days a user trained at least the recommended number of minutes
     */
    private int countDaysWithAtLeast(double[] weeklyMinutes, double minMinutes) {
        int count = 0;
        for (double minutes : weeklyMinutes) {
            if (minutes >= minMinutes) {
                count++;
            }
        }

        return count;
    }

    /**
     * Prints the congratulation message and the recommendations whether a user reached the goal
     *
     * @param title       the name of the health goal
     * @param purpose     the area of health a user trained for
     * @param missingDays the number of days a user needed to train to achieve the goal
     */
    private void printGoalResult(String title, String purpose, int missingDays) {
        String message = missingDays <= 0 ?
                SUCCESSFUL_TRAINING_RESULT_TEMPLATE.formatted(purpose) :
                NOT_ENOUGH_DAYS_TEMPLATE.formatted(missingDays);
        println(title);
        println(message);
    }

    /**
     * Recommended weekly training effort for one area of health
     *
     * @param title      the name of the health goal
     * @param purpose    the area of health a user trained for
     * @param minMinutes the recommended number of minutes to train
     * @param minDays    the recommended number of days to train
     */
    private record HealthGoal(
            String title,
            String purpose,
            int minMinutes,
            int minDays
    ) {
    }
}
