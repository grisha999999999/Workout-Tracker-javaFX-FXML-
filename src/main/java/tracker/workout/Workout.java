package tracker.workout;

import tracker.repository.Repository;

public class Workout {
    private String name;
    private int duration;
    private int caloriesBurnedInTraining;
    private int number;
    private Repository<ExerciseSet> box;

    private static int count = 0;

    public Workout(String name) {
        number = ++count;
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public int getDuration() {
        return duration;
    }
    public int getCaloriesBurnedInTraining() {
        return caloriesBurnedInTraining;
    }
    public int getNumber() {
        return number;
    }

}
