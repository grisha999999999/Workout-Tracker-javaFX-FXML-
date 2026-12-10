package tracker.controllers.trainingControllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import tracker.workout.ExerciseSet;
import tracker.workout.Workout;

public class TrainingStructureController {
    private Workout workout;

    public void setWorkout(Workout workout) {
        this.workout = workout;
        addItems();
    }
    @FXML
    private VBox container;

    @FXML
    void closeMenu() {
        Stage stage = (Stage) container.getScene().getWindow();
        stage.close();
    }

    private void addItems() {
        for (ExerciseSet exerciseSet : workout.getTraining()) {
            Label item = new Label(exerciseSet.toString());
            item.setMaxWidth(Double.MAX_VALUE);
            item.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
            container.getChildren().add(item);
        }
    }
}
