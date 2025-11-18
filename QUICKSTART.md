# Quick Start Guide - Lock Screen Mirror

## 🚀 How to Run

### Windows
```bash
run.bat
```

### Linux/Mac
```bash
./run.sh
```

### Manual (All platforms)
```bash
./gradlew run
```

## 🎯 What You'll See

1. **Full-screen overlay** - The application covers your entire screen
2. **Circular camera feed** - Your front-facing camera appears in a circle at the top
3. **Live clock** - Current time and date displayed in the center
4. **Unlock button** - Click "Slide to Unlock" to exit the application

## ⚙️ Customization

Edit `LockScreenConfig.java` to customize:
- Camera size and frame rate
- Colors and styling
- Font sizes
- Layout spacing
- Time/date formats

## 🔧 Troubleshooting

### No Camera Detected
- Check if camera is being used by another app
- Verify camera permissions
- Ensure camera drivers are installed

### JavaFX Issues
- Make sure you have Java 11+
- The project automatically handles JavaFX dependencies

### Build Issues
- Run `./gradlew clean build` to rebuild from scratch
- Check Java version with `java -version`

## 🎨 Key Features

- **Mirror effect** - Camera feed is horizontally flipped for natural mirror appearance
- **High-quality rendering** - Smooth, anti-aliased graphics
- **Responsive UI** - Adapts to different screen sizes
- **Graceful fallbacks** - Shows placeholder if camera unavailable
- **Professional styling** - Beautiful gradient background with smooth animations

## 📱 Camera Features

- Automatically detects and uses default camera
- Optimizes resolution for best circular display
- Processes frames at 30 FPS for smooth video
- Creates perfect circular clipping
- Handles camera errors gracefully

## 🎭 UI Elements

- **Time Display**: Large, clean time with date below
- **Camera View**: Circular mirror feed with subtle border
- **Unlock Button**: Hover effects with smooth transitions
- **Background**: Semi-transparent gradient for depth