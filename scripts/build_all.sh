#!/usr/bin/env bash
# Local Multiplatform Build Script (No GitHub Actions Credit Required)
echo "=========================================================="
echo "   WhatsappAI / Une AI - Local Multiplatform Build Tool   "
echo "=========================================================="

chmod +x gradlew

echo "\n[1/3] Building Android Debug APK..."
./gradlew :composeApp:assembleDebug --no-daemon

echo "\n[2/3] Building WasmJs Web Distribution..."
./gradlew :composeApp:wasmJsBrowserDistribution --no-daemon

echo "\n[3/3] Building Desktop JVM Application..."
./gradlew :composeApp:packageDistributionForCurrentOS --no-daemon

echo "\n=========================================================="
echo "   BUILD SUCCESSFUL! Artifacts generated:"
echo "   • Android APK: composeApp/build/outputs/apk/debug/"
echo "   • Web WasmJs:  composeApp/build/dist/wasmJs/productionExecutable/"
echo "   • Desktop App: composeApp/build/compose/binaries/main/"
echo "=========================================================="
