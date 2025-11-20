#!/bin/bash

# Lock Screen Mirror - Android Build & Install Script
echo "🔄 Building and Installing Lock Screen Mirror for Android..."

# Navigate to Android project directory
cd "$(dirname "$0")/android"

# Check if gradlew exists
if [ ! -f "./gradlew" ]; then
    echo "❌ Gradle wrapper not found! Please ensure Android project is properly set up."
    exit 1
fi

# Make gradlew executable
chmod +x ./gradlew

# Clean and build the project
echo "🧹 Cleaning project..."
./gradlew clean

echo "🔨 Building APK..."
./gradlew assembleDebug

# Check if build was successful
if [ $? -eq 0 ]; then
    echo "✅ Build successful!"
    
    # Check if ADB is available
    if command -v adb &> /dev/null; then
        echo "📱 Installing APK to connected device..."
        adb install app/build/outputs/apk/debug/app-debug.apk
        
        if [ $? -eq 0 ]; then
            echo "🎉 App installed successfully!"
            echo ""
            echo "📋 Next Steps:"
            echo "1. Open the Lock Screen Mirror app on your device"
            echo "2. Grant camera and overlay permissions"
            echo "3. Tap 'Create Desktop Shortcut' to add a quick launch icon"
            echo "4. Use the shortcut to instantly enable lock screen mirror!"
            echo ""
            echo "💡 The shortcut will directly launch the lock screen overlay"
        else
            echo "❌ Installation failed. Please check your device connection."
        fi
    else
        echo "⚠️  ADB not found. Please install manually:"
        echo "   APK location: android/app/build/outputs/apk/debug/app-debug.apk"
    fi
else
    echo "❌ Build failed! Please check the error messages above."
    exit 1
fi