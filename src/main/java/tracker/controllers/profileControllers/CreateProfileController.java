package tracker.controllers.profileControllers;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import tracker.controllers.interfaces.ServiceAware;
import tracker.exceptions.InputException;
import tracker.service.TrackerService;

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
    void closeWindow() {
        closeMenu();
    }

    @FXML
    void confirmCreate() {
        try {
            service.createUser(inputName.getText().trim(), inputWeight.getText().trim());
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

}
