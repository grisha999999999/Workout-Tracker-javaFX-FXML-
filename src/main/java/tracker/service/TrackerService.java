package tracker.service;

import tracker.exceptions.InputException;
import tracker.workout.Exercise;
import tracker.workout.ExerciseSet;
import tracker.workout.Workout;

import java.util.ArrayList;
import java.util.List;

public class TrackerService {
    private User user;
    private final NumberParser parser = new NumberParser();
    private final StatisticCalculation calculator = new StatisticCalculation();

    public User getUser() {return user;}

    public void createUser(String name, String weight) {
        if (name.isBlank()) {
            throw new InputException("The name must not be empty");
        }
        if (weight.isBlank()) {
            throw new InputException("Weight must not be empty");
        }

        double parsedWeight;
        try {
            parsedWeight = parser.parseToDouble(weight);
        } catch (NumberFormatException e) {
            throw new InputException("weight must be a number");
        }

        if (parsedWeight < 0 || parsedWeight > 250) {
            throw new InputException("Enter the correct weight");
        }

        this.user = new User(name, parsedWeight);
        user.setFirstWeight(parsedWeight);
    }

    public void updateProfileName(String newName) {
        if (newName.isBlank()) {
            throw new InputException("The name must not be empty");
        }
        user.setName(newName);
    }

    public void updateProfileWeight(String newWeight) {
        if (newWeight.isBlank()) {
            throw new InputException("Weight must not be empty");
        }
        try {
            double parsedWeight = parser.parseToDouble(newWeight);
            if (parsedWeight < 0 || parsedWeight > 300) {
                throw new InputException("Enter the correct weight");
            }
            user.setWeight(parsedWeight);
        } catch (NumberFormatException e) {
            throw new InputException("Weight must be a number");
        }

    }

    public void updateUserNotes(String newValue) {
        user.setNote(newValue);
    }

    public void addExercise(String name, String muscleGroup) {
        if (name.isBlank()) {
            throw new InputException("The exercise name must not be empty");
        }
        if (muscleGroup.isBlank()) {
            throw new InputException("The exercise muscle group must not be empty");
        }
        user.addExerciseToSet(new Exercise(name, muscleGroup));
    }

    public void removeExercise(Exercise exercise) {
        user.removeExercise(exercise);
    }

    public ExerciseSet createExerciseSet(Exercise exercise, String reps, String sets, String weight, String duration) {
        if (reps.isBlank() || sets.isBlank() || weight.isBlank() || duration.isBlank()) {
            throw new InputException("Fill out all fields");
        }
        try {
            int parsedReps = parser.parseToInt(reps);
            int parseSets = parser.parseToInt(sets);
            double parseWeight = parser.parseToDouble(weight);
            int parseDuration = parser.parseToInt(duration);
            return new ExerciseSet(exercise, parsedReps, parseSets, parseWeight, parseDuration);
        } catch (NumberFormatException e) {
            throw new InputException(e.getMessage());
        }
    }

    public void createTraining(List<ExerciseSet> list) {
        double caloriesBurned = 0;
        int fullDuration = 0;
        for (ExerciseSet exerciseSet : list) {
            caloriesBurned += exerciseSet.calculateBurnedCalories(user.getWeight());
            fullDuration += exerciseSet.getDuration();
        }
        user.addTraining(new Workout("Training ", list, fullDuration, caloriesBurned));
    }

    public List<String> getDataForStatistic() {
        return new ArrayList<>(List.of(
                String.valueOf(calculator.calculateTotalTime(user)),
                String.valueOf(calculator.calculateAllBurnedCalories(user)),
                String.valueOf(calculator.calculateTotalWeight(user)),
                String.valueOf(user.getTrainings().getFirst().getCount())
        ));
    }

}
