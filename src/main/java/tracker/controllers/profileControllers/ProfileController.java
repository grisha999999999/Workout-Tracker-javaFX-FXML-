package tracker.controllers.profileControllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;
import javafx.scene.control.TextArea;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import tracker.controllers.interfaces.PopupControllerAware;
import tracker.controllers.interfaces.ServiceAware;
import tracker.service.TrackerService;
import java.io.IOException;
import java.util.Objects;


public class ProfileController implements ServiceAware {

    @FXML
    private TextArea notesArea;
    @FXML
    private Text name;
    @FXML
    private Text weight;

    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
        updateData();
    }

    @FXML
    void openCreateProfileMenu(ActionEvent event) {
        if (service == null || service.getUser() == null) {
            openPopupMenu("/FXML/popups/profilePage/createProfileMenu.fxml", "Create profile", event);
        } else {
            showAlert("Profiles already exists");
        }
    }

    @FXML
    void openUpdateData(ActionEvent event) {
        if (service != null && service.getUser() != null) {
            openPopupMenu("/FXML/popups/profilePage/updateDataMenu.fxml", "Update data", event);
        } else {
            showAlert("Please, create a profile");
        }
    }

    @FXML
    void clearNotes() {
        notesArea.clear();
    }

    @FXML
    void initialize() {
        notesArea.textProperty().addListener((_, _, newValue) -> {
            if (service != null || service.getUser() != null) {
                service.updateUserNotes(newValue);
            }
        });
    }

    public void updateData() {
        if (service == null || service.getUser() == null) {
            notesArea.setDisable(true);
            notesArea.setPromptText("Create profile before start writing");
            return;
        }
        notesArea.setDisable(false);
        notesArea.setText(service.getUser().getNote());
        name.setText("Name: " + service.getUser().getName());
        weight.setText("Weight: " + service.getUser().getWeight() + " kg");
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
            if (controller instanceof PopupControllerAware popupControllerAware) {
                popupControllerAware.setController(this);
            }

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
