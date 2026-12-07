package tracker.service;

import tracker.exceptions.InputException;
import tracker.workout.Exercise;

public class TrackerService {
    private User user;

    public User getUser() {return user;}

    public void changeName(String name) {
        user.setName(name);
    }
    public void changeWeight(double weight) {
        user.setWeight(weight);
    }

    public void createUser(String name, String weight) {
        if (name.isBlank()) {
            throw new InputException("The name must not be empty");
        }
        if (weight.isBlank()) {
            throw new InputException("Weight must not be empty");
        }

        double parsedWeight;
        try {
            String rawWeight = weight.replace(",", ".");
            parsedWeight = Double.parseDouble(rawWeight);
        } catch (NumberFormatException e) {
            throw new InputException("weight must be a number");
        }

        if (parsedWeight < 0 || parsedWeight > 250) {
            throw new InputException("Enter the correct weight");
        }

        this.user = new User(name, parsedWeight);
    }

    public void updateProfileName(String newName) {
        if (newName.isBlank()) {
            throw new InputException("The name must not be empty");
        }
        user.setName(newName);
    }

    public void updateProfileWeight(String newWeight) {
        if (newWeight.isBlank()) {
            throw new InputException("Weight must not be empty");
        }
        try {
            String rawNewWeight = newWeight.replace(",", ".");
            double parsedWeight = Double.parseDouble(rawNewWeight);
            if (parsedWeight < 0 || parsedWeight > 300) {
                throw new InputException("Enter the correct weight");
            }
            user.setWeight(parsedWeight);
        } catch (NumberFormatException e) {
            throw new InputException("Weight must be a number");
        }

    }

    public void updateUserNotes(String newValue) {
        user.setNote(newValue);
    }

    public void addExercise(String name, String muscleGroup) {
        if (name.isBlank()) {
            throw new InputException("The exercise name must not be empty");
        }
        if (muscleGroup.isBlank()) {
            throw new InputException("The exercise muscle group must not be empty");
        }
        user.addExerciseToSet(new Exercise(name, muscleGroup));
    }

    public void removeExercise(Exercise exercise) {
        user.removeExercise(exercise);
    }
}
