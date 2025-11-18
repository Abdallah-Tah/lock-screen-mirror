#!/bin/bash

echo "🔒 Lock Screen Mirror - Starting Application"
echo "============================================"
echo ""

# Check if Java is available
if ! command -v java &> /dev/null; then
    echo "❌ Error: Java is not installed or not in PATH"
    echo "Please install Java 11 or higher and try again"
    exit 1
fi

echo "✅ Java found: $(java -version 2>&1 | head -n 1)"
echo ""

# Build the project
echo "🔨 Building project..."
if ./gradlew build --quiet; then
    echo "✅ Build successful"
else
    echo "❌ Build failed"
    exit 1
fi

echo ""
echo "🚀 Starting Lock Screen Mirror..."
echo ""
echo "Features:"
echo "  • Full-screen lock screen overlay"
echo "  • Live camera feed in circular view"
echo "  • Real-time clock display"
echo "  • Click 'Slide to Unlock' to exit"
echo ""
echo "Press Ctrl+C to stop, or use the unlock button in the app"
echo "============================================"
echo ""

# Run the application
./gradlew run --quiet