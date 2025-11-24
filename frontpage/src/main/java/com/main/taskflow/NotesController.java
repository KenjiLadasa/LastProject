package com.main.taskflow;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class NotesController implements Initializable {

    @FXML private Button btnTodos;
    @FXML private Button btnHome;
    @FXML private GridPane notesGrid;

    private final List<String> notes = new ArrayList<>();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        refreshNotes();
    }

    @FXML
    private void addNewNote() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("New Note");
        dialog.setHeaderText("Create a new note");
        dialog.setContentText("Enter note text:");

        dialog.showAndWait().ifPresent(text -> {
            if (!text.isEmpty()) {
                notes.add(text);
                refreshNotes();
            }
        });
    }

    private void refreshNotes() {
        notesGrid.getChildren().clear();

        // Add "+" box
        addAddNoteBox();

        int col = 1; // notes start to the right of the + button
        int row = 0;

        for (int i = 0; i < notes.size(); i++) {
            VBox noteBox = createNoteBox(i);
            notesGrid.add(noteBox, col, row);

            col++;
            if (col > 2) {
                col = 0;
                row++;
            }
        }
    }

    private void addAddNoteBox() {
        StackPane pane = new StackPane();
        pane.setPrefSize(150, 150);
        pane.setStyle("-fx-background-color: #e0e0e0; -fx-border-radius: 5; -fx-background-radius: 5;");

        Button addButton = new Button("+");
        addButton.setStyle("-fx-font-size: 24px; -fx-background-color: transparent;");
        addButton.setOnAction(e -> addNewNote());

        pane.getChildren().add(addButton);
        notesGrid.add(pane, 0, 0);
    }

    private VBox createNoteBox(int index) {
        String note = notes.get(index);

        VBox box = new VBox(10);
        box.setPadding(new Insets(10));
        box.setPrefSize(150, 150);
        box.setStyle("-fx-background-color: #e0e0e0; -fx-border-radius: 5; -fx-background-radius: 5;");

        Text text = new Text(note);
        text.setWrappingWidth(130);

        HBox actions = new HBox(5);
        Button edit = new Button("Edit");
        Button delete = new Button("Delete");

        edit.setOnAction(e -> editNote(index));
        delete.setOnAction(e -> deleteNote(index));

        actions.getChildren().addAll(edit, delete);

        box.getChildren().addAll(text, actions);
        return box;
    }

    private void editNote(int index) {
        TextInputDialog dialog = new TextInputDialog(notes.get(index));
        dialog.setTitle("Edit Note");
        dialog.setHeaderText("Modify your note:");

        dialog.showAndWait().ifPresent(newText -> {
            if (!newText.isEmpty()) {
                notes.set(index, newText);
                refreshNotes();
            }
        });
    }

    private void deleteNote(int index) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Note");
        alert.setHeaderText("Are you sure?");
        alert.setContentText("This note will be deleted.");

        alert.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.OK) {
                notes.remove(index);
                refreshNotes();
            }
        });
    }

    @FXML
    private void goHome() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Dashboard.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) btnHome.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void goTodos() {
        System.out.println(">>> goTodos() CLICKED <<<");

        try {
            URL fxmlUrl = getClass().getResource("Todo.fxml");
            System.out.println("Loaded FXML path: " + fxmlUrl);

            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            Parent root = loader.load();

            Stage stage = (Stage) btnTodos.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("To-Do Tasks");
            stage.show();

        } catch (Exception e) {
            System.out.println("ERROR LOADING Todo.fxml:");
            e.printStackTrace();
        }
    }

}
