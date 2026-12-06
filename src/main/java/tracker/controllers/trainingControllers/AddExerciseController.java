package tracker.controllers.trainingControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import tracker.controllers.interfaces.ServiceAware;
import tracker.exceptions.InputException;
import tracker.service.TrackerService;

public class AddExerciseController implements ServiceAware {
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
    }

    @FXML
    private TextField inputMuscleGroup;

    @FXML
    private TextField inputName;

    @FXML
    private Text warningText;

    @FXML
    void closeMenu(ActionEvent event) {
        closeScene();
    }

    @FXML
    void confirmCreate(ActionEvent event) {
        try {
            service.addExercise(inputName.getText().trim(), inputMuscleGroup.getText().trim());
            closeScene();
        } catch (InputException e) {
            warningText.setVisible(true);
            warningText.setText(e.getMessage());
        }
    }

    private void closeScene() {
        Stage stage = (Stage) warningText.getScene().getWindow();
        stage.close();
    }

}
