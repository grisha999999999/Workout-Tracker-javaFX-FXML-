package tracker.controllers.trainingControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import tracker.controllers.interfaces.ServiceAware;
import tracker.service.TrackerService;

import java.io.IOException;
import java.util.Objects;

public class TrainingController implements ServiceAware {
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
        updateData();
    }

    @FXML
    private Text helloText;

    @FXML
    void clearHistory(ActionEvent event) {

    }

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

    void updateData() {
        if (service.getUser() == null || service == null) {
            return;
        }
        helloText.setText("Hello! " + service.getUser().getName());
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
