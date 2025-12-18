package com.hospital;

import com.hospital.ui.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Main extends Application {
    private BorderPane root;
    private StackPane contentArea;
    private Button activeButton;

    @Override
    public void start(Stage primaryStage) {
        root = new BorderPane();
        
        // Create Sidebar
        VBox sidebar = createSidebar();
        root.setLeft(sidebar);
        
        // Create Main Content Area
        contentArea = new StackPane();
        contentArea.setStyle("-fx-background-color: linear-gradient(to bottom right, #f3e7ff, #fce7f3, #dbeafe);");
        root.setCenter(contentArea);
        
        // Load Dashboard by default
        loadDashboard();
        
        // Create Scene
        Scene scene = new Scene(root, 1400, 900);
        
        primaryStage.setTitle("🏥 HealthCare+ Hospital Management System");
        primaryStage.setScene(scene);
        primaryStage.setMaximized(true);
        primaryStage.show();
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(15);
        sidebar.setPrefWidth(280);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #4c1d95, #7e22ce, #a855f7);");
        
        // Logo/Header
        VBox header = new VBox(5);
        header.setAlignment(Pos.CENTER_LEFT);
        
        Label titleLabel = new Label("🏥 HealthCare+");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 28));
        titleLabel.setTextFill(Color.WHITE);
        
        Label subtitleLabel = new Label("Advanced Hospital System");
        subtitleLabel.setFont(Font.font("System", 12));
        subtitleLabel.setTextFill(Color.rgb(200, 200, 255));
        
        header.getChildren().addAll(titleLabel, subtitleLabel);
        
        Separator separator = new Separator();
        separator.setStyle("-fx-background-color: rgba(255,255,255,0.3);");
        
        // Menu Buttons
        Button dashboardBtn = createMenuButton("🏥 Dashboard", "#9333ea", "#ec4899");
        Button patientsBtn = createMenuButton("👥 Patients", "#3b82f6", "#06b6d4");
        Button doctorsBtn = createMenuButton("👨‍⚕️ Doctors", "#10b981", "#14b8a6");
        Button appointmentsBtn = createMenuButton("📅 Appointments", "#6366f1", "#a855f7");
        Button emergencyBtn = createMenuButton("🚨 Emergency Queue", "#ef4444", "#f97316");
        Button recordsBtn = createMenuButton("📋 Medical Records", "#06b6d4", "#3b82f6");
        Button navigationBtn = createMenuButton("🧭 Navigation", "#f59e0b", "#eab308");
        
        // Button Actions
        dashboardBtn.setOnAction(e -> { loadDashboard(); setActiveButton(dashboardBtn); });
        patientsBtn.setOnAction(e -> { loadPatients(); setActiveButton(patientsBtn); });
        doctorsBtn.setOnAction(e -> { loadDoctors(); setActiveButton(doctorsBtn); });
        appointmentsBtn.setOnAction(e -> { loadAppointments(); setActiveButton(appointmentsBtn); });
        emergencyBtn.setOnAction(e -> { loadEmergency(); setActiveButton(emergencyBtn); });
        recordsBtn.setOnAction(e -> { loadRecords(); setActiveButton(recordsBtn); });
        navigationBtn.setOnAction(e -> { loadNavigation(); setActiveButton(navigationBtn); });
        
        // Set Dashboard as active initially
        setActiveButton(dashboardBtn);
        
        sidebar.getChildren().addAll(
            header,
            separator,
            dashboardBtn,
            patientsBtn,
            doctorsBtn,
            appointmentsBtn,
            emergencyBtn,
            recordsBtn,
            navigationBtn
        );
        
        return sidebar;
    }

    private Button createMenuButton(String text, String color1, String color2) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setFont(Font.font("System", FontWeight.BOLD, 16));
        btn.setPadding(new Insets(15, 20, 15, 20));
        btn.setTextFill(Color.rgb(220, 220, 255));
        btn.setStyle("-fx-background-color: transparent; -fx-cursor: hand; -fx-background-radius: 12;");
        
        btn.setOnMouseEntered(e -> {
            if (btn != activeButton) {
                btn.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-cursor: hand; -fx-background-radius: 12;");
            }
        });
        
        btn.setOnMouseExited(e -> {
            if (btn != activeButton) {
                btn.setStyle("-fx-background-color: transparent; -fx-cursor: hand; -fx-background-radius: 12;");
            }
        });
        
        return btn;
    }

    private void setActiveButton(Button button) {
        if (activeButton != null) {
            activeButton.setStyle("-fx-background-color: transparent; -fx-cursor: hand; -fx-background-radius: 12;");
        }
        activeButton = button;
        activeButton.setStyle("-fx-background-color: linear-gradient(to right, #8b5cf6, #ec4899); -fx-cursor: hand; -fx-background-radius: 12;");
        activeButton.setTextFill(Color.WHITE);
    }

    private void loadDashboard() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new DashboardPanel());
    }

    private void loadPatients() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new PatientsPanel());
    }

    private void loadDoctors() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new DoctorsPanel());
    }

    private void loadAppointments() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new AppointmentsPanel());
    }

    private void loadEmergency() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new EmergencyPanel());
    }

    private void loadRecords() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new RecordsPanel());
    }

    private void loadNavigation() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new NavigationPanel());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
