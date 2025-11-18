package org.example;

public class LockScreenConfig {

    // Camera Settings
    public static final int CAMERA_SIZE = 240;
    public static final int CAMERA_FPS = 30;
    public static final boolean MIRROR_EFFECT = true;

    // UI Color Values (RGBA)
    public static final double[] BACKGROUND_COLOR = { 0.1, 0.1, 0.2, 0.95 };
    public static final double[] CAMERA_BORDER_COLOR = { 1, 1, 1, 0.3 };
    public static final double[] BUTTON_BACKGROUND = { 1, 1, 1, 0.1 };
    public static final double[] BUTTON_BORDER = { 1, 1, 1, 0.3 };
    public static final double[] BUTTON_HOVER_BACKGROUND = { 1, 1, 1, 0.2 };
    public static final double[] BUTTON_HOVER_BORDER = { 1, 1, 1, 0.5 };
    public static final double[] TEXT_COLOR = { 1, 1, 1, 1 };
    public static final double[] DATE_TEXT_COLOR = { 1, 1, 1, 0.8 };

    // Font Sizes
    public static final double TIME_FONT_SIZE = 72;
    public static final double DATE_FONT_SIZE = 24;
    public static final double BUTTON_FONT_SIZE = 16;

    // Layout
    public static final double MAIN_SPACING = 30;
    public static final double TIME_SPACING = 10;
    public static final double BUTTON_WIDTH = 250;
    public static final double BUTTON_HEIGHT = 50;
    public static final double BORDER_RADIUS = 25;

    // Time Format
    public static final String TIME_FORMAT = "HH:mm";
    public static final String DATE_FORMAT = "EEEE, MMMM d";

    // Camera Quality Settings
    public static final int MIN_CAMERA_WIDTH = 320;
    public static final int MIN_CAMERA_HEIGHT = 240;

    // Performance Settings
    public static final long TIME_UPDATE_INTERVAL_MS = 1000;
    public static final long CAMERA_FRAME_INTERVAL_MS = 1000 / CAMERA_FPS;
}