package tracker.service;

import tracker.exceptions.InputException;
import tracker.service.util.ObjectManager;
import tracker.service.util.LineChecker;
import tracker.service.util.NumberParser;
import tracker.service.util.StatisticCalculation;
import tracker.workout.Exercise;
import tracker.workout.ExerciseSet;
import tracker.workout.Workout;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class TrackerService {
    private User user;

    private final NumberParser parser = new NumberParser();
    private final StatisticCalculation calculator = new StatisticCalculation();
    private final LineChecker checker = new LineChecker();

    private final ObjectManager objectManager = new ObjectManager();
    private final ScheduledExecutorService saveExecutor = Executors.newSingleThreadScheduledExecutor();
    private final Object lock = new Object();

    public TrackerService() {
        if (Files.exists(Path.of("user.dat"))) {
            try {
                this.user = objectManager.loadUser();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        startAutoSave();
    }

    public User getUser() {return user;}

    public void createUser(String name, String weight) {
        try {
            checker.checkLines(name, weight);
             double parsedWeight = parser.parseToDouble(weight);

            if (parsedWeight < 0 || parsedWeight > 250) {
                throw new InputException("Enter the correct weight");
            }

            this.user = new User(name, parsedWeight);
            user.setFirstWeight(parsedWeight);
        } catch (NumberFormatException e) {
            throw new InputException("weight must be a number");
        }
    }

    public void updateProfileName(String newName) {
        checker.checkLines(newName);
        user.setName(newName);
    }

    public void updateProfileWeight(String newWeight) {
        try {
            checker.checkLines(newWeight);
            double parsedWeight = parser.parseToDouble(newWeight);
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
        checker.checkLines(name, muscleGroup);
        user.addExerciseToSet(new Exercise(name, muscleGroup));
    }

    public void removeExercise(Exercise exercise) {
        user.removeExercise(exercise);
    }

    public void updateExerciseBest(String inputNewBest, Exercise exercise) {
        try {
            checker.checkLines(inputNewBest);
            int newBest = parser.parseToInt(inputNewBest.trim());
            if (newBest < exercise.getPersonalBest()) {
                throw new InputException("A new record cannot be lower than the old one");
            }
            exercise.setPersonalBest(newBest);
        } catch (NumberFormatException e) {
            throw new InputException(e.getMessage());
        }
    }

    public ExerciseSet createExerciseSet(Exercise exercise, String reps, String sets, String weight, String duration) {
        try {
            checker.checkLines(reps, sets, weight, duration);
            int parsedReps = parser.parseToInt(reps);
            int parseSets = parser.parseToInt(sets);
            double parseWeight = parser.parseToDouble(weight);
            int parseDuration = parser.parseToInt(duration);
            return new ExerciseSet(exercise, parsedReps, parseSets, parseWeight, parseDuration);
        } catch (NumberFormatException e) {
            throw new InputException(e.getMessage());
        }
    }

    public void createTraining(List<ExerciseSet> list) {
        double caloriesBurned = 0;
        int fullDuration = 0;
        for (ExerciseSet exerciseSet : list) {
            caloriesBurned += exerciseSet.calculateBurnedCalories(user.getWeight());
            fullDuration += exerciseSet.getDuration();
        }
        user.addTraining(new Workout("Training ", list, fullDuration, caloriesBurned));
    }

    public String getImprovementBestAverage() {
        return String.valueOf(calculator.calculateTotalImprovementBest(user));
    }

    public List<String> getTrainingDataForStatistic() {
        if (user == null || user.getTrainings() == null || user.getTrainings().isEmpty()) {
            return List.of("0", "0.00", "0", "0");
        }
        return new ArrayList<>(List.of(
                String.valueOf(calculator.calculateTotalTime(user)),
                String.valueOf(calculator.calculateAllBurnedCalories(user)),
                String.valueOf(calculator.calculateTotalWeight(user)),
                String.valueOf(user.getTrainings().size())
        ));
    }

    public void startAutoSave() {
        saveExecutor.scheduleAtFixedRate(this::saveNow, 15, 15, TimeUnit.SECONDS);
    }


    public void saveNow(){
        synchronized (lock) {
            if (user == null) return;
            objectManager.saveUser(this.user);
        }
    }

    public void shutdown() {
        saveExecutor.submit(this::saveNow);

        saveExecutor.shutdown();
        try {
            if (!saveExecutor.awaitTermination(3, TimeUnit.SECONDS)) {
                saveExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            saveExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
