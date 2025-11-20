#!/bin/bash

# Android Lock Screen Mirror - Build and Install Script

echo "🔨 Building Android Lock Screen Mirror..."

# Change to android directory
cd "$(dirname "$0")/android" || exit 1

# Clean previous builds
echo "🧹 Cleaning previous builds..."
./gradlew clean

# Build the APK
echo "📱 Building APK..."
./gradlew assembleDebug

# Check if build was successful
if [ $? -eq 0 ]; then
    echo "✅ Build successful!"
    
    # Check if device/emulator is connected
    adb devices | grep -q device
    if [ $? -eq 0 ]; then
        echo "📲 Installing APK to connected device/emulator..."
        adb install -r app/build/outputs/apk/debug/app-debug.apk
        
        if [ $? -eq 0 ]; then
            echo "🎉 Installation successful!"
            echo ""
            echo "Next steps:"
            echo "1. Open the 'Lock Screen Mirror' app"
            echo "2. Grant camera and overlay permissions"
            echo "3. Enable lock screen mirror"
            echo "4. Test the camera shortcut button!"
        else
            echo "❌ Installation failed. Check device connection."
        fi
    else
        echo "⚠️  No Android device/emulator detected."
        echo "APK built successfully at: android/app/build/outputs/apk/debug/app-debug.apk"
        echo ""
        echo "To install manually:"
        echo "1. Start Android Studio and launch an emulator, or"
        echo "2. Connect a physical Android device with USB debugging, then run:"
        echo "   adb install -r android/app/build/outputs/apk/debug/app-debug.apk"
    fi
else
    echo "❌ Build failed. Check the logs above for errors."
    exit 1
fi