package tracker.service;

import tracker.exceptions.InputException;
import tracker.repository.Repository;
import tracker.workout.Exercise;
import tracker.workout.Workout;

import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class User {
    private String name;
    private String note;
    private double weight;
    private final Set<Exercise> exerciseSet = new TreeSet<>(Comparator.comparing(Exercise::getName));
    private Repository<Workout> training;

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
        return Collections.unmodifiableSet(exerciseSet);
    }

    void addExerciseToSet(Exercise exercise) {
        if (exerciseSet.contains(exercise)) {
            throw new InputException("This exercise has already been added");
        }
        exerciseSet.add(exercise);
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
}
