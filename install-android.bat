@echo off
REM Lock Screen Mirror - Android Build & Install Script for Windows

echo 🔄 Building and Installing Lock Screen Mirror for Android...

REM Navigate to Android project directory
cd /d "%~dp0android"

REM Check if gradlew.bat exists
if not exist "gradlew.bat" (
    echo ❌ Gradle wrapper not found! Please ensure Android project is properly set up.
    pause
    exit /b 1
)

REM Clean and build the project
echo 🧹 Cleaning project...
call gradlew.bat clean

echo 🔨 Building APK...
call gradlew.bat assembleDebug

REM Check if build was successful
if %ERRORLEVEL% EQU 0 (
    echo ✅ Build successful!
    
    REM Check if ADB is available
    where adb >nul 2>&1
    if %ERRORLEVEL% EQU 0 (
        echo 📱 Installing APK to connected device...
        adb install app\build\outputs\apk\debug\app-debug.apk
        
        if %ERRORLEVEL% EQU 0 (
            echo 🎉 App installed successfully!
            echo.
            echo 📋 Next Steps:
            echo 1. Open the Lock Screen Mirror app on your device
            echo 2. Grant camera and overlay permissions
            echo 3. Tap 'Create Desktop Shortcut' to add a quick launch icon
            echo 4. Use the shortcut to instantly enable lock screen mirror!
            echo.
            echo 💡 The shortcut will directly launch the lock screen overlay
        ) else (
            echo ❌ Installation failed. Please check your device connection.
        )
    ) else (
        echo ⚠️  ADB not found. Please install manually:
        echo    APK location: android\app\build\outputs\apk\debug\app-debug.apk
    )
) else (
    echo ❌ Build failed! Please check the error messages above.
)

pause