package tracker.workout;

import java.util.Objects;

public class Exercise {
    private String name;
    private String muscleGroup;
    private int personalBest;

    public Exercise(String name, String muscleGroup) {
        this.name = name;
        this.muscleGroup = muscleGroup;
    }

    public String getName() {
        return name;
    }
    public String getMuscleGroup() {
        return muscleGroup;
    }
    void setPersonalBest(int newPersonalBest) {
        this.personalBest = newPersonalBest;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Exercise exercise = (Exercise) o;
        return Objects.equals(name, exercise.name) && Objects.equals(muscleGroup, exercise.muscleGroup);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, muscleGroup);
    }

    @Override
    public String toString() {
        return name + " (" + muscleGroup + "), personalBest: " + personalBest;
    }
}
