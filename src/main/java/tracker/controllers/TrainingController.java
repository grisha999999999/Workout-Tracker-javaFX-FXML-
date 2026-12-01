package tracker.controllers;

import javafx.fxml.FXML;
import tracker.service.TrackerService;

public class TrainingController implements ServiceAware {
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
    }
    @FXML
    void initialize() {

    }

}
