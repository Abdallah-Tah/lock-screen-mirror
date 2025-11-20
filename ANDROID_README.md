# Android Lock Screen Mirror

A beautiful lock screen overlay app with iPhone-style camera mirror functionality for Android devices.

## Features

🎯 **iPhone-Style Interface**: Authentic mobile lock screen design with status bar, notifications, and smooth animations

📱 **Camera Mirror**: Press and hold the camera shortcut button to instantly see yourself in a circular mirror

🔒 **Lock Screen Overlay**: Creates a system overlay that appears over your regular lock screen

🎨 **Modern UI**: Built with Jetpack Compose and Material Design 3

⚡ **Real-time Camera**: Uses Camera2 API for smooth, low-latency front camera feed

## Screenshots

[Screenshots will show the lock screen interface with camera mirror functionality]

## Installation

### Option 1: Build from Source

1. **Prerequisites**:
   - Android Studio Arctic Fox or later
   - Android SDK 24+ (Android 7.0)
   - Kotlin support

2. **Clone and Build**:
   ```bash
   cd android/
   ./gradlew assembleDebug
   ```

3. **Install APK**:
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

### Option 2: Direct Install on Emulator

1. **Start Android Studio**
2. **Open the android/ folder** as an Android project
3. **Create/Start an Android Virtual Device (AVD)**:
   - API Level 24+ recommended
   - Include front camera support
4. **Run the app** from Android Studio (Shift+F10)

## Permissions

The app requires these permissions:

- **Camera**: To show the mirror view
- **System Alert Window**: To display overlay on lock screen
- **Wake Lock**: To keep screen active during mirror use

## Usage

1. **Launch the app** and grant required permissions
2. **Enable Lock Screen Mirror** - this will start the overlay service
3. **Lock your device** or use the preview mode
4. **Press and hold the camera button** (bottom right) to see your camera mirror
5. **Release to hide** the mirror

## Technical Details

### Architecture
- **Jetpack Compose** for modern declarative UI
- **Camera2 API** for camera access and processing
- **Foreground Service** for persistent overlay
- **Material Design 3** components and theming

### Performance
- Optimized camera preview with minimal latency
- Efficient memory management for continuous operation
- Smooth 60fps animations and transitions

## Development

### Project Structure
```
android/
├── app/
│   ├── src/main/java/com/example/lockscreenmirror/
│   │   ├── MainActivity.kt           # Main entry point
│   │   ├── MainScreen.kt            # Permission setup UI  
│   │   ├── LockScreenPreview.kt     # Preview mode
│   │   ├── LockScreenOverlay.kt     # Live overlay system
│   │   ├── LockScreenOverlayService.kt # Background service
│   │   └── ui/theme/                # Material Design theme
│   └── src/main/res/                # Resources and layouts
└── build.gradle                     # Dependencies and config
```

### Key Components

1. **MainActivity**: Handles permissions and app launch
2. **LockScreenOverlayService**: Manages system overlay window
3. **LockScreenOverlay**: The actual lock screen interface
4. **Camera Integration**: Real-time front camera processing

## Customization

### Themes and Colors
Edit `android/app/src/main/java/com/example/lockscreenmirror/ui/theme/Color.kt`:

```kotlin
val DarkBlue = Color(0xFF1a1a2e)      // Background
val MediumBlue = Color(0xFF16213e)    // Surface  
val LightBlue = Color(0xFF4a90e2)     // Accent
```

### Camera Settings
Modify camera behavior in `LockScreenOverlay.kt`:

```kotlin
// Change camera size
.size(200.dp)  // Mirror diameter

// Switch to back camera
CameraSelector.LENS_FACING_BACK
```

## Troubleshooting

### Common Issues

**Camera not working**: 
- Ensure device has front-facing camera
- Grant camera permission in system settings
- Test with physical device (emulator cameras may be limited)

**Overlay not appearing**:
- Grant "Display over other apps" permission
- Check if service is running in notification panel
- Restart the app and try again

**Performance issues**:
- Close unnecessary background apps
- Ensure device meets minimum requirements (Android 7.0+)
- Try reducing camera preview size

### Debugging

Enable debug mode in Android Studio:
```bash
adb logcat | grep "LockScreenMirror"
```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly on various devices
5. Submit a pull request

## License

MIT License - see LICENSE file for details

## Acknowledgments

- Inspired by iPhone lock screen camera shortcut
- Built with Android Jetpack Compose
- Camera functionality via Android Camera2 API