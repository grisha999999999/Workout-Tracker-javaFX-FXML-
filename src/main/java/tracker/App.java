package tracker;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import tracker.controllers.MainController;
import tracker.service.TrackerService;

public class App extends Application {
    private final TrackerService service = new TrackerService();

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/main-scene.fxml"));
        Scene scene = new Scene(loader.load(), 1200, 800);

        MainController controller = loader.getController();
        controller.setService(this.service);

        primaryStage.setTitle("Workout Tracker");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    @Override
    public void stop() {
        service.shutdown();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
