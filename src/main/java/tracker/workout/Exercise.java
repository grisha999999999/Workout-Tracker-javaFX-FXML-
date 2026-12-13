package tracker.workout;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Exercise {
    private final String name;
    private final String muscleGroup;
    private int personalBest;
    private int firstBest = 0;

    public Exercise(String name, String muscleGroup) {
        this.name = name;
        this.muscleGroup = muscleGroup;
    }

    public String getName() {
        return name;
    }
    public int getDiffBest() {return personalBest - firstBest;}
    public int getPersonalBest() {return personalBest;}
    public void setPersonalBest(int newBest) {
        if (personalBest == 0) {
            firstBest =  newBest;
        }
        this.personalBest = newBest;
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
        return name + " (" + muscleGroup + "), PB: " + personalBest;
    }
}
