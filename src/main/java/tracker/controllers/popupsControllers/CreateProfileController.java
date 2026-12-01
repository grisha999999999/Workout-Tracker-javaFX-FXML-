package tracker.controllers.popupsControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import tracker.controllers.ProfileController;
import tracker.controllers.ServiceAware;
import tracker.service.TrackerService;
import tracker.service.User;

public class CreateProfileController implements ServiceAware {

    @FXML
    private TextField inputName;

    @FXML
    private TextField inputWeight;

    @FXML
    private Text warningText;

    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
    }

    @FXML
    void closeWindow(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    void confirmCreate(ActionEvent event) {
        try {
            service.setUser(createUser());
            warningText.setText("Successfully");
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();
        } catch (RuntimeException e) {
            warningText.setText(e.getMessage());
        }
    }

    @FXML
    void initialize() {

    }

    private User createUser() {
        try {
            String name = inputName.getText().trim();
            if (name.isBlank()) {
                throw new RuntimeException("Error: name cannot be empty");
            }
            String rawWeight = inputWeight.getText().trim().replace(",", ".");
            double weight = Double.parseDouble(rawWeight);
            if (weight < 0 || weight > 250) {
                throw new RuntimeException("Error: enter the weight correctly");
            }
            return new User(name, weight);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Error: weight must be a number");
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Error: " + e.getMessage());
        }
    }

}
