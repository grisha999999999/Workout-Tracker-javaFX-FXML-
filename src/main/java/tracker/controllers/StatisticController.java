package tracker.controllers;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import tracker.service.TrackerService;

public class StatisticController implements ServiceAware {
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
    }

    @FXML
    void initialize() {

    }

}
