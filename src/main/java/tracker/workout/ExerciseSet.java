package tracker.workout;

import java.io.Serializable;

public class ExerciseSet implements Serializable {
    private final Exercise exercise;
    private final int reps;
    private final int sets;
    private final double weight;
    private final int duration;

    public ExerciseSet(Exercise exercise, int reps, int sets, double weight, int duration) {
        this.exercise = exercise;
        this.reps = reps;
        this.sets = sets;
        this.weight = weight;
        this.duration = duration;
    }

    public double calculateBurnedCalories(double userWeight) {
        return (5 * 3.5 * userWeight * ((double) duration /60))/200;
    }
    public int calculateTrainingVolume() {return (int) weight * reps * sets;}
    public int getDuration() {
        return duration;
    }
    public Exercise getExercise() {
        return exercise;
    }

    @Override
    public String toString() {
        return exercise + " | " + reps + "x" + sets + " | " + weight + " kg";
    }
}
