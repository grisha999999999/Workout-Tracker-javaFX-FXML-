package tracker.controllers.trainingControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import tracker.controllers.interfaces.ServiceAware;
import tracker.service.TrackerService;
import tracker.workout.Workout;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class TrainingController implements ServiceAware {
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
        updateData();
    }

    @FXML
    private VBox container;

    @FXML
    private Text helloText;

    @FXML
    void showAddExerciseMenu(ActionEvent event) {
        if (service != null && service.getUser() != null) {
            openPopupMenu("/FXML/popups/trainingpage/createExerciseMenu.fxml", "Add exercise", event);
        } else {
            showAlert("Please, create profile");
        }
    }

    @FXML
    void showExerciseList(ActionEvent event) {
        if (service == null || service.getUser() == null) {
            showAlert("Please, create profile");
        } else if (service.getUser().getExerciseList() == null || service.getUser().getExerciseList().isEmpty()) {
            showAlert("No added exercises");
        } else {
            openPopupMenu("/FXML/popups/trainingpage/checkExerciseMenu.fxml", "Exercise list", event);
        }
    }

    @FXML
    void showNewTrainingMenu(ActionEvent event) {
        if (service == null || service.getUser() == null) {
            showAlert("Please, create profile");
        } else if (service.getUser().getExerciseList() == null || service.getUser().getExerciseList().isEmpty()) {
            showAlert("No added exercises");
        } else {
            openPopupMenu("/FXML/popups/trainingpage/newTrainingMenu.fxml", "Exercise list", event);
        }
    }

    @FXML
    void initialize() {

    }

     private void updateData() {
        if (service.getUser() == null || service == null) {
            return;
        }
        helloText.setText("Hello! " + service.getUser().getName());
        addItems();
    }

    private void addItems() {
        container.getChildren().clear();
        List<Workout> trainings = service.getUser().getTrainings();
        for (Workout training : trainings) {
            Label item = new Label(training.toString());
            item.setMaxWidth(Double.MAX_VALUE);
            item.setStyle("-fx-cursor: hand; -fx-font-size: 24px; -fx-font-weight: bold;");
            item.setOnMouseClicked(_ -> {
                openTrainingStructure(training);
            });
            container.getChildren().add(item);
        }
    }

    private void showAlert(String contextText) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(contextText);

        DialogPane dialogPane = alert.getDialogPane();
        dialogPane.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/style.css")).toExternalForm());
        alert.showAndWait();
    }

    private <T extends ServiceAware> void openPopupMenu(String fxml, String title, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();

            T controller = loader.getController();
            controller.setService(this.service);

            Stage popupStage = new Stage();
            popupStage.setTitle(title);
            popupStage.setScene(new Scene(root));
            popupStage.setResizable(false);
            popupStage.initModality(Modality.APPLICATION_MODAL);

            Stage ownerStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            popupStage.initOwner(ownerStage);

            popupStage.showAndWait();
            updateData();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void openTrainingStructure(Workout workout) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/FXML/popups/trainingPage/showTrainingStructure.fxml")
            );
            Parent root = loader.load();

            TrainingStructureController controller = loader.getController();
            controller.setWorkout(workout);

            Stage popupStage = new Stage();
            popupStage.setTitle("Training structure");
            popupStage.setScene(new Scene(root));
            popupStage.setResizable(false);
            popupStage.initModality(Modality.APPLICATION_MODAL);

            Stage ownerStage = (Stage) container.getScene().getWindow();
            popupStage.initOwner(ownerStage);

            popupStage.showAndWait();


        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
