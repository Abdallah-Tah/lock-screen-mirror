# Lock Screen Mirror

A JavaFX application that creates a mobile-style lock screen overlay with a live front-camera feed displayed in a circular shape, featuring authentic mobile UI elements.

## Features

- **📱 Mobile-Style Interface** - Authentic Android/iOS lock screen design
- **📋 Status Bar** - Top status bar with time, signal, WiFi, and battery indicators  
- **📸 Live Camera Feed** - Front-facing camera in a circular, mirror-style view with enhanced styling
- **🕐 Real-Time Clock** - Large, thin typography for time display with date
- **🔔 Notification Preview** - Realistic notification card with app info
- **⚡ Quick Controls** - Bottom quick access buttons for flashlight and camera
- **🎨 Modern Design** - Dark theme with subtle gradients and glass morphism effects
- **🔓 Swipe to Unlock** - Mobile-style unlock indicator with home bar

## Requirements

- Java 11 or higher
- A working webcam/front-facing camera
- JavaFX runtime (automatically handled by Gradle)

## Building and Running

### Using Gradle (Recommended)

```bash
# Build the project
./gradlew build

# Run the application
./gradlew run
```

### Quick Start Scripts

**Windows:**
```bash
run.bat
```

**Linux/Mac:**
```bash
./run.sh
```

### Using IDE

1. Import the project in IntelliJ IDEA or Eclipse
2. Make sure JavaFX is configured
3. Run the `LockScreenMirror.main()` method

## Mobile-Style UI Elements

### Status Bar
- **Time Display** - Current time in top-left
- **System Indicators** - Signal strength, WiFi, and battery status
- **Authentic Mobile Layout** - Matches real mobile device status bars

### Main Interface
- **Circular Camera View** - 240px circular mirror with subtle border and glow effects
- **Large Time Display** - Ultra-thin font weight for modern mobile appearance
- **Date Display** - Clean secondary text below main time

### Notification Area
- **Preview Card** - Glassmorphism notification card with app icon and text
- **Realistic Content** - Shows app name, timestamp, and notification message
- **Proper Spacing** - Mobile-optimized padding and margins

### Quick Controls
- **Bottom Shortcuts** - Flashlight and camera quick access
- **Circular Icons** - Touch-friendly circular button design
- **Hover Effects** - Interactive feedback for better UX

## Project Structure

```
src/main/java/org/example/
├── Main.java              # Entry point
├── LockScreenMirror.java  # Main JavaFX application with mobile UI
├── CameraView.java        # Enhanced camera handling
└── LockScreenConfig.java  # Configuration constants
```

## Key Components

### LockScreenMirror.java
- Main application class extending JavaFX Application
- Creates full-screen lock screen interface
- Manages UI layout and styling
- Handles time display and updates

### CameraView.java
- Handles webcam initialization and streaming
- Processes camera feed for mirror effect
- Creates circular clipped view
- Manages camera lifecycle (start/stop)

## Camera Features

- **Automatic camera detection** - Uses default system camera
- **Mirror effect** - Horizontally flips the image for natural mirror appearance
- **Circular clipping** - Shows camera feed in a perfect circle
- **High-quality rendering** - Smooth, anti-aliased display
- **Fallback placeholder** - Shows camera icon if no camera is available

## Customization

You can customize various aspects:

- **Camera size**: Modify `CAMERA_SIZE` constant in `CameraView.java`
- **Colors**: Adjust gradient and UI colors in `LockScreenMirror.java`
- **Fonts**: Change time/date font styles and sizes
- **Layout**: Modify spacing and positioning of UI elements

## Troubleshooting

### Camera Issues
- Ensure camera permissions are granted
- Close other applications using the camera
- Check if camera drivers are installed

### JavaFX Issues
- Make sure you have Java 11+ with JavaFX support
- Try running with `--module-path` and `--add-modules` if needed

### Performance Issues
- Lower camera resolution by modifying `findOptimalSize()` method
- Reduce frame rate by increasing sleep time in camera thread

## License

MIT License - feel free to use and modify for your projects.