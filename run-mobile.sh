#!/bin/bash

echo "📱 Mobile Lock Screen Mirror - Enhanced Edition"
echo "=============================================="
echo ""
echo "🎨 New Mobile-Style Features:"
echo "  • Authentic mobile status bar with indicators"
echo "  • Glassmorphism notification preview"
echo "  • Quick controls for flashlight and camera"  
echo "  • Ultra-thin time display (mobile typography)"
echo "  • Enhanced circular camera view (240px)"
echo "  • Dark theme with modern mobile aesthetics"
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
echo "🔨 Building mobile-style lock screen..."
if ./gradlew build --quiet; then
    echo "✅ Build successful"
else
    echo "❌ Build failed"
    exit 1
fi

echo ""
echo "🚀 Starting Mobile Lock Screen Mirror..."
echo ""
echo "📱 Mobile UI Features:"
echo "  • Status bar with time, signal, WiFi, battery"
echo "  • Large circular camera mirror (240px)"
echo "  • Modern notification preview card"
echo "  • Quick access controls at bottom"
echo "  • Swipe up to unlock (click anywhere)"
echo ""
echo "Press Ctrl+C to stop, or click unlock area in the app"
echo "=============================================="
echo ""

# Run the application
./gradlew run --quiet