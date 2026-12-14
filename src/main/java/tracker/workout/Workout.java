package tracker.workout;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Workout implements Serializable {
    private final String name;
    private final int duration;
    private final double caloriesBurnedInTraining;
    private final List<ExerciseSet> training;

    private static int count = 0;

    public Workout(String name, List<ExerciseSet> training, int duration, double caloriesBurnedInTraining) {
        this.name = name + ++count;
        this.duration = duration;
        this.caloriesBurnedInTraining = caloriesBurnedInTraining;
        this.training = training;
    }

    public String getName() {
        return name;
    }
    public List<ExerciseSet> getTraining() {return new ArrayList<>(training);}
    public int getDuration() {
        return duration;
    }
    public double getCaloriesBurnedInTraining() {
        return caloriesBurnedInTraining;
    }

    @Override
    public String toString() {
        return name + " | " + (duration / 60) + " minutes | " + caloriesBurnedInTraining + " burned";
    }
}
