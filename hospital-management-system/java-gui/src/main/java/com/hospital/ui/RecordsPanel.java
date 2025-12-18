package com.hospital.ui;

import com.hospital.models.MedicalRecord;
import com.hospital.services.ApiService;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

public class RecordsPanel extends VBox {
    
    private TableView<MedicalRecord> recordsTable;
    private ObservableList<MedicalRecord> recordsList;
    private Label statusLabel;
    
    public RecordsPanel() {
        setPadding(new Insets(30));
        setSpacing(20);
        setStyle("-fx-background-color: transparent;");
        
        // Title
        Label titleLabel = new Label("📋 Medical Records");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 32));
        titleLabel.setTextFill(Color.rgb(88, 28, 135));
        
        // Search bar
        HBox searchBox = new HBox(10);
        searchBox.setPadding(new Insets(10));
        searchBox.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        TextField searchField = new TextField();
        searchField.setPromptText("Search by Patient ID...");
        searchField.setPrefWidth(300);
        
        Button searchButton = new Button("Search");
        searchButton.setStyle("-fx-background-color: #8b5cf6; -fx-text-fill: white; -fx-font-weight: bold;");
        searchButton.setOnAction(e -> searchRecords(searchField.getText()));
        
        Button refreshButton = new Button("Show All");
        refreshButton.setStyle("-fx-background-color: #10b981; -fx-text-fill: white; -fx-font-weight: bold;");
        refreshButton.setOnAction(e -> loadRecords());
        
        searchBox.getChildren().addAll(searchField, searchButton, refreshButton);
        
        // Status label
        statusLabel = new Label("Loading medical records...");
        statusLabel.setFont(Font.font("System", 14));
        statusLabel.setTextFill(Color.rgb(100, 100, 100));
        
        // Table
        createTable();
        
        getChildren().addAll(titleLabel, searchBox, statusLabel, recordsTable);
        VBox.setVgrow(recordsTable, Priority.ALWAYS);
        
        // Load data
        loadRecords();
    }
    
    private void createTable() {
        recordsTable = new TableView<>();
        recordsTable.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        
        TableColumn<MedicalRecord, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setPrefWidth(120);
        
        TableColumn<MedicalRecord, String> patientIdCol = new TableColumn<>("Patient ID");
        patientIdCol.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        patientIdCol.setPrefWidth(150);
        
        TableColumn<MedicalRecord, String> classCol = new TableColumn<>("Type");
        classCol.setCellValueFactory(new PropertyValueFactory<>("encounterClass"));
        classCol.setPrefWidth(100);
        
        TableColumn<MedicalRecord, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        descCol.setPrefWidth(300);
        
        TableColumn<MedicalRecord, String> reasonCol = new TableColumn<>("Reason");
        reasonCol.setCellValueFactory(new PropertyValueFactory<>("reasonCode"));
        reasonCol.setPrefWidth(150);
        
        TableColumn<MedicalRecord, Double> costCol = new TableColumn<>("Cost");
        costCol.setCellValueFactory(new PropertyValueFactory<>("cost"));
        costCol.setPrefWidth(100);
        costCol.setCellFactory(col -> new TableCell<MedicalRecord, Double>() {
            @Override
            protected void updateItem(Double cost, boolean empty) {
                super.updateItem(cost, empty);
                if (empty || cost == null) {
                    setText(null);
                } else {
                    setText(String.format("$%.2f", cost));
                }
            }
        });
        
        recordsTable.getColumns().addAll(dateCol, patientIdCol, classCol, descCol, reasonCol, costCol);
        recordsList = FXCollections.observableArrayList();
        recordsTable.setItems(recordsList);
    }
    
    private void loadRecords() {
        statusLabel.setText("Loading medical records...");
        new Thread(() -> {
            try {
                List<MedicalRecord> records = ApiService.getMedicalRecords();
                Platform.runLater(() -> {
                    recordsList.clear();
                    recordsList.addAll(records);
                    statusLabel.setText("Total Medical Records: " + records.size());
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    statusLabel.setText("Error loading records: " + e.getMessage());
                    showError("Failed to load medical records", e.getMessage());
                });
            }
        }).start();
    }
    
    private void searchRecords(String patientId) {
        if (patientId.trim().isEmpty()) {
            loadRecords();
            return;
        }
        
        statusLabel.setText("Searching for patient: " + patientId);
        new Thread(() -> {
            try {
                List<MedicalRecord> records = ApiService.getMedicalRecordsByPatient(patientId.trim());
                Platform.runLater(() -> {
                    recordsList.clear();
                    recordsList.addAll(records);
                    statusLabel.setText("Found " + records.size() + " records for patient: " + patientId);
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    statusLabel.setText("Error searching records: " + e.getMessage());
                    showError("Search Failed", e.getMessage());
                });
            }
        }).start();
    }
    
    private void showError(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

