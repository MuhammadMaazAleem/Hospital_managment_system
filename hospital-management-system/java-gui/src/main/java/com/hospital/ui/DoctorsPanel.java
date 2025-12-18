package com.hospital.ui;

import com.hospital.models.Doctor;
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

public class DoctorsPanel extends VBox {
    private TableView<Doctor> table;
    private ObservableList<Doctor> doctorList;
    
    public DoctorsPanel() {
        setPadding(new Insets(30));
        setSpacing(20);
        setStyle("-fx-background-color: transparent;");
        
        // Title
        Label titleLabel = new Label("👨‍⚕️ Doctor Directory");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 32));
        titleLabel.setTextFill(Color.rgb(88, 28, 135));
        
        // Top Controls
        HBox topControls = new HBox(15);
        topControls.setAlignment(Pos.CENTER_LEFT);
        
        Button refreshBtn = createStyledButton("Refresh", "#10b981", "#14b8a6");
        refreshBtn.setOnAction(e -> loadDoctors());
        
        topControls.getChildren().add(refreshBtn);
        
        // Table
        table = new TableView<>();
        table.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);");
        
        TableColumn<Doctor, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setPrefWidth(80);
        
        TableColumn<Doctor, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(200);
        
        TableColumn<Doctor, String> specializationCol = new TableColumn<>("Specialization");
        specializationCol.setCellValueFactory(new PropertyValueFactory<>("specialization"));
        specializationCol.setPrefWidth(200);
        
        TableColumn<Doctor, String> organizationCol = new TableColumn<>("Organization");
        organizationCol.setCellValueFactory(new PropertyValueFactory<>("organization"));
        organizationCol.setPrefWidth(250);
        
        TableColumn<Doctor, String> cityCol = new TableColumn<>("City");
        cityCol.setCellValueFactory(new PropertyValueFactory<>("city"));
        cityCol.setPrefWidth(150);
        
        TableColumn<Doctor, String> stateCol = new TableColumn<>("State");
        stateCol.setCellValueFactory(new PropertyValueFactory<>("state"));
        stateCol.setPrefWidth(80);
        
        table.getColumns().addAll(idCol, nameCol, specializationCol, organizationCol, cityCol, stateCol);
        
        doctorList = FXCollections.observableArrayList();
        table.setItems(doctorList);
        
        VBox.setVgrow(table, Priority.ALWAYS);
        
        getChildren().addAll(titleLabel, topControls, table);
        
        // Load initial data
        loadDoctors();
    }
    
    private void loadDoctors() {
        new Thread(() -> {
            try {
                List<Doctor> doctors = ApiService.getDoctors();
                Platform.runLater(() -> {
                    doctorList.clear();
                    doctorList.addAll(doctors);
                });
            } catch (Exception e) {
                showError("Error loading doctors: " + e.getMessage());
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
