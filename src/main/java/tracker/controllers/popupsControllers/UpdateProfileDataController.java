package tracker.controllers.popupsControllers;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import tracker.controllers.ProfileController;
import tracker.controllers.interfaces.PopupControllerAware;
import tracker.controllers.interfaces.ServiceAware;
import tracker.exceptions.InputException;
import tracker.service.TrackerService;

import java.awt.*;

public class UpdateProfileDataController implements ServiceAware, PopupControllerAware {
    @FXML
    private Label enterNameText;
    @FXML
    private Label enterWeightText;
    @FXML
    private Text warningText;
    @FXML
    private TextField inputName;
    @FXML
    private TextField inputWeight;
    @FXML
    private CheckBox nameCheckBox;
    @FXML
    private CheckBox weightCheckBox;

    private ProfileController controller;
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
    }
    @Override
    public <T> void setController(T controller) {this.controller = (ProfileController) controller;}

    @FXML
    void showNameInput() {
        enterNameText.setVisible(nameCheckBox.isSelected());
        inputName.setVisible(nameCheckBox.isSelected());
    }

    @FXML
    void showWeightInput() {
        enterWeightText.setVisible(weightCheckBox.isSelected());
        inputWeight.setVisible(weightCheckBox.isSelected());
    }

    @FXML
    void closeWindow() {
        closeScene();
    }

    @FXML
    void confirmUpdate() {
        try {
            updateUser();
            controller.updateData();
            closeScene();
        } catch (InputException e) {
            warningText.setText(e.getMessage());
            warningText.setVisible(true);
        }
    }

    @FXML
    void initialize() {

    }

    private void closeScene() {
        Stage stage = (Stage) nameCheckBox.getScene().getWindow();
        stage.close();
    }

    private void updateUser() {
        try {
            if (inputName.isVisible()) {
                String newName = inputName.getText().trim();
                if (newName.isBlank()) {
                    throw new InputException("The name must not be empty");
                }
                service.changeName(newName);
            }
            if (inputWeight.isVisible()) {
                String newWeight = inputWeight.getText().replace(",", ".");
                double parsedNewWeight = Double.parseDouble(newWeight);
                if (parsedNewWeight < 0 || parsedNewWeight > 300) {
                    throw new InputException("Enter the correct weight");
                }
                service.changeWeight(parsedNewWeight);
            }
        } catch (NumberFormatException e) {
            throw new InputException("Weight must be a number");
        }
    }


}
