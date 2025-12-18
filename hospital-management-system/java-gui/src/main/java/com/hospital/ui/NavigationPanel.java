package com.hospital.ui;

import com.hospital.services.ApiService;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

public class NavigationPanel extends VBox {
    private ComboBox<String> fromBox;
    private ComboBox<String> toBox;
    private TextArea resultArea;
    
    public NavigationPanel() {
        setPadding(new Insets(30));
        setSpacing(20);
        setStyle("-fx-background-color: transparent;");
        
        Label titleLabel = new Label("🧭 Hospital Navigation (Dijkstra's Algorithm)");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 32));
        titleLabel.setTextFill(Color.rgb(88, 28, 135));
        
        Label infoLabel = new Label("Find the shortest path between hospital locations");
        infoLabel.setFont(Font.font("System", 16));
        infoLabel.setTextFill(Color.rgb(100, 100, 100));
        
        // Input Container
        VBox inputContainer = new VBox(15);
        inputContainer.setPadding(new Insets(20));
        inputContainer.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);");
        inputContainer.setMaxWidth(600);
        
        Label fromLabel = new Label("From Location:");
        fromLabel.setFont(Font.font("System", FontWeight.BOLD, 14));
        
        fromBox = new ComboBox<>();
        fromBox.getItems().addAll(
            "Reception", "Emergency", "ICU", "Ward-A", "Ward-B", "Ward-C",
            "OT-1", "OT-2", "Lab", "Radiology", "Pharmacy", "Waiting-Area"
        );
        fromBox.setPromptText("Select starting location");
        fromBox.setMaxWidth(Double.MAX_VALUE);
        fromBox.setStyle("-fx-font-size: 14;");
        
        Label toLabel = new Label("To Location:");
        toLabel.setFont(Font.font("System", FontWeight.BOLD, 14));
        
        toBox = new ComboBox<>();
        toBox.getItems().addAll(
            "Reception", "Emergency", "ICU", "Ward-A", "Ward-B", "Ward-C",
            "OT-1", "OT-2", "Lab", "Radiology", "Pharmacy", "Waiting-Area"
        );
        toBox.setPromptText("Select destination");
        toBox.setMaxWidth(Double.MAX_VALUE);
        toBox.setStyle("-fx-font-size: 14;");
        
        Button findPathBtn = createStyledButton("Find Shortest Path", "#f59e0b", "#eab308");
        findPathBtn.setMaxWidth(Double.MAX_VALUE);
        findPathBtn.setOnAction(e -> findPath());
        
        inputContainer.getChildren().addAll(fromLabel, fromBox, toLabel, toBox, findPathBtn);
        
        // Result Container
        VBox resultContainer = new VBox(10);
        resultContainer.setPadding(new Insets(20));
        resultContainer.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);");
        
        Label resultLabel = new Label("Route:");
        resultLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
        
        resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPrefHeight(300);
        resultArea.setWrapText(true);
        resultArea.setStyle("-fx-font-size: 14; -fx-font-family: 'Consolas';");
        resultArea.setText("Select locations and click 'Find Shortest Path' to navigate.");
        
        resultContainer.getChildren().addAll(resultLabel, resultArea);
        VBox.setVgrow(resultContainer, Priority.ALWAYS);
        
        HBox mainContainer = new HBox(20);
        mainContainer.setAlignment(Pos.TOP_CENTER);
        mainContainer.getChildren().addAll(inputContainer, resultContainer);
        HBox.setHgrow(resultContainer, Priority.ALWAYS);
        
        getChildren().addAll(titleLabel, infoLabel, mainContainer);
    }
    
    private void findPath() {
        String from = fromBox.getValue();
        String to = toBox.getValue();
        
        if (from == null || to == null) {
            resultArea.setText("⚠️ Please select both starting and destination locations.");
            return;
        }
        
        if (from.equals(to)) {
            resultArea.setText("ℹ️ You are already at the destination!");
            return;
        }
        
        resultArea.setText("🔍 Finding shortest path...");
        
        new Thread(() -> {
            try {
                List<String> path = ApiService.getShortestPath(from, to);
                Platform.runLater(() -> {
                    if (path == null || path.isEmpty()) {
                        resultArea.setText("❌ No path found between these locations.");
                    } else {
                        StringBuilder result = new StringBuilder();
                        result.append("✅ Shortest Path Found!\n\n");
                        result.append(String.format("From: %s\nTo: %s\n\n", from, to));
                        result.append("Route:\n");
                        for (int i = 0; i < path.size(); i++) {
                            result.append(String.format("%d. %s\n", i + 1, path.get(i)));
                            if (i < path.size() - 1) {
                                result.append("   ↓\n");
                            }
                        }
                        result.append(String.format("\nTotal stops: %d", path.size()));
                        resultArea.setText(result.toString());
                    }
                });
            } catch (Exception e) {
                Platform.runLater(() -> {
                    resultArea.setText("❌ Error finding path: " + e.getMessage() + 
                        "\n\nMake sure the C++ backend is running on port 8080.");
                });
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
            "-fx-padding: 12 24; " +
            "-fx-cursor: hand;",
            color1, color2
        ));
        return btn;
    }
}
