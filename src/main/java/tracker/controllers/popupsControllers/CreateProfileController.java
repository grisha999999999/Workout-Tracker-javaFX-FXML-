package tracker.controllers.popupsControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import tracker.controllers.ProfileController;
import tracker.controllers.interfaces.PopupControllerAware;
import tracker.controllers.interfaces.ServiceAware;
import tracker.exceptions.InputException;
import tracker.service.TrackerService;
import tracker.service.User;

public class CreateProfileController implements ServiceAware, PopupControllerAware {

    @FXML
    private TextField inputName;

    @FXML
    private TextField inputWeight;

    @FXML
    private Text warningText;

    private ProfileController controller;
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
    }
    @Override
    public <T> void setController(T controller) {this.controller = (ProfileController) controller;}

    @FXML
    void closeWindow() {
        closeMenu();
    }

    @FXML
    void confirmCreate() {
        try {
            service.setUser(createUser());
            controller.updateData();
            closeMenu();
        } catch (InputException e) {
            warningText.setVisible(true);
            warningText.setText(e.getMessage());
        }
    }

    @FXML
    void initialize() {

    }

    private void closeMenu() {
        Stage stage = (Stage) inputName.getScene().getWindow();
        stage.close();
    }
    private User createUser() {
        try {
            String name = inputName.getText().trim();
            if (name.isBlank()) {
                throw new InputException("The name must not be empty");
            }
            String rawWeight = inputWeight.getText().trim().replace(",", ".");
            double weight = Double.parseDouble(rawWeight);
            if (weight < 0 || weight > 250) {
                throw new InputException("Enter the correct weight");
            }
            return new User(name, weight);
        } catch (NumberFormatException e) {
            throw new InputException("weight must be a number");
        }
    }
}
