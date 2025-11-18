package org.example;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LockScreenMirror extends Application {

    private CameraView cameraView;
    private Label timeLabel;
    private Label dateLabel;
    private Stage primaryStage;
    private StackPane cameraContainer;
    private boolean isCameraMirrorVisible = false;
    private VBox mainContainer;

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

        // Initialize camera but don't start it automatically
        // Camera will start when shortcut button is pressed
        cameraView.initializeCamera();
    }

    private VBox createLockScreenUI() {
        VBox root = new VBox();
        root.setAlignment(Pos.TOP_CENTER);
        root.setSpacing(0);
        root.setPadding(new Insets(0));

        // Create dark mobile-style background with subtle gradient
        BackgroundFill backgroundFill = new BackgroundFill(
                Color.color(0.02, 0.02, 0.05, 1.0),
                CornerRadii.EMPTY,
                Insets.EMPTY);
        root.setBackground(new Background(backgroundFill));

        // Create status bar (top bar with time, battery, etc.)
        HBox statusBar = createStatusBar();

        // Create main content container
        VBox mainContainer = new VBox();
        mainContainer.setAlignment(Pos.CENTER);
        mainContainer.setSpacing(0);
        mainContainer.setPrefWidth(400);
        mainContainer.setMaxWidth(400);

        // Add spacer for proper positioning
        Region topSpacer = new Region();
        topSpacer.setPrefHeight(80);

        // Add camera view (initially hidden)
        cameraContainer = createCameraContainer();
        cameraContainer.setVisible(false);
        cameraContainer.setOpacity(0);

        // Add medium spacer between camera and time
        Region mediumSpacer = new Region();
        mediumSpacer.setPrefHeight(40);

        // Create main time display
        VBox timeContainer = createTimeDisplay();

        // Create notification preview area
        VBox notificationArea = createNotificationArea();

        // Add spacer before unlock section
        Region beforeUnlockSpacer = new Region();
        VBox.setVgrow(beforeUnlockSpacer, Priority.ALWAYS);

        // Create unlock section
        VBox unlockSection = createUnlockSection();

        // Create camera shortcut button (bottom-left like iPhone)
        StackPane cameraShortcut = createCameraShortcutButton();

        // Add bottom spacer
        Region bottomSpacer = new Region();
        bottomSpacer.setPrefHeight(30);

        mainContainer.getChildren().addAll(
                cameraContainer,
                timeContainer,
                notificationArea);

        root.getChildren().addAll(
                statusBar,
                topSpacer,
                mainContainer,
                beforeUnlockSpacer,
                unlockSection,
                cameraShortcut,
                bottomSpacer);

        return root;
    }

    private StackPane createCameraContainer() {
        StackPane container = new StackPane();
        container.setAlignment(Pos.CENTER);

        // Create outer glow effect
        Circle outerGlow = new Circle(140);
        outerGlow.setFill(Color.color(1, 1, 1, 0.02));
        outerGlow.setStroke(Color.TRANSPARENT);

        // Create main background circle
        Circle backgroundCircle = new Circle(125);
        backgroundCircle.setFill(Color.color(0.1, 0.1, 0.15, 0.8));
        backgroundCircle.setStroke(Color.color(1, 1, 1, 0.1));
        backgroundCircle.setStrokeWidth(1);

        // Add camera view
        StackPane cameraPane = cameraView.getCameraPane();

        container.getChildren().addAll(outerGlow, backgroundCircle, cameraPane);

        return container;
    }

    private VBox createTimeDisplay() {
        VBox timeContainer = new VBox();
        timeContainer.setAlignment(Pos.CENTER);
        timeContainer.setSpacing(5);

        timeLabel = new Label();
        timeLabel.setFont(Font.font("System", FontWeight.THIN, 85));
        timeLabel.setTextFill(Color.WHITE);
        timeLabel.setStyle("-fx-font-weight: 100;");

        dateLabel = new Label();
        dateLabel.setFont(Font.font("System", FontWeight.NORMAL, 18));
        dateLabel.setTextFill(Color.color(1, 1, 1, 0.7));
        dateLabel.setStyle("-fx-font-weight: 300;");

        timeContainer.getChildren().addAll(timeLabel, dateLabel);

        return timeContainer;
    }

    private VBox createUnlockSection() {
        VBox unlockSection = new VBox();
        unlockSection.setAlignment(Pos.CENTER);
        unlockSection.setSpacing(15);

        // Swipe up indicator
        Label swipeIndicator = new Label("⌃");
        swipeIndicator.setFont(Font.font("System", FontWeight.LIGHT, 24));
        swipeIndicator.setTextFill(Color.color(1, 1, 1, 0.6));
        swipeIndicator.setStyle("-fx-font-weight: 200;");

        // Unlock text
        Label unlockText = new Label("Swipe up to unlock");
        unlockText.setFont(Font.font("System", FontWeight.NORMAL, 16));
        unlockText.setTextFill(Color.color(1, 1, 1, 0.6));
        unlockText.setStyle("-fx-font-weight: 300;");

        // Home indicator line (like iOS)
        Region homeIndicator = new Region();
        homeIndicator.setPrefWidth(150);
        homeIndicator.setPrefHeight(4);
        homeIndicator.setStyle("-fx-background-color: rgba(255, 255, 255, 0.3); -fx-background-radius: 2px;");

        unlockSection.getChildren().addAll(swipeIndicator, unlockText, homeIndicator);

        // Add click handler for unlock
        unlockSection.setOnMouseClicked(e -> unlock());
        swipeIndicator.setOnMouseClicked(e -> unlock());
        unlockText.setOnMouseClicked(e -> unlock());
        homeIndicator.setOnMouseClicked(e -> unlock());

        // Add hover effect
        unlockSection.setOnMouseEntered(e -> {
            swipeIndicator.setTextFill(Color.WHITE);
            unlockText.setTextFill(Color.WHITE);
        });

        unlockSection.setOnMouseExited(e -> {
            swipeIndicator.setTextFill(Color.color(1, 1, 1, 0.6));
            unlockText.setTextFill(Color.color(1, 1, 1, 0.6));
        });

        return unlockSection;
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

    private HBox createStatusBar() {
        HBox statusBar = new HBox();
        statusBar.setAlignment(Pos.CENTER_LEFT);
        statusBar.setPadding(new Insets(8, 20, 8, 20));
        statusBar.setPrefHeight(35);
        statusBar.setSpacing(10);

        // Left side - Time
        Label statusTime = new Label();
        statusTime.setFont(Font.font("System", FontWeight.MEDIUM, 16));
        statusTime.setTextFill(Color.WHITE);
        LocalDateTime now = LocalDateTime.now();
        statusTime.setText(now.format(DateTimeFormatter.ofPattern("HH:mm")));

        // Spacer to push right elements to the right
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Right side - Battery and signal indicators
        HBox indicators = new HBox();
        indicators.setAlignment(Pos.CENTER_RIGHT);
        indicators.setSpacing(8);

        Label signal = new Label("•••"); // Signal dots
        signal.setFont(Font.font("System", FontWeight.BOLD, 14));
        signal.setTextFill(Color.WHITE);

        Label wifi = new Label("◐"); // WiFi symbol
        wifi.setFont(Font.font("System", FontWeight.BOLD, 16));
        wifi.setTextFill(Color.WHITE);

        Label battery = new Label("🔋"); // Battery symbol
        battery.setFont(Font.font("System", FontWeight.NORMAL, 16));
        battery.setTextFill(Color.WHITE);

        indicators.getChildren().addAll(signal, wifi, battery);
        statusBar.getChildren().addAll(statusTime, spacer, indicators);

        return statusBar;
    }

    private VBox createNotificationArea() {
        VBox notificationArea = new VBox();
        notificationArea.setAlignment(Pos.CENTER);
        notificationArea.setSpacing(10);
        notificationArea.setPadding(new Insets(20, 30, 20, 30));

        // Notification preview card
        VBox notificationCard = new VBox();
        notificationCard.setAlignment(Pos.CENTER_LEFT);
        notificationCard.setSpacing(5);
        notificationCard.setPadding(new Insets(15, 20, 15, 20));
        notificationCard.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.08);" +
                        "-fx-background-radius: 15px;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.3), 10, 0, 0, 2);");

        HBox notificationHeader = new HBox();
        notificationHeader.setAlignment(Pos.CENTER_LEFT);
        notificationHeader.setSpacing(10);

        Label appIcon = new Label("📱"); // Phone icon
        appIcon.setFont(Font.font("System", FontWeight.NORMAL, 18));

        Label appName = new Label("Lock Screen Mirror");
        appName.setFont(Font.font("System", FontWeight.MEDIUM, 14));
        appName.setTextFill(Color.WHITE);

        Region notifSpacer = new Region();
        HBox.setHgrow(notifSpacer, Priority.ALWAYS);

        Label time = new Label("now");
        time.setFont(Font.font("System", FontWeight.LIGHT, 12));
        time.setTextFill(Color.color(1, 1, 1, 0.7));

        notificationHeader.getChildren().addAll(appIcon, appName, notifSpacer, time);

        Label notificationText = new Label("Camera mirror is active");
        notificationText.setFont(Font.font("System", FontWeight.NORMAL, 14));
        notificationText.setTextFill(Color.color(1, 1, 1, 0.9));
        notificationText.setWrapText(true);

        notificationCard.getChildren().addAll(notificationHeader, notificationText);
        notificationArea.getChildren().add(notificationCard);

        return notificationArea;
    }

    private HBox createQuickControls() {
        HBox quickControls = new HBox();
        quickControls.setAlignment(Pos.CENTER);
        quickControls.setSpacing(40);
        quickControls.setPadding(new Insets(0, 50, 0, 50));

        // Flashlight control
        VBox flashlightControl = createQuickControl("🔦", "Flashlight");

        // Camera control
        VBox cameraControl = createQuickControl("📷", "Camera");

        quickControls.getChildren().addAll(flashlightControl, cameraControl);

        return quickControls;
    }

    private VBox createQuickControl(String icon, String label) {
        VBox control = new VBox();
        control.setAlignment(Pos.CENTER);
        control.setSpacing(5);

        Circle background = new Circle(30);
        background.setFill(Color.color(1, 1, 1, 0.1));
        background.setStroke(Color.color(1, 1, 1, 0.2));
        background.setStrokeWidth(1);

        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font("System", FontWeight.NORMAL, 20));
        iconLabel.setTextFill(Color.WHITE);

        StackPane iconContainer = new StackPane();
        iconContainer.getChildren().addAll(background, iconLabel);

        Label textLabel = new Label(label);
        textLabel.setFont(Font.font("System", FontWeight.NORMAL, 12));
        textLabel.setTextFill(Color.color(1, 1, 1, 0.7));

        control.getChildren().addAll(iconContainer, textLabel);

        // Add hover effect
        control.setOnMouseEntered(e -> {
            background.setFill(Color.color(1, 1, 1, 0.2));
            iconLabel.setTextFill(Color.WHITE);
        });

        control.setOnMouseExited(e -> {
            background.setFill(Color.color(1, 1, 1, 0.1));
            iconLabel.setTextFill(Color.WHITE);
        });

        return control;
    }

    private StackPane createCameraShortcutButton() {
        StackPane shortcutContainer = new StackPane();
        shortcutContainer.setAlignment(Pos.BOTTOM_LEFT);
        shortcutContainer.setPadding(new Insets(0, 0, 100, 50));

        // Camera shortcut button (like iPhone)
        Circle buttonBackground = new Circle(35);
        buttonBackground.setFill(Color.color(1, 1, 1, 0.15));
        buttonBackground.setStroke(Color.color(1, 1, 1, 0.3));
        buttonBackground.setStrokeWidth(1.5);

        Label cameraIcon = new Label("📷");
        cameraIcon.setFont(Font.font("System", FontWeight.NORMAL, 24));
        cameraIcon.setTextFill(Color.WHITE);

        StackPane shortcutButton = new StackPane();
        shortcutButton.getChildren().addAll(buttonBackground, cameraIcon);

        // Long press detection
        shortcutButton.setOnMousePressed(e -> {
            // Visual feedback for press
            ScaleTransition scaleDown = new ScaleTransition(Duration.millis(100), shortcutButton);
            scaleDown.setToX(0.9);
            scaleDown.setToY(0.9);
            scaleDown.play();

            buttonBackground.setFill(Color.color(1, 1, 1, 0.3));

            // Show camera mirror immediately on press
            showCameraMirror();
        });

        shortcutButton.setOnMouseReleased(e -> {
            // Reset visual feedback
            ScaleTransition scaleUp = new ScaleTransition(Duration.millis(100), shortcutButton);
            scaleUp.setToX(1.0);
            scaleUp.setToY(1.0);
            scaleUp.play();

            buttonBackground.setFill(Color.color(1, 1, 1, 0.15));

            // Hide camera mirror on release
            hideCameraMirror();
        });

        // Handle mouse exit (in case user drags out)
        shortcutButton.setOnMouseExited(e -> {
            ScaleTransition scaleUp = new ScaleTransition(Duration.millis(100), shortcutButton);
            scaleUp.setToX(1.0);
            scaleUp.setToY(1.0);
            scaleUp.play();

            buttonBackground.setFill(Color.color(1, 1, 1, 0.15));
            hideCameraMirror();
        });

        shortcutContainer.getChildren().add(shortcutButton);
        return shortcutContainer;
    }

    private void showCameraMirror() {
        if (!isCameraMirrorVisible) {
            isCameraMirrorVisible = true;
            cameraContainer.setVisible(true);

            // Smooth fade-in animation
            FadeTransition fadeIn = new FadeTransition(Duration.millis(200), cameraContainer);
            fadeIn.setFromValue(0);
            fadeIn.setToValue(1);
            fadeIn.play();

            // Scale animation for dramatic effect
            ScaleTransition scaleIn = new ScaleTransition(Duration.millis(300), cameraContainer);
            scaleIn.setFromX(0.3);
            scaleIn.setFromY(0.3);
            scaleIn.setToX(1.0);
            scaleIn.setToY(1.0);
            scaleIn.play();
        }
    }

    private void hideCameraMirror() {
        if (isCameraMirrorVisible) {
            isCameraMirrorVisible = false;

            // Smooth fade-out animation
            FadeTransition fadeOut = new FadeTransition(Duration.millis(200), cameraContainer);
            fadeOut.setFromValue(1);
            fadeOut.setToValue(0);
            fadeOut.setOnFinished(e -> cameraContainer.setVisible(false));
            fadeOut.play();

            // Scale animation
            ScaleTransition scaleOut = new ScaleTransition(Duration.millis(200), cameraContainer);
            scaleOut.setFromX(1.0);
            scaleOut.setFromY(1.0);
            scaleOut.setToX(0.3);
            scaleOut.setToY(0.3);
            scaleOut.play();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}