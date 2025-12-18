package com.hospital.ui;

import com.hospital.models.EmergencyPatient;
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

public class EmergencyPanel extends VBox {
    private TableView<EmergencyPatient> table;
    private ObservableList<EmergencyPatient> emergencyList;
    
    public EmergencyPanel() {
        setPadding(new Insets(30));
        setSpacing(20);
        setStyle("-fx-background-color: transparent;");
        
        // Title
        Label titleLabel = new Label("🚨 Emergency Queue (Priority Queue)");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 32));
        titleLabel.setTextFill(Color.rgb(239, 68, 68));
        
        // Info Label
        Label infoLabel = new Label("Patients sorted by priority: Critical → Urgent → Moderate → Low");
        infoLabel.setFont(Font.font("System", 14));
        infoLabel.setTextFill(Color.rgb(100, 100, 100));
        
        // Top Controls
        HBox topControls = new HBox(15);
        topControls.setAlignment(Pos.CENTER_LEFT);
        
        Button refreshBtn = createStyledButton("Refresh Queue", "#ef4444", "#f97316");
        refreshBtn.setOnAction(e -> loadEmergencyQueue());
        
        topControls.getChildren().add(refreshBtn);
        
        // Table
        table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);");
        
        TableColumn<EmergencyPatient, String> idCol = new TableColumn<>("Queue ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(100);
        
        TableColumn<EmergencyPatient, String> patientIdCol = new TableColumn<>("Patient ID");
        patientIdCol.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        patientIdCol.setPrefWidth(100);
        
        TableColumn<EmergencyPatient, String> nameCol = new TableColumn<>("Patient Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("patientName"));
        nameCol.setPrefWidth(200);
        
        TableColumn<EmergencyPatient, Integer> priorityCol = new TableColumn<>("Priority");
        priorityCol.setCellValueFactory(new PropertyValueFactory<>("priority"));
        priorityCol.setPrefWidth(80);
        
        TableColumn<EmergencyPatient, String> severityCol = new TableColumn<>("Severity");
        severityCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPriorityLabel()));
        severityCol.setPrefWidth(120);
        
        // Color-coded severity cell
        severityCol.setCellFactory(column -> new TableCell<EmergencyPatient, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item);
                    setFont(Font.font("System", FontWeight.BOLD, 13));
                    switch (item) {
                        case "Critical":
                            setStyle("-fx-text-fill: #dc2626; -fx-background-color: #fee2e2; -fx-padding: 5;");
                            break;
                        case "Urgent":
                            setStyle("-fx-text-fill: #ea580c; -fx-background-color: #ffedd5; -fx-padding: 5;");
                            break;
                        case "Moderate":
                            setStyle("-fx-text-fill: #ca8a04; -fx-background-color: #fef3c7; -fx-padding: 5;");
                            break;
                        default:
                            setStyle("-fx-text-fill: #059669; -fx-background-color: #d1fae5; -fx-padding: 5;");
                    }
                }
            }
        });
        
        TableColumn<EmergencyPatient, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        descCol.setPrefWidth(300);
        
        TableColumn<EmergencyPatient, String> arrivalCol = new TableColumn<>("Arrival Time");
        arrivalCol.setCellValueFactory(new PropertyValueFactory<>("arrivalTime"));
        arrivalCol.setPrefWidth(180);
        
        table.getColumns().addAll(idCol, patientIdCol, nameCol, priorityCol, severityCol, descCol, arrivalCol);
        
        emergencyList = FXCollections.observableArrayList();
        table.setItems(emergencyList);
        
        VBox.setVgrow(table, Priority.ALWAYS);
        
        getChildren().addAll(titleLabel, infoLabel, topControls, table);
        
        // Load initial data
        loadEmergencyQueue();
    }
    
    private void loadEmergencyQueue() {
        new Thread(() -> {
            try {
                List<EmergencyPatient> queue = ApiService.getEmergencyQueue();
                Platform.runLater(() -> {
                    emergencyList.clear();
                    emergencyList.addAll(queue);
                });
            } catch (Exception e) {
                showError("Error loading emergency queue: " + e.getMessage());
            }
        }).start();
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
}
