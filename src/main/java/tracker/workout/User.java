package tracker.workout;

import java.util.TreeMap;

public class User {
    private String name;
    private String note;
    private double weight;
    private TreeMap<Exercise, Integer> personalBests;

    public User(String name, int weight) {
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

    public void createNode() {}

    public void addPersonalBest(Exercise exercise, int newBest) {

    }
}
