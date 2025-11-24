package com.main.taskflow;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class DashboardController {

    private Stage stage;
    private Scene scene;
    private Parent root;

    private void switchTo(String fxmlFile, ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource(fxmlFile));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    private void goHome(ActionEvent event) throws IOException {
        switchTo("/com/main/taskflow/Dashboard.fxml", event);
    }

    @FXML
    private void goNotes(ActionEvent event) throws IOException {
        switchTo("/com/main/taskflow/Notes.fxml", event);
    }

    @FXML
    private void goTodos(ActionEvent event) throws IOException {
        // Correct file name
        switchTo("/com/main/taskflow/Todo.fxml", event);
    }

    @FXML
    private void goSetting(ActionEvent event) throws IOException {
        switchTo("/com/main/taskflow/Setting.fxml", event);
    }
}
