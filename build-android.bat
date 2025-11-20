@echo off
REM Android Lock Screen Mirror - Build and Install Script (Windows)

echo 🔨 Building Android Lock Screen Mirror...

REM Change to android directory
cd /d "%~dp0android"

REM Clean previous builds
echo 🧹 Cleaning previous builds...
call gradlew.bat clean

REM Build the APK
echo 📱 Building APK...
call gradlew.bat assembleDebug

REM Check if build was successful
if %ERRORLEVEL% EQU 0 (
    echo ✅ Build successful!
    
    REM Check if device/emulator is connected
    adb devices | findstr "device" > nul
    if %ERRORLEVEL% EQU 0 (
        echo 📲 Installing APK to connected device/emulator...
        adb install -r app\build\outputs\apk\debug\app-debug.apk
        
        if %ERRORLEVEL% EQU 0 (
            echo 🎉 Installation successful!
            echo.
            echo Next steps:
            echo 1. Open the 'Lock Screen Mirror' app
            echo 2. Grant camera and overlay permissions
            echo 3. Enable lock screen mirror
            echo 4. Test the camera shortcut button!
        ) else (
            echo ❌ Installation failed. Check device connection.
        )
    ) else (
        echo ⚠️  No Android device/emulator detected.
        echo APK built successfully at: android\app\build\outputs\apk\debug\app-debug.apk
        echo.
        echo To install manually:
        echo 1. Start Android Studio and launch an emulator, or
        echo 2. Connect a physical Android device with USB debugging, then run:
        echo    adb install -r android\app\build\outputs\apk\debug\app-debug.apk
    )
) else (
    echo ❌ Build failed. Check the logs above for errors.
    exit /b 1
)

pause