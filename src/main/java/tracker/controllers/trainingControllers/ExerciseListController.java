package tracker.controllers.trainingControllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import tracker.controllers.interfaces.ServiceAware;
import tracker.service.TrackerService;
import tracker.workout.Exercise;

import java.io.IOException;
import java.util.Set;

public class ExerciseListController implements ServiceAware {
    private TrackerService service;

    @Override
    public void setService(TrackerService service) {
        this.service = service;
        addItems();
    }

    @FXML
    private VBox container;

    @FXML
    void closeMenu() {
        closePage();
    }


    private void addItems() {
        container.getChildren().clear();
        Set<Exercise> exercises = service.getUser().getExerciseList();
        int i = 1;
        for (Exercise exercise : exercises) {
            HBox row = createRow(i++, exercise);
            container.getChildren().add(row);
        }
    }

    private HBox createRow(int index, Exercise exercise) {
        Label item = new Label(index + ". " + exercise);
        item.setMaxWidth(Double.MAX_VALUE);
        item.setStyle("-fx-cursor: hand; -fx-font-size: 14px; -fx-font-weight: bold;");

        Button newBestbutton = new Button();
        newBestbutton.setText("New best");

        newBestbutton.setOnMouseClicked(_ -> openUpdateBestPage(exercise));

        Button removeExerciseButton = new Button();
        removeExerciseButton.setText("Remove");

        removeExerciseButton.setOnMouseClicked(_ -> {
            service.removeExercise(exercise);
            addItems();
        });

        HBox row = new HBox(10, item, newBestbutton, removeExerciseButton);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private void closePage() {
        Stage stage = (Stage) container.getScene().getWindow();
        stage.close();
    }

    private void openUpdateBestPage(Exercise exercise) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/popups/trainingPage/EnterNewBest.fxml"));
            Parent nextPage = loader.load();

            NewBestController controller = loader.getController();
            controller.setData(exercise, this.service);

            Stage popupStage = new Stage();
            popupStage.setTitle("New best");
            popupStage.setScene(new Scene(nextPage));
            popupStage.setResizable(false);
            popupStage.initModality(Modality.APPLICATION_MODAL);

            Stage ownerStage = (Stage) container.getScene().getWindow();
            popupStage.initOwner(ownerStage);

            popupStage.showAndWait();
            addItems();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
