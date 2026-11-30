package tracker.controllers;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

public class MainController {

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

    @FXML
    void initialize() {
        loadPage("training-scene.fxml");
    }

    private void loadPage(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/" + fxml));
            Parent page = loader.load();
            pagePlace.getChildren().setAll(page);
        } catch (IOException _) {

        }
    }

}
