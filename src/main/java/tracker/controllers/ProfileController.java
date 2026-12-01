package tracker.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import tracker.service.TrackerService;
import java.io.IOException;


public class ProfileController implements ServiceAware {
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
        updateData();
    }

    @FXML
    private Text name;

    @FXML
    private Text weight;

    @FXML
    void openCreateProfileMenu(ActionEvent event) {
        openPopupMenu("/FXML/popups/profilePage/createProfileMenu.fxml", "Create profile", event);
    }

    @FXML
    void initialize() {
    }

    public void updateData() {
        if (service == null || service.getUser() == null) {
            return;
        }
        name.setText("Name:" + service.getUser().getName());
        weight.setText("Weight: " + service.getUser().getWeight());
    }

    private  void openPopupMenu(String fxml, String title, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();

            Object controller = loader.getController();
            if (controller instanceof ServiceAware serviceAware) {
                serviceAware.setService(this.service);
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
