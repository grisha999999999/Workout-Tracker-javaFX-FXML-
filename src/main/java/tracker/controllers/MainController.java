package tracker.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

public class MainController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private StackPane pagePlace;

    @FXML
    void showProfileScene(ActionEvent event) {
        loadPage("profile-scene.fxml");
    }

    @FXML
    void showStatisticScene(ActionEvent event) {
        loadPage("statistic-scene.fxml");
    }

    @FXML
    void showTrainingScene(ActionEvent event) {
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
