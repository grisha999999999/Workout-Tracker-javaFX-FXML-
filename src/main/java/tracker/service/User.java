package tracker.service;
import tracker.workout.Exercise;

import java.util.Comparator;
import java.util.TreeMap;

public class User {
    private String name;
    private String note;
    private double weight;
    private final TreeMap<Exercise, Integer> personalBests = new TreeMap<>(Comparator.comparing(Exercise::name));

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
    public TreeMap<Exercise, Integer> getPersonalBests() {
        return new TreeMap<>(personalBests);
    }
    public void addPersonalBest(Exercise exercise, int newBest) {
    }

    public void createNode() {}


}
