package tracker.controllers.popupsControllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import tracker.controllers.ServiceAware;
import tracker.service.TrackerService;

public class UpdateProfileDataController implements ServiceAware {
    @FXML
    private Label enterNameText;

    @FXML
    private Label enterWeightText;

    @FXML
    private TextField inputName;

    @FXML
    private TextField inputWeight;

    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
    }

    @FXML
    void initialize() {

    }

}
