package org.example;

import com.github.sarxos.webcam.Webcam;
import javafx.application.Platform;
import javafx.embed.swing.SwingFXUtils;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.concurrent.atomic.AtomicBoolean;

public class CameraView {

    private Webcam webcam;
    private ImageView cameraImageView;
    private StackPane cameraPane;
    private Thread cameraThread;
    private final AtomicBoolean running = new AtomicBoolean(false);

    private static final int CAMERA_SIZE = 240; // Diameter of the circular camera view

    public CameraView() {
        initializeUI();
    }

    public void initializeCamera() {
        // Setup camera without starting it
        try {
            webcam = Webcam.getDefault();
            if (webcam == null) {
                System.err.println("No webcam found!");
                setPlaceholderImage();
                return;
            }

            // Set camera resolution
            Dimension[] sizes = webcam.getViewSizes();
            Dimension optimalSize = findOptimalSize(sizes);
            webcam.setViewSize(optimalSize);

            // Don't open yet - wait for user interaction
            setPlaceholderImage();
        } catch (Exception e) {
            System.err.println("Error initializing camera: " + e.getMessage());
            setPlaceholderImage();
        }
    }

    private void initializeUI() {
        cameraPane = new StackPane();
        cameraPane.setAlignment(Pos.CENTER);
        cameraPane.setPrefSize(CAMERA_SIZE, CAMERA_SIZE);
        cameraPane.setMaxSize(CAMERA_SIZE, CAMERA_SIZE);

        // Create circular clip for the camera view
        Circle clip = new Circle(CAMERA_SIZE / 2.0);

        cameraImageView = new ImageView();
        cameraImageView.setFitWidth(CAMERA_SIZE);
        cameraImageView.setFitHeight(CAMERA_SIZE);
        cameraImageView.setPreserveRatio(false);
        cameraImageView.setSmooth(true);
        cameraImageView.setClip(clip);

        cameraPane.getChildren().add(cameraImageView);

        // Add a subtle border with mobile-style glow
        Circle border = new Circle(CAMERA_SIZE / 2.0);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.color(1, 1, 1, 0.2));
        border.setStrokeWidth(1.5);
        cameraPane.getChildren().add(border);

        // Add inner shadow effect
        Circle innerShadow = new Circle(CAMERA_SIZE / 2.0 - 3);
        innerShadow.setFill(Color.TRANSPARENT);
        innerShadow.setStroke(Color.color(0, 0, 0, 0.1));
        innerShadow.setStrokeWidth(1);
        cameraPane.getChildren().add(innerShadow);
    }

    public void startCamera() {
        if (running.get() || webcam == null) {
            return;
        }

        try {
            if (!webcam.isOpen()) {
                webcam.open();
            }
            running.set(true);
            startCameraThread();
        } catch (Exception e) {
            System.err.println("Error starting camera: " + e.getMessage());
            setPlaceholderImage();
        }
    }

    private Dimension findOptimalSize(Dimension[] sizes) {
        // Prefer square or close to square aspect ratios for better circular display
        Dimension optimal = sizes[0];
        double bestRatio = Double.MAX_VALUE;

        for (Dimension size : sizes) {
            double ratio = Math.abs(1.0 - (double) size.width / size.height);
            if (ratio < bestRatio && size.width >= 320 && size.height >= 240) {
                bestRatio = ratio;
                optimal = size;
            }
        }

        return optimal;
    }

    private void startCameraThread() {
        cameraThread = new Thread(() -> {
            while (running.get() && webcam != null && webcam.isOpen()) {
                try {
                    BufferedImage image = webcam.getImage();
                    if (image != null) {
                        // Process the image for mirror effect and circular display
                        BufferedImage processedImage = processImage(image);

                        Platform.runLater(() -> {
                            Image fxImage = SwingFXUtils.toFXImage(processedImage, null);
                            cameraImageView.setImage(fxImage);
                        });
                    }

                    Thread.sleep(33); // ~30 FPS

                } catch (InterruptedException e) {
                    break;
                } catch (Exception e) {
                    System.err.println("Error capturing camera frame: " + e.getMessage());
                }
            }
        });

        cameraThread.setDaemon(true);
        cameraThread.start();
    }

    private BufferedImage processImage(BufferedImage originalImage) {
        int size = Math.min(originalImage.getWidth(), originalImage.getHeight());

        // Create a square image from the center of the original
        BufferedImage squareImage = new BufferedImage(size, size, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = squareImage.createGraphics();

        // Enable high-quality rendering
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Calculate position to center the image
        int x = (originalImage.getWidth() - size) / 2;
        int y = (originalImage.getHeight() - size) / 2;

        // Draw the centered square portion
        g2d.drawImage(originalImage, 0, 0, size, size, x, y, x + size, y + size, null);

        // Create mirror effect (flip horizontally for natural mirror appearance)
        BufferedImage mirroredImage = new BufferedImage(size, size, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2dMirror = mirroredImage.createGraphics();
        g2dMirror.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2dMirror.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2dMirror.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Flip horizontally
        g2dMirror.drawImage(squareImage, size, 0, 0, size, 0, 0, size, size, null);

        g2d.dispose();
        g2dMirror.dispose();

        return mirroredImage;
    }

    private void setPlaceholderImage() {
        Platform.runLater(() -> {
            // Create a simple placeholder image
            BufferedImage placeholder = new BufferedImage(CAMERA_SIZE, CAMERA_SIZE, BufferedImage.TYPE_INT_RGB);
            Graphics2D g2d = placeholder.createGraphics();

            // Fill with dark mobile-style background
            g2d.setColor(new java.awt.Color(25, 25, 35));
            g2d.fillRect(0, 0, CAMERA_SIZE, CAMERA_SIZE);

            // Draw modern camera icon
            g2d.setColor(new java.awt.Color(120, 120, 140));
            g2d.setFont(new java.awt.Font("System", java.awt.Font.PLAIN, 32));
            FontMetrics fm = g2d.getFontMetrics();
            String text = "📷";
            int textX = (CAMERA_SIZE - fm.stringWidth(text)) / 2;
            int textY = (CAMERA_SIZE + fm.getAscent()) / 2;
            g2d.drawString(text, textX, textY);

            g2d.dispose();

            Image fxImage = SwingFXUtils.toFXImage(placeholder, null);
            cameraImageView.setImage(fxImage);
        });
    }

    public void stopCamera() {
        running.set(false);

        if (cameraThread != null && cameraThread.isAlive()) {
            cameraThread.interrupt();
            try {
                cameraThread.join(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        if (webcam != null && webcam.isOpen()) {
            try {
                webcam.close();
            } catch (Exception e) {
                System.err.println("Error closing webcam: " + e.getMessage());
            }
        }
    }

    public StackPane getCameraPane() {
        return cameraPane;
    }
}