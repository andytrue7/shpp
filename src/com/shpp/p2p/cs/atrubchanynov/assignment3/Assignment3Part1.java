package com.shpp.p2p.cs.atrubchanynov.assignment3;

import com.shpp.cs.a.console.TextProgram;

/**
 * Contains constans and methods to track the recommended training effort and print the summary
 */
public class Assignment3Part1 extends TextProgram {

    /**
     * The question to answer during the poll
     */
    private static final String PROMPT_TEMPLATE = "How many minutes did you do on day %d? ";

    /**
     * The title of the message about the training result for the cardio health
     */
    private static final String CARDIO_TRAINING_TITLE = "Cardiovascular health:";

    /**
     * The text which is used as a part of the message template to show as a training summary
     */
    private static final String CARDIO_TRAINING_TEXT = "for cardiovascular health.";

    /**
     * The title of the message about the training result for the blood pressure health
     */
    private static final String BLOOD_PRESSURE_TRAINING_TITLE = "Blood pressure:";

    /**
     * The text which is used as a part of the message template to show as a training summary
     */
    private static final String BLOOD_PRESSURE_TRAINING_TEXT = "to keep a low blood pressure.";

    /**
     * The template for the congratulation message to show
     */
    private static final String SUCCESSFUL_TRAINING_RESULT_TEMPLATE = " Great job! You've done enough exercise %s";

    /**
     * The template for the message to show the recommendations to achieve needed results
     */
    private static final String FAILED_TRAINING_RESULT_TEMPLATE = " You needed to train hard for at least %d more day(s) a week!";

    /**
     * The recommended time in days to train for the good cardio health
     */
    private static final int CARDIO_TRAINING_DAYS_THRESHOLD = 5;

    /**
     * The recommended time in minutes to train for the good cardio health
     */
    private static final double CARDIO_TRAINING_MINUTES_TRESHOLD = 30;

    /**
     * The recommended time in days to train for the healthy blood pressure
     */
    private static final int BLOOD_PRESSURE_TRAINING_DAYS_THRESHOLD = 3;

    /**
     * The recommended time in minutes to train for the healthy blood pressure
     */
    private static final double BLOOD_PRESSURE_TRAINING_MINUTES_TRESHOLD = 40;

    /**
     * Used for the input validation purpose to show the invalid input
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

    @Override
    public void run() {
        TrainingResult result = getTrainingResult();

        TrainingSummary[] trainingSummaries = {
                new TrainingSummary(
                        result.cardioDays,
                        CARDIO_TRAINING_DAYS_THRESHOLD,
                        CARDIO_TRAINING_TITLE,
                        String.format(SUCCESSFUL_TRAINING_RESULT_TEMPLATE, CARDIO_TRAINING_TEXT),
                        String.format(FAILED_TRAINING_RESULT_TEMPLATE, CARDIO_TRAINING_DAYS_THRESHOLD - result.cardioDays)
                ),
                new TrainingSummary(
                        result.bloodPressureDays,
                        BLOOD_PRESSURE_TRAINING_DAYS_THRESHOLD,
                        BLOOD_PRESSURE_TRAINING_TITLE,
                        String.format(SUCCESSFUL_TRAINING_RESULT_TEMPLATE, BLOOD_PRESSURE_TRAINING_TEXT),
                        String.format(FAILED_TRAINING_RESULT_TEMPLATE, BLOOD_PRESSURE_TRAINING_DAYS_THRESHOLD - result.bloodPressureDays)
                )
        };

        printSummary(trainingSummaries);
    }

    /**
     * Contains logic for polling a user about training time they spent during a period of time
     * and tracks number of days which a user managed to reach a recommended treshold
     *
     * @return a record with the number of days over threshold for a specific area of health
     */
    private TrainingResult getTrainingResult() {
        int dayNumber = 1;
        int cardioDays = 0;
        int bloodPressureDays = 0;

        while (dayNumber <= NUMBER_OF_DAYS_TO_POLL) {
            print(String.format(PROMPT_TEMPLATE, dayNumber));

            try {
                double trainingMinutes = readDouble();

                if (!isInputValid(trainingMinutes)) {
                    println(INVALID_INPUT_ERROR_MESSAGE);
                    continue;
                }

                if (trainingMinutes >= CARDIO_TRAINING_MINUTES_TRESHOLD) {
                    cardioDays++;
                }

                if (trainingMinutes >= BLOOD_PRESSURE_TRAINING_MINUTES_TRESHOLD) {
                    bloodPressureDays++;
                }

                dayNumber++;
            } catch (Exception ignored) {
                println(INVALID_INPUT_ERROR_MESSAGE);
                readLine();
            }
        }

        return new TrainingResult(cardioDays, bloodPressureDays);
    }

    /**
     * Collects the trainings days over a treshold
     *
     * @param cardioDays        number of days reached a cardio treshold
     * @param bloodPressureDays number of days reached a blood pressure treshold
     */
    private record TrainingResult(int cardioDays, int bloodPressureDays) {
    }

    /**
     * Collects the summary to print to the console
     *
     * @param trainingDays                number of days a user trained over a needed training treshold
     * @param trainingDaysTreshold        number of days which is recommended to train to stay healthy
     * @param title                       name of activity a user reached success or fail
     * @param successfulResultDescription text to show in case of the success training result for the specific activity
     * @param failedResultDescription     text to show in case of the fail result
     */
    private record TrainingSummary(
            int trainingDays,
            int trainingDaysTreshold,
            String title,
            String successfulResultDescription,
            String failedResultDescription
    ) {
    }

    /**
     * Prints training results summary
     *
     * @param trainings a collection of activites a user reached results
     */
    private void printSummary(TrainingSummary[] trainings) {
        for (TrainingSummary training : trainings) {
            printSummarySection(
                    training.trainingDays,
                    training.trainingDaysTreshold,
                    training.title,
                    training.successfulResultDescription,
                    training.failedResultDescription
            );
        }
    }

    /**
     * Prints training summary section to the console
     *
     * @param trainingDays                 number of days a user trained over a needed training treshold
     * @param trainingDaysTreshold         number of days which is recommended to train to stay healthy
     * @param trainingTitle                name of activity a user reached success or fail
     * @param successfulTrainingResultText text to show in case of the success training result for the specific activity
     * @param failedTrainingResultText     text to show in case of the fail result
     */
    private void printSummarySection(
            int trainingDays,
            int trainingDaysTreshold,
            String trainingTitle,
            String successfulTrainingResultText,
            String failedTrainingResultText
    ) {
        println(trainingTitle);

        if (trainingDays >= trainingDaysTreshold) {
            println(successfulTrainingResultText);
        } else {
            println(failedTrainingResultText);
        }
    }

    /**
     * Validates input from a user
     *
     * @param input data to validate
     * @return true if input is valid otherwise returns false
     */
    private boolean isInputValid(double input) {
        if (Double.isNaN(input) || Double.isInfinite(input)) {
            return false;
        }

        return !(input < 0) && !(input >= MINUTES_IN_DAY);
    }
}
