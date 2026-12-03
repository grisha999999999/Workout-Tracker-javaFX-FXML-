package tracker.service;

import tracker.workout.Exercise;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class User {
    protected String name;
    protected String note;
    protected double weight;
    protected final TreeMap<Exercise, Integer> personalBests = new TreeMap<>(Comparator.comparing(Exercise::name));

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
    public Map<Exercise, Integer> getPersonalBests() {
        return Collections.unmodifiableMap(personalBests);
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
