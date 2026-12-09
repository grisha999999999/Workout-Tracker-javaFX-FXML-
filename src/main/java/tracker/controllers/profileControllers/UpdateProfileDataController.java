package tracker.controllers.profileControllers;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import tracker.controllers.interfaces.ServiceAware;
import tracker.exceptions.InputException;
import tracker.service.TrackerService;

public class UpdateProfileDataController implements ServiceAware {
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

    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
    }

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
        if (nameCheckBox.isSelected()) {
            service.updateProfileName(inputName.getText().trim());
        }
        if (weightCheckBox.isSelected()) {
            service.updateProfileWeight(inputWeight.getText().trim());
        }
    }


}
