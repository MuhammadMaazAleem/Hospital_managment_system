package com.hospital.ui;

import com.hospital.models.Patient;
import com.hospital.services.ApiService;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

public class PatientsPanel extends VBox {
    private TableView<Patient> table;
    private ObservableList<Patient> patientList;
    private TextField searchField;
    
    public PatientsPanel() {
        setPadding(new Insets(30));
        setSpacing(20);
        setStyle("-fx-background-color: transparent;");
        
        // Title
        Label titleLabel = new Label("👥 Patient Management");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 32));
        titleLabel.setTextFill(Color.rgb(88, 28, 135));
        
        // Top Controls
        HBox topControls = new HBox(15);
        topControls.setAlignment(Pos.CENTER_LEFT);
        
        searchField = new TextField();
        searchField.setPromptText("🔍 Search patient by name (AVL Tree)...");
        searchField.setPrefWidth(400);
        searchField.setFont(Font.font(14));
        searchField.setStyle("-fx-background-radius: 10; -fx-padding: 12;");
        
        Button searchBtn = createStyledButton("Search", "#3b82f6", "#06b6d4");
        searchBtn.setOnAction(e -> searchPatients());
        
        Button refreshBtn = createStyledButton("Refresh All", "#10b981", "#14b8a6");
        refreshBtn.setOnAction(e -> loadAllPatients());
        
        Button addBtn = createStyledButton("➕ Add Patient", "#9333ea", "#ec4899");
        addBtn.setOnAction(e -> showAddPatientDialog());
        
        topControls.getChildren().addAll(searchField, searchBtn, refreshBtn, addBtn);
        
        // Table
        table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);");
        
        TableColumn<Patient, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(80);
        
        TableColumn<Patient, String> nameCol = new TableColumn<>("Full Name");
        nameCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getFullName()));
        nameCol.setPrefWidth(200);
        
        TableColumn<Patient, String> genderCol = new TableColumn<>("Gender");
        genderCol.setCellValueFactory(new PropertyValueFactory<>("gender"));
        genderCol.setPrefWidth(80);
        
        TableColumn<Patient, String> birthdateCol = new TableColumn<>("Birth Date");
        birthdateCol.setCellValueFactory(new PropertyValueFactory<>("birthdate"));
        birthdateCol.setPrefWidth(120);
        
        TableColumn<Patient, String> cityCol = new TableColumn<>("City");
        cityCol.setCellValueFactory(new PropertyValueFactory<>("city"));
        cityCol.setPrefWidth(150);
        
        TableColumn<Patient, String> stateCol = new TableColumn<>("State");
        stateCol.setCellValueFactory(new PropertyValueFactory<>("state"));
        stateCol.setPrefWidth(80);
        
        TableColumn<Patient, String> zipCol = new TableColumn<>("ZIP");
        zipCol.setCellValueFactory(new PropertyValueFactory<>("zip"));
        zipCol.setPrefWidth(100);
        
        table.getColumns().addAll(idCol, nameCol, genderCol, birthdateCol, cityCol, stateCol, zipCol);
        
        patientList = FXCollections.observableArrayList();
        table.setItems(patientList);
        
        VBox.setVgrow(table, Priority.ALWAYS);
        
        getChildren().addAll(titleLabel, topControls, table);
        
        // Load initial data
        loadAllPatients();
    }
    
    private void loadAllPatients() {
        new Thread(() -> {
            try {
                List<Patient> patients = ApiService.getPatients();
                Platform.runLater(() -> {
                    patientList.clear();
                    patientList.addAll(patients);
                });
            } catch (Exception e) {
                showError("Error loading patients: " + e.getMessage());
            }
        }).start();
    }
    
    private void searchPatients() {
        String name = searchField.getText().trim();
        if (name.isEmpty()) {
            loadAllPatients();
            return;
        }
        
        new Thread(() -> {
            try {
                List<Patient> results = ApiService.searchPatients(name);
                Platform.runLater(() -> {
                    patientList.clear();
                    patientList.addAll(results);
                });
            } catch (Exception e) {
                showError("Search error: " + e.getMessage());
            }
        }).start();
    }
    
    private void showAddPatientDialog() {
        Dialog<Patient> dialog = new Dialog<>();
        dialog.setTitle("Add New Patient");
        dialog.setHeaderText("Enter patient information");
        
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");
        TextField ageField = new TextField();
        ageField.setPromptText("Age");
        ComboBox<String> genderBox = new ComboBox<>(FXCollections.observableArrayList("M", "F"));
        genderBox.setPromptText("Gender");
        TextField cityField = new TextField();
        cityField.setPromptText("City");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone");
        
        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Age:"), 0, 1);
        grid.add(ageField, 1, 1);
        grid.add(new Label("Gender:"), 0, 2);
        grid.add(genderBox, 1, 2);
        grid.add(new Label("City:"), 0, 3);
        grid.add(cityField, 1, 3);
        grid.add(new Label("Phone:"), 0, 4);
        grid.add(phoneField, 1, 4);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                try {
                    return ApiService.addPatient(
                        nameField.getText(),
                        Integer.parseInt(ageField.getText()),
                        genderBox.getValue(),
                        cityField.getText(),
                        phoneField.getText()
                    );
                } catch (Exception e) {
                    showError("Error adding patient: " + e.getMessage());
                    return null;
                }
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(patient -> {
            if (patient != null) {
                loadAllPatients();
                showInfo("Patient added successfully!");
            }
        });
    }
    
    private Button createStyledButton(String text, String color1, String color2) {
        Button btn = new Button(text);
        btn.setFont(Font.font("System", FontWeight.BOLD, 14));
        btn.setTextFill(Color.WHITE);
        btn.setStyle(String.format(
            "-fx-background-color: linear-gradient(to right, %s, %s); " +
            "-fx-background-radius: 10; " +
            "-fx-padding: 10 20; " +
            "-fx-cursor: hand;",
            color1, color2
        ));
        return btn;
    }
    
    private void showError(String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }
    
    private void showInfo(String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }
}
