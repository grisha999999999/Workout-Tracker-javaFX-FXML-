package tracker.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import tracker.controllers.interfaces.ServiceAware;
import tracker.service.TrackerService;

import java.util.List;

public class StatisticController implements ServiceAware {
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
        updateData();
    }

    @FXML
    private Label burnedCaloriesText;

    @FXML
    private Label improvementBestsText;

    @FXML
    private Label totalTimeText;

    @FXML
    private Label totalWeightText;

    @FXML
    private Label trainingSessionsText;

    @FXML
    private Label weightChangeText;

    @FXML
    void initialize() {

    }

    private void updateData() {
        List<String> data = service.getDataForStatistic();
        totalTimeText.setText(data.getFirst() + " minutes");
        int index = data.get(1).indexOf(".");
        burnedCaloriesText.setText(data.get(1).substring(0, index + 3));
        totalWeightText.setText(data.get(2) + " kg");
        trainingSessionsText.setText(data.getLast());
        weightChangeText.setText(service.getUser().getWeightChange() + " kg");

    }

}
