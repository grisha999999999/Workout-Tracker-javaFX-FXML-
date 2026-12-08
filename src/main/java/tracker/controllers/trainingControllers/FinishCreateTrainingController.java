package tracker.controllers.trainingControllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import tracker.service.TrackerService;
import tracker.workout.Exercise;

import java.io.IOException;
import java.util.List;

public class FinishCreateTrainingController {
    private TrackerService service;
    private List<Exercise> exerciseList;

    @FXML
    private TextField InputSets;

    @FXML
    private Text completedText;

    @FXML
    private Text currentExerciseText;

    @FXML
    private Button finishButton;

    @FXML
    private TextField inputDuration;

    @FXML
    private TextField inputReps;

    @FXML
    private TextField inputWeight;

    @FXML
    void finishTraining(ActionEvent event) {

    }

    @FXML
    void openPreviousMenu(ActionEvent event) {
        openPreviousPage(event);
    }

    public void setService(TrackerService service) {
        this.service = service;
    }
    public void setExerciseList(List<Exercise> exerciseList) {
        this.exerciseList = exerciseList;
    }

    private void openPreviousPage(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/popups/trainingPage/newTrainingMenu.fxml"));
            Parent nextPage = loader.load();

            CreateTrainingController controller = loader.getController();
            controller.setService(this.service);

            Scene currentScene = ((Node) event.getSource()).getScene();

            currentScene.setRoot(nextPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
