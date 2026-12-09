package tracker.controllers.trainingControllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import tracker.controllers.interfaces.ServiceAware;
import tracker.service.TrackerService;
import tracker.workout.Exercise;

import java.util.Set;

public class ExerciseListController implements ServiceAware {
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
        addItems();
    }

    @FXML
    private VBox container;

    @FXML
    void closeMenu() {
        closePage();
    }


    private void addItems() {
        container.getChildren().clear();
        Set<Exercise> exercises = service.getUser().getExerciseList();
        int i = 1;
        for (Exercise exercise : exercises) {
            Label item = new Label(i++ + ". " + exercise);
            item.setMaxWidth(Double.MAX_VALUE);
            item.setStyle("-fx-cursor: hand; -fx-font-size: 16px; -fx-font-weight: bold;");
            item.setOnMouseClicked(_ -> {
                container.getChildren().remove(item);
                service.removeExercise(exercise);
                addItems();
            });
            container.getChildren().add(item);
        }
    }

    private void closePage() {
        Stage stage = (Stage) container.getScene().getWindow();
        stage.close();
    }
}
