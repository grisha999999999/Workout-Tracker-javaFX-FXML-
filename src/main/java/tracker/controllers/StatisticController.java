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
        if (service == null || service.getUser() == null) {
            return;
        }

        List<String> data = service.getTrainingDataForStatistic();

        totalTimeText.setText(data.getFirst() + " minutes");


        burnedCaloriesText.setText(cutline(data.get(1)));

        totalWeightText.setText(data.get(2) + " ton");
        trainingSessionsText.setText(data.getLast());

        improvementBestsText.setText(cutline(service.getImprovementBestAverage()));

        weightChangeText.setText(cutline(String.valueOf(service.getUser().getWeightChange())) + " kg");
    }

    private String cutline(String line) {
        int dotIndex = line.indexOf(".");
        return line.substring(0, dotIndex + 2);
    }

}
