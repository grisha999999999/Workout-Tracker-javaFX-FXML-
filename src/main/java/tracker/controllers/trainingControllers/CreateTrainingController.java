package tracker.controllers.trainingControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import tracker.controllers.interfaces.ServiceAware;
import tracker.service.TrackerService;
import tracker.workout.Exercise;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class CreateTrainingController implements ServiceAware {
    private TrackerService service;
    private final List<Exercise> exercises = new ArrayList<>();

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

    @FXML
    void showNextPage(ActionEvent event) {
        fillExercises();
        if (exercises.isEmpty()) {
            showAlert();
        } else {
            openNextPage(event);
        }
    }

    private void addItems() {
        container.getChildren().clear();
        Set<Exercise> exercises = service.getUser().getExerciseList();
        int i = 1;
        for (Exercise exercise : exercises) {
            Label item = new Label(i++ + ". " + exercise);
            item.setMaxWidth(Double.MAX_VALUE);
            item.setStyle("-fx-cursor: hand; -fx-font-size: 16px; -fx-font-weight: bold;");

            CheckBox checkExercise = new CheckBox();
            checkExercise.setUserData(exercise);
            checkExercise.getStyleClass().add("/style.css");

            HBox row = new HBox(10, checkExercise, item);
            row.setAlignment(Pos.CENTER_LEFT);
            container.getChildren().add(row);
        }
    }

    void fillExercises() {
        exercises.clear();
        for (Node node : container.getChildren()) {
            if (node instanceof HBox row) {
                CheckBox cb = (CheckBox) row.getChildren().getFirst();
                if (cb.isSelected()) {
                    exercises.add((Exercise) cb.getUserData());
                }
            }
        }
    }

    private void openNextPage(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/popups/trainingPage/finishCreateTrainingMenu.fxml"));
            Parent nextPage = loader.load();

            FinishCreateTrainingController controller = loader.getController();
            controller.setService(this.service);
            controller.setExerciseList(exercises);

            Scene currentScene = ((Node) event.getSource()).getScene();

            currentScene.setRoot(nextPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showAlert() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText("No added exercises to training");

        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/style.css")).toExternalForm());
        alert.showAndWait();
    }

    private void closePage() {
        Stage stage = (Stage) container.getScene().getWindow();
        stage.close();
    }
}
