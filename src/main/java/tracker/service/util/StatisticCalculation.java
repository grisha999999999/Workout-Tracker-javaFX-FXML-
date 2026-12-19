package tracker.service.util;

import tracker.service.User;
import tracker.workout.Exercise;
import tracker.workout.ExerciseSet;
import tracker.workout.Workout;

import java.util.List;

public class StatisticCalculation {

    public double calculateAllBurnedCalories(User user) {
        return user.getTrainings().stream().mapToDouble(Workout::getCaloriesBurnedInTraining).sum();
    }

    public int calculateTotalTime(User user) {
        return (user.getTrainings().stream().mapToInt(Workout::getDuration).sum()) / 60;
    }

    public int calculateTotalWeight(User user) {
        List<Workout> trainings = user.getTrainings();
        int result = 0;
        for (Workout training : trainings) {
             result += training.getTraining().stream().
                     mapToInt(ExerciseSet::calculateTrainingVolume).sum();
        }
        return result / 1000;
    }

    public double calculateTotalImprovementBest(User user) {
        return user.getExerciseList().stream().mapToDouble(Exercise::getDiffBest).average().orElse(0);
    }
}
