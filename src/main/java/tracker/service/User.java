package tracker.service;

import tracker.exceptions.InputException;
import tracker.workout.Exercise;
import tracker.workout.Workout;

import java.io.Serializable;
import java.util.*;

public class User implements Serializable {
    private String name;
    private String note;
    private double weight;
    private double firstWeight;
    private final Set<Exercise> exerciseSet = new TreeSet<>();
    private final List<Workout> trainings = new ArrayList<>();

    public User(String name, double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }
    public String getNote() {
        return note;
    }
    public double getWeight() {
        return weight;
    }
    public Set<Exercise> getExerciseList() {
        return new LinkedHashSet<>(exerciseSet);
    }
    public List<Workout> getTrainings() {return new ArrayList<>(trainings);}
    public double getWeightChange() {return weight - firstWeight;}

    void addExerciseToSet(Exercise exercise) {
        if (exerciseSet.contains(exercise)) {
            throw new InputException("This exercise has already been added");
        }
        exerciseSet.add(exercise);
    }
    void removeExercise(Exercise exercise) {
        exerciseSet.remove(exercise);
    }
    void setName(String name) {
        this.name = name;
    }
    void setNote(String note) {
        this.note = note;
    }
    void setWeight(double weight) {
        this.weight = weight;
    }
    void setFirstWeight(double weight) {this.firstWeight = weight;}
    void addTraining(Workout workout) {trainings.add(workout);}
}
