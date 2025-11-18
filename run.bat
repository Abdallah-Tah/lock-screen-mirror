@echo off
echo Starting Lock Screen Mirror...
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 11 or higher and try again
    pause
    exit /b 1
)

REM Build and run the application
echo Building project...
call gradlew.bat build

if errorlevel 1 (
    echo ERROR: Build failed
    pause
    exit /b 1
)

echo.
echo Starting application...
echo Press Ctrl+C to stop, or use the unlock button in the app
echo.

call gradlew.bat run

pause