package tracker.controllers.trainingControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import tracker.controllers.profileControllers.ProfileController;
import tracker.exceptions.InputException;
import tracker.service.TrackerService;
import tracker.workout.Exercise;
import tracker.workout.ExerciseSet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FinishCreateTrainingController {
    private TrackerService service;
    private List<Exercise> exerciseList;
    private List<ExerciseSet> exerciseSetList;
    private int numberOfExercises;
    private int completedExercises;

    @FXML
    private TextField inputSets;

    @FXML
    private Text warningText;

    @FXML
    private Text completedText;

    @FXML
    private Text currentExerciseText;

    @FXML
    private Button finishButton;

    @FXML
    private TextField inputDuration;

    @FXML
    private TextField inputReps;

    @FXML
    private TextField inputWeight;

    @FXML
    void finishTraining() {
        if (exerciseList.isEmpty()) {
            service.createTraining(exerciseSetList);
            ((Stage) finishButton.getScene().getWindow()).close();
        } else {
            try {
                ExerciseSet exerciseSet = service.createExerciseSet(
                        exerciseList.getFirst(),
                        inputReps.getText().trim(),
                        inputSets.getText().trim(),
                        inputWeight.getText().trim(),
                        inputDuration.getText().trim()
                );

                exerciseSetList.add(exerciseSet);
                exerciseList.removeFirst();


                if (exerciseList.isEmpty()) {
                    finishButton.setText("Finish");
                    clearScreen();
                }

                completedExercises++;
                clearFields();
                updateText();

            } catch (InputException e) {
                warningText.setVisible(true);
                warningText.setText(e.getMessage());
            }
        }
    }

    private void updateText() {
        completedText.setText("CompletedExercise: " + completedExercises + " / " + numberOfExercises);
        if (!exerciseList.isEmpty()) {
            currentExerciseText.setText("Current exercise: " + exerciseList.getFirst());
        }
    }

    private void clearScreen() {
        inputDuration.setVisible(false);
        inputSets.setVisible(false);
        inputReps.setVisible(false);
        inputWeight.setVisible(false);
    }

    private void clearFields() {
        inputWeight.clear();
        inputSets.clear();
        inputReps.clear();
        inputDuration.clear();
    }

    @FXML
    void openPreviousMenu(ActionEvent event) {
        openPreviousPage(event);
    }

    public void setService(TrackerService service) {
        this.service = service;
    }
    public void setExerciseList(List<Exercise> exerciseList) {
        this.exerciseList = exerciseList;
        exerciseSetList = new ArrayList<>();
        numberOfExercises = exerciseList.size();
        completedExercises = 0;
        updateText();
    }

    private void openPreviousPage(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/popups/trainingPage/newTrainingMenu.fxml"));
            Parent nextPage = loader.load();

            CreateTrainingController controller = loader.getController();
            controller.setService(this.service);

            Scene currentScene = ((Node) event.getSource()).getScene();

            currentScene.setRoot(nextPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
