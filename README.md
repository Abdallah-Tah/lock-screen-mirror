# Lock Screen Mirror

A JavaFX application that creates a lock screen overlay with a live front-camera feed displayed in a circular shape.

## Features

- **Full-screen lock screen overlay** - Covers the entire screen with a beautiful gradient background
- **Live camera feed** - Shows front-facing camera in a circular, mirror-style view
- **Real-time clock** - Displays current time and date
- **Smooth animations** - Professional-looking UI with hover effects
- **Easy unlock** - Click "Slide to Unlock" button to exit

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

### Using IDE

1. Import the project in IntelliJ IDEA or Eclipse
2. Make sure JavaFX is configured
3. Run the `LockScreenMirror.main()` method

## Project Structure

```
src/main/java/org/example/
├── Main.java              # Entry point
├── LockScreenMirror.java  # Main JavaFX application
└── CameraView.java        # Camera handling and circular display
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