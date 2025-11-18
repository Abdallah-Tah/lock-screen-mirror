package org.example;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LockScreenMirror extends Application {

    private CameraView cameraView;
    private Label timeLabel;
    private Label dateLabel;
    private Stage primaryStage;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;

        // Initialize camera view
        cameraView = new CameraView();

        // Create the lock screen UI
        VBox root = createLockScreenUI();

        // Configure the stage for full-screen lock screen
        configureStage(primaryStage, root);

        // Start updating time
        startTimeUpdater();

        primaryStage.show();

        // Start camera after stage is shown
        cameraView.startCamera();
    }

    private VBox createLockScreenUI() {
        VBox root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setSpacing(30);
        root.setPadding(new Insets(50));

        // Create gradient background
        BackgroundFill backgroundFill = new BackgroundFill(
                Color.color(0.1, 0.1, 0.2, 0.95),
                CornerRadii.EMPTY,
                Insets.EMPTY);
        root.setBackground(new Background(backgroundFill));

        // Add camera view at the top
        StackPane cameraContainer = createCameraContainer();

        // Create time display
        VBox timeContainer = createTimeDisplay();

        // Create unlock button
        Button unlockButton = createUnlockButton();

        // Add spacers to center content
        Region topSpacer = new Region();
        VBox.setVgrow(topSpacer, Priority.ALWAYS);

        Region bottomSpacer = new Region();
        VBox.setVgrow(bottomSpacer, Priority.ALWAYS);

        root.getChildren().addAll(
                topSpacer,
                cameraContainer,
                timeContainer,
                unlockButton,
                bottomSpacer);

        return root;
    }

    private StackPane createCameraContainer() {
        StackPane container = new StackPane();
        container.setAlignment(Pos.CENTER);

        // Create circular background
        Circle backgroundCircle = new Circle(100);
        backgroundCircle.setFill(Color.color(1, 1, 1, 0.1));
        backgroundCircle.setStroke(Color.color(1, 1, 1, 0.3));
        backgroundCircle.setStrokeWidth(2);

        // Add camera view
        StackPane cameraPane = cameraView.getCameraPane();

        container.getChildren().addAll(backgroundCircle, cameraPane);

        return container;
    }

    private VBox createTimeDisplay() {
        VBox timeContainer = new VBox();
        timeContainer.setAlignment(Pos.CENTER);
        timeContainer.setSpacing(10);

        timeLabel = new Label();
        timeLabel.setFont(Font.font("System", FontWeight.LIGHT, 72));
        timeLabel.setTextFill(Color.WHITE);

        dateLabel = new Label();
        dateLabel.setFont(Font.font("System", FontWeight.NORMAL, 24));
        dateLabel.setTextFill(Color.color(1, 1, 1, 0.8));

        timeContainer.getChildren().addAll(timeLabel, dateLabel);

        return timeContainer;
    }

    private Button createUnlockButton() {
        Button unlockButton = new Button("Slide to Unlock");
        unlockButton.setPrefWidth(250);
        unlockButton.setPrefHeight(50);
        unlockButton.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.1);" +
                        "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                        "-fx-border-width: 1px;" +
                        "-fx-border-radius: 25px;" +
                        "-fx-background-radius: 25px;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 16px;");

        unlockButton.setOnAction(e -> unlock());

        // Add hover effect
        unlockButton.setOnMouseEntered(e -> {
            unlockButton.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.2);" +
                            "-fx-border-color: rgba(255, 255, 255, 0.5);" +
                            "-fx-border-width: 1px;" +
                            "-fx-border-radius: 25px;" +
                            "-fx-background-radius: 25px;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 16px;");
        });

        unlockButton.setOnMouseExited(e -> {
            unlockButton.setStyle(
                    "-fx-background-color: rgba(255, 255, 255, 0.1);" +
                            "-fx-border-color: rgba(255, 255, 255, 0.3);" +
                            "-fx-border-width: 1px;" +
                            "-fx-border-radius: 25px;" +
                            "-fx-background-radius: 25px;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 16px;");
        });

        return unlockButton;
    }

    private void configureStage(Stage stage, VBox root) {
        Scene scene = new Scene(root);

        stage.setTitle("Lock Screen Mirror");
        stage.setScene(scene);
        stage.initStyle(StageStyle.UNDECORATED);
        stage.setAlwaysOnTop(true);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");

        // Make it cover the entire screen
        Screen screen = Screen.getPrimary();
        stage.setX(screen.getVisualBounds().getMinX());
        stage.setY(screen.getVisualBounds().getMinY());
        stage.setWidth(screen.getVisualBounds().getWidth());
        stage.setHeight(screen.getVisualBounds().getHeight());

        // Handle close events
        stage.setOnCloseRequest(e -> {
            cameraView.stopCamera();
            Platform.exit();
        });
    }

    private void startTimeUpdater() {
        Thread timeThread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                Platform.runLater(this::updateTime);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        timeThread.setDaemon(true);
        timeThread.start();
    }

    private void updateTime() {
        LocalDateTime now = LocalDateTime.now();
        timeLabel.setText(now.format(DateTimeFormatter.ofPattern("HH:mm")));
        dateLabel.setText(now.format(DateTimeFormatter.ofPattern("EEEE, MMMM d")));
    }

    private void unlock() {
        cameraView.stopCamera();
        primaryStage.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}