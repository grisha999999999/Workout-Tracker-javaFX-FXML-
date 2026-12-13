package tracker.controllers.trainingControllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import tracker.exceptions.InputException;
import tracker.service.TrackerService;
import tracker.workout.Exercise;

public class NewBestController {
    private Exercise currentExercise;
    private TrackerService service;

    void setData(Exercise exercise, TrackerService service) {
        this.currentExercise = exercise;
        exerciseNameText.setText(exercise.toString());
        this.service = service;
    }
    @FXML
    private TextField InputNewBest;

    @FXML
    private Text exerciseNameText;

    @FXML
    private Text warningText;

    @FXML
    void closeMenu() {
        close();
    }

    @FXML
    void confirmAction() {
        try {
            service.updateExerciseBest(InputNewBest.getText().trim(), currentExercise);
            closeMenu();
        } catch (InputException e) {
            warningText.setText(e.getMessage());
            warningText.setVisible(true);
        }
    }

    private void close() {
        Stage stage = (Stage) warningText.getScene().getWindow();
        stage.close();
    }

}
