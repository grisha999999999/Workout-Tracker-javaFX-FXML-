package tracker.workout;

public class ExerciseSet {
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

    public String getExerciseName() {
        return exercise.getName();
    }
    public String geExerciseMuscleGroup() {return exercise.getMuscleGroup();}
    public int getSets() {
        return sets;
    }

    public int getReps() {
        return reps;
    }

    protected double calculateBurnedCalories() {
        return 3 * 3.5 * weight * duration/200;
    }
}
