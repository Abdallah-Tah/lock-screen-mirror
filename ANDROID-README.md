# Lock Screen Mirror - Android Version

Transform your Android device with an elegant lock screen camera mirror! This app creates a beautiful iPhone-style lock screen overlay with instant camera access.

## 📱 Features

- **iPhone-Style Lock Screen**: Authentic mobile UI with status bar, notifications, and smooth animations
- **Instant Camera Mirror**: Press and hold the camera button to see yourself in a circular mirror
- **Desktop Shortcut**: Create a quick launch shortcut that instantly enables the lock screen overlay
- **Real-time Camera Feed**: Front-facing camera with mirrored effect for natural selfie viewing
- **Permission Management**: Smart permission handling for camera and overlay access
- **Background Service**: Runs as a foreground service with proper notifications

## 🚀 Installation

### Option 1: Automated Installation (Recommended)

**For Windows:**
```bash
# Run the installation script
install-android.bat
```

**For Linux/Mac:**
```bash
# Make script executable and run
chmod +x install-android.sh
./install-android.sh
```

### Option 2: Manual Installation

1. **Prerequisites:**
   - Android SDK with API level 24+ (Android 7.0)
   - Android device with USB debugging enabled
   - ADB (Android Debug Bridge) installed

2. **Build the APK:**
   ```bash
   cd android
   ./gradlew assembleDebug
   ```

3. **Install on Device:**
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

## 🔧 Usage

### First Time Setup

1. **Launch the App**: Open "Lock Screen Mirror" from your app drawer
2. **Grant Permissions**: 
   - Camera permission (required for mirror functionality)
   - Overlay permission (required for lock screen overlay)
3. **Test Preview**: Tap "Preview Lock Screen" to see how it will look
4. **Create Shortcut**: Tap "Create Desktop Shortcut" to add quick launch icon
5. **Enable Service**: Tap "Enable Lock Screen Mirror" to start the overlay

### Using the Lock Screen Mirror

1. **Activate**: Use the desktop shortcut or enable from the main app
2. **Camera Mirror**: Press and hold the camera button (bottom right) to see yourself
3. **Quick Controls**: Access flashlight and control center buttons
4. **Dismiss**: Swipe up or tap anywhere to close the overlay

## 🛠️ Technical Details

### Architecture
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Camera**: CameraX API
- **Permissions**: Accompanist Permissions
- **Build System**: Gradle with Android Plugin

### Key Components

- `MainActivity.kt`: Main app interface and permission management
- `QuickLaunchActivity.kt`: Direct shortcut launcher with permission checks
- `LockScreenOverlay.kt`: Main lock screen UI with camera integration
- `LockScreenOverlayService.kt`: Background service for persistent overlay
- `CameraMirrorView.kt`: Real-time camera feed with circular clipping

### Permissions Required

```xml
<uses-permission android:name="android.permission.CAMERA" />
<uses-permission android:name="android.permission.SYSTEM_ALERT_WINDOW" />
<uses-permission android:name="android.permission.WAKE_LOCK" />
```

## 📋 Project Structure

```
android/
├── app/
│   ├── build.gradle                 # App module configuration
│   ├── src/main/
│   │   ├── AndroidManifest.xml      # App permissions and components
│   │   ├── java/com/example/lockscreenmirror/
│   │   │   ├── MainActivity.kt      # Main app activity
│   │   │   ├── QuickLaunchActivity.kt # Shortcut launcher
│   │   │   ├── MainScreen.kt        # Main UI screen
│   │   │   ├── LockScreenPreview.kt # Preview functionality
│   │   │   ├── LockScreenOverlay.kt # Lock screen overlay UI
│   │   │   ├── LockScreenOverlayService.kt # Background service
│   │   │   └── ui/theme/            # Material Design theme
│   │   └── res/                     # Android resources
│   └── proguard-rules.pro           # Code obfuscation rules
├── build.gradle.kts                 # Project build configuration
├── settings.gradle.kts              # Project settings
└── gradle.properties               # Gradle properties
```

## 🔍 Development

### Building from Source

1. **Clone Repository:**
   ```bash
   git clone <repository-url>
   cd lock-screen-mirror/android
   ```

2. **Open in Android Studio:**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Choose the `android` directory

3. **Build and Run:**
   - Connect Android device or start emulator
   - Click "Run" or press Ctrl+R

### Debugging

- **Enable USB Debugging** on your device
- **Check ADB Connection**: `adb devices`
- **View Logs**: `adb logcat | grep LockScreenMirror`
- **Install Debug APK**: Located in `app/build/outputs/apk/debug/`

## ⚠️ Requirements

- **Android Version**: 7.0 (API level 24) or higher
- **Camera**: Front-facing camera required
- **Storage**: ~10MB for app installation
- **RAM**: Minimal impact, efficient camera handling

## 🔧 Troubleshooting

### Common Issues

**Camera Not Working:**
- Ensure camera permission is granted
- Check if other apps are using the camera
- Restart the app if camera appears frozen

**Overlay Not Showing:**
- Grant overlay permission in Settings > Apps > Lock Screen Mirror
- Ensure the service is running (check notifications)
- Try restarting the app

**Shortcut Not Creating:**
- Requires Android 7.1+ for dynamic shortcuts
- Check if launcher supports shortcut pinning
- Try creating from main app instead

**Permission Denied:**
- Go to Settings > Apps > Lock Screen Mirror > Permissions
- Enable Camera and Display over other apps
- Restart the app after granting permissions

### Performance Tips

- **Close Other Camera Apps** before using
- **Ensure Good Lighting** for better camera quality
- **Keep App Updated** for latest optimizations
- **Restart Device** if experiencing issues

## 🔒 Privacy & Security

- **No Data Collection**: App doesn't collect or transmit any personal data
- **Local Processing**: Camera feed is processed entirely on device
- **No Network Access**: App works completely offline
- **Permission Control**: You maintain full control over camera and overlay permissions

## 📞 Support

For issues, feature requests, or contributions, please visit our repository or contact the development team.

---

**Enjoy your new iPhone-style lock screen with instant camera mirror! 📸✨**