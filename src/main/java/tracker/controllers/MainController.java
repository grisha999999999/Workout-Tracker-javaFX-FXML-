package tracker.controllers;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import tracker.controllers.interfaces.ServiceAware;
import tracker.service.TrackerService;

public class MainController {
    private TrackerService service;

    public void setService(TrackerService service) {
        this.service = service;
        loadPage("training-scene.fxml");
    }
    @FXML
    private StackPane pagePlace;

    @FXML
    void showProfileScene() {
        loadPage("profile-scene.fxml");
    }

    @FXML
    void showStatisticScene() {
        loadPage("statistic-scene.fxml");
    }

    @FXML
    void showTrainingScene() {
        loadPage("training-scene.fxml");
    }

    private void loadPage(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/" + fxml));
            Parent page = loader.load();

            Object controller = loader.getController();
            if (controller instanceof ServiceAware serviceAware) {
                serviceAware.setService(this.service);
            }

            pagePlace.getChildren().setAll(page);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
