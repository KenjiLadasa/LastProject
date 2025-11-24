package com.main.taskflow;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TodoController {

    // ====== RIGHT PANEL (Task Editor) ======
    @FXML private TextField titleField;
    @FXML private TextArea descriptionField;
    @FXML private ChoiceBox<String> monthChoice;
    @FXML private TextField dayField;
    @FXML private TextField yearField;

    // ====== CENTER PANEL (Task List) ======
    @FXML private VBox taskListContainer;

    // ====== SIDEBAR BUTTONS ======
    @FXML private Button btnHome, btnNotes, btnTodos, btnSetting;

    // ====== Data ======
    private ObservableList<Task> tasks = FXCollections.observableArrayList();
    private Task selectedTask;

    // ====== Initialization ======
    @FXML
    public void initialize() {
        // Sidebar navigation
        btnHome.setOnAction(this::goHome);
        btnNotes.setOnAction(this::goNotes);
        btnTodos.setOnAction(this::goTodos);
        btnSetting.setOnAction(this::goSetting);

        // Fill months
        monthChoice.setItems(FXCollections.observableArrayList(
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        ));

        // Example task
        tasks.add(new Task("OOP", "Object oriented programming", "March", 26, 2025));

        refreshTaskList();
    }

    // =====================================================================
    //  Sidebar navigation methods
    // =====================================================================
    private void navigateTo(String fxmlFile, ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @FXML private void goHome(ActionEvent event) { navigateTo("Dashboard.fxml", event); }
    @FXML private void goNotes(ActionEvent event) { navigateTo("Notes.fxml", event); }
    @FXML private void goTodos(ActionEvent event) { navigateTo("Todo.fxml", event); }
    @FXML private void goSetting(ActionEvent event) { navigateTo("Setting.fxml", event); }

    // =====================================================================
    //  Add New Task
    // =====================================================================
    @FXML
    private void onAddNewTask() {
        String title = titleField.getText().trim();
        String description = descriptionField.getText().trim();
        String month = monthChoice.getValue();
        String dayText = dayField.getText().trim();
        String yearText = yearField.getText().trim();

        // Skip adding if all fields are empty
        if (title.isEmpty() && description.isEmpty() && (month == null || month.isEmpty())
                && dayText.isEmpty() && yearText.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Empty Task");
            alert.setHeaderText(null);
            alert.setContentText("Please fill at least one field to add a task!");
            alert.showAndWait();
            return;
        }

        // Parse day/year safely
        int day = 1;
        int year = 2025;
        try { if (!dayText.isEmpty()) day = Integer.parseInt(dayText); } catch (NumberFormatException ignored) {}
        try { if (!yearText.isEmpty()) year = Integer.parseInt(yearText); } catch (NumberFormatException ignored) {}

        // Use defaults for month if empty
        if (month == null) month = "January";

        // Create task using only what was input
        Task newTask = new Task(
                title.isEmpty() ? "Untitled Task" : title,
                description,
                month,
                day,
                year
        );

        tasks.add(newTask);
        refreshTaskList();
        clearEditor();
    }

    // =====================================================================
    //  Load task into the editor
    // =====================================================================
    private void loadTask(Task task) {
        selectedTask = task;
        titleField.setText(task.getTitle());
        descriptionField.setText(task.getDescription());
        monthChoice.setValue(task.getMonth());
        dayField.setText(String.valueOf(task.getDay()));
        yearField.setText(String.valueOf(task.getYear()));
    }

    // =====================================================================
    //  Save Changes
    // =====================================================================
    @FXML
    private void onSaveChanges() {
        if (selectedTask == null) return;

        selectedTask.setTitle(titleField.getText());
        selectedTask.setDescription(descriptionField.getText());
        selectedTask.setMonth(monthChoice.getValue() != null ? monthChoice.getValue() : "January");

        try { selectedTask.setDay(Integer.parseInt(dayField.getText())); } catch (NumberFormatException ignored) {}
        try { selectedTask.setYear(Integer.parseInt(yearField.getText())); } catch (NumberFormatException ignored) {}

        refreshTaskList();
    }

    // =====================================================================
    //  Delete Task
    // =====================================================================
    @FXML
    private void onDeleteTask() {
        if (selectedTask != null) tasks.remove(selectedTask);
        selectedTask = null;
        clearEditor();
        refreshTaskList();
    }

    // =====================================================================
    //  Refresh Task List
    // =====================================================================
    private void refreshTaskList() {
        taskListContainer.getChildren().clear();

        for (Task task : tasks) {
            GridPane row = new GridPane();
            row.setStyle("-fx-padding: 10; -fx-border-color: lightgray; -fx-border-width: 0 0 1 0;");
            row.setHgap(10);

            ColumnConstraints c1 = new ColumnConstraints();
            c1.setPercentWidth(70);
            ColumnConstraints c2 = new ColumnConstraints();
            c2.setPercentWidth(30);
            row.getColumnConstraints().addAll(c1, c2);

            Label title = new Label(task.getTitle());
            Label date = new Label(task.getFormattedDate());

            row.add(title, 0, 0);
            row.add(date, 1, 0);

            // Click to load in editor
            row.setOnMouseClicked(e -> loadTask(task));

            taskListContainer.getChildren().add(row);
        }
    }

    // =====================================================================
    //  Clear Editor Fields
    // =====================================================================
    private void clearEditor() {
        titleField.clear();
        descriptionField.clear();
        dayField.clear();
        yearField.clear();
        monthChoice.setValue(null);
    }
}
