package com.hospital.ui;

import com.hospital.models.Appointment;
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

public class AppointmentsPanel extends VBox {
    private TableView<Appointment> table;
    private ObservableList<Appointment> appointmentList;
    
    public AppointmentsPanel() {
        setPadding(new Insets(30));
        setSpacing(20);
        setStyle("-fx-background-color: transparent;");
        
        // Title
        Label titleLabel = new Label("📅 Appointment Manager");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 32));
        titleLabel.setTextFill(Color.rgb(88, 28, 135));
        
        // Top Controls
        HBox topControls = new HBox(15);
        topControls.setAlignment(Pos.CENTER_LEFT);
        
        Button refreshBtn = createStyledButton("Refresh", "#10b981", "#14b8a6");
        refreshBtn.setOnAction(e -> loadAppointments());
        
        Button addBtn = createStyledButton("➕ Add Appointment", "#6366f1", "#a855f7");
        addBtn.setOnAction(e -> showAddAppointmentDialog());
        
        topControls.getChildren().addAll(refreshBtn, addBtn);
        
        // Table
        table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);");
        
        TableColumn<Appointment, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(80);
        
        TableColumn<Appointment, String> patientIdCol = new TableColumn<>("Patient ID");
        patientIdCol.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        patientIdCol.setPrefWidth(100);
        
        TableColumn<Appointment, String> doctorIdCol = new TableColumn<>("Doctor ID");
        doctorIdCol.setCellValueFactory(new PropertyValueFactory<>("doctorId"));
        doctorIdCol.setPrefWidth(100);
        
        TableColumn<Appointment, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        dateCol.setPrefWidth(120);
        
        TableColumn<Appointment, String> timeCol = new TableColumn<>("Time");
        timeCol.setCellValueFactory(new PropertyValueFactory<>("time"));
        timeCol.setPrefWidth(100);
        
        TableColumn<Appointment, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setPrefWidth(120);
        
        TableColumn<Appointment, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        descCol.setPrefWidth(300);
        
        table.getColumns().addAll(idCol, patientIdCol, doctorIdCol, dateCol, timeCol, statusCol, descCol);
        
        appointmentList = FXCollections.observableArrayList();
        table.setItems(appointmentList);
        
        VBox.setVgrow(table, Priority.ALWAYS);
        
        getChildren().addAll(titleLabel, topControls, table);
        
        // Load initial data
        loadAppointments();
    }
    
    private void loadAppointments() {
        new Thread(() -> {
            try {
                List<Appointment> appointments = ApiService.getAppointments();
                Platform.runLater(() -> {
                    appointmentList.clear();
                    appointmentList.addAll(appointments);
                });
            } catch (Exception e) {
                showError("Error loading appointments: " + e.getMessage());
            }
        }).start();
    }
    
    private void showAddAppointmentDialog() {
        Dialog<Appointment> dialog = new Dialog<>();
        dialog.setTitle("Add New Appointment");
        dialog.setHeaderText("Schedule a new appointment");
        
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        
        TextField patientIdField = new TextField();
        patientIdField.setPromptText("Patient ID");
        TextField doctorIdField = new TextField();
        doctorIdField.setPromptText("Doctor ID");
        TextField dateField = new TextField();
        dateField.setPromptText("Date (YYYY-MM-DD)");
        TextField timeField = new TextField();
        timeField.setPromptText("Time (HH:MM)");
        TextField descField = new TextField();
        descField.setPromptText("Description");
        
        grid.add(new Label("Patient ID:"), 0, 0);
        grid.add(patientIdField, 1, 0);
        grid.add(new Label("Doctor ID:"), 0, 1);
        grid.add(doctorIdField, 1, 1);
        grid.add(new Label("Date:"), 0, 2);
        grid.add(dateField, 1, 2);
        grid.add(new Label("Time:"), 0, 3);
        grid.add(timeField, 1, 3);
        grid.add(new Label("Description:"), 0, 4);
        grid.add(descField, 1, 4);
        
        dialog.getDialogPane().setContent(grid);
        
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                try {
                    return ApiService.addAppointment(
                        patientIdField.getText(),
                        doctorIdField.getText(),
                        dateField.getText(),
                        timeField.getText(),
                        descField.getText()
                    );
                } catch (Exception e) {
                    showError("Error adding appointment: " + e.getMessage());
                    return null;
                }
            }
            return null;
        });
        
        dialog.showAndWait().ifPresent(appointment -> {
            if (appointment != null) {
                loadAppointments();
                showInfo("Appointment scheduled successfully!");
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
