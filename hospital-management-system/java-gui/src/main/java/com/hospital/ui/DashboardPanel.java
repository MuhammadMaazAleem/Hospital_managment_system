package com.hospital.ui;

import com.hospital.models.Stats;
import com.hospital.services.ApiService;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class DashboardPanel extends VBox {
    
    public DashboardPanel() {
        setPadding(new Insets(30));
        setSpacing(25);
        setStyle("-fx-background-color: transparent;");
        
        // Title
        Label titleLabel = new Label("📊 Dashboard Overview");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 32));
        titleLabel.setTextFill(Color.rgb(88, 28, 135));
        
        // Stats Cards Container
        HBox statsContainer = new HBox(20);
        statsContainer.setAlignment(Pos.CENTER);
        
        // Load stats from API
        new Thread(() -> {
            try {
                Stats stats = ApiService.getStats();
                Platform.runLater(() -> {
                    VBox patientsCard = createStatCard("👥 Total Patients", String.valueOf(stats.getPatients()), "#9333ea", "#ec4899");
                    VBox doctorsCard = createStatCard("👨‍⚕️ Total Doctors", String.valueOf(stats.getDoctors()), "#3b82f6", "#06b6d4");
                    VBox appointmentsCard = createStatCard("📅 Appointments", String.valueOf(stats.getAppointments()), "#10b981", "#14b8a6");
                    VBox emergencyCard = createStatCard("🚨 Emergency Queue", String.valueOf(stats.getEmergencyQueue()), "#ef4444", "#f97316");
                    
                    statsContainer.getChildren().addAll(patientsCard, doctorsCard, appointmentsCard, emergencyCard);
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    Label errorLabel = new Label("⚠️ Unable to load statistics. Make sure the C++ backend is running on port 8080.");
                    errorLabel.setFont(Font.font("System", 16));
                    errorLabel.setTextFill(Color.RED);
                    statsContainer.getChildren().add(errorLabel);
                });
            }
        }).start();
        
        // Charts Section
        HBox chartsContainer = new HBox(30);
        chartsContainer.setAlignment(Pos.CENTER);
        chartsContainer.setPadding(new Insets(20, 0, 0, 0));
        
        // Pie Chart - Sample Data
        PieChart pieChart = createPieChart();
        pieChart.setTitle("Patient Gender Distribution");
        
        // Bar Chart - Sample Data
        BarChart<String, Number> barChart = createBarChart();
        barChart.setTitle("Appointments by Status");
        
        chartsContainer.getChildren().addAll(pieChart, barChart);
        
        getChildren().addAll(titleLabel, statsContainer, chartsContainer);
    }
    
    private VBox createStatCard(String title, String value, String color1, String color2) {
        VBox card = new VBox(10);
        card.setPrefSize(280, 140);
        card.setPadding(new Insets(25));
        card.setAlignment(Pos.CENTER_LEFT);
        card.setStyle(String.format(
            "-fx-background-color: linear-gradient(135deg, %s, %s); " +
            "-fx-background-radius: 20; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 15, 0, 0, 5);",
            color1, color2
        ));
        
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 18));
        titleLabel.setTextFill(Color.WHITE);
        
        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("System", FontWeight.BOLD, 48));
        valueLabel.setTextFill(Color.WHITE);
        
        card.getChildren().addAll(titleLabel, valueLabel);
        return card;
    }
    
    private PieChart createPieChart() {
        PieChart.Data slice1 = new PieChart.Data("Male", 520);
        PieChart.Data slice2 = new PieChart.Data("Female", 454);
        
        PieChart chart = new PieChart();
        chart.getData().addAll(slice1, slice2);
        chart.setPrefSize(450, 400);
        chart.setLegendVisible(true);
        chart.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);");
        
        return chart;
    }
    
    private BarChart<String, Number> createBarChart() {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Status");
        yAxis.setLabel("Count");
        
        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Appointments");
        series.getData().add(new XYChart.Data<>("Scheduled", 680));
        series.getData().add(new XYChart.Data<>("Completed", 245));
        series.getData().add(new XYChart.Data<>("Cancelled", 49));
        
        chart.getData().add(series);
        chart.setPrefSize(450, 400);
        chart.setLegendVisible(false);
        chart.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);");
        
        return chart;
    }
}
