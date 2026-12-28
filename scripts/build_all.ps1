# Local Multiplatform Build Script (No GitHub Actions Credit Required)
Write-Output "=========================================================="
Write-Output "   WhatsappAI / Une AI - Local Multiplatform Build Tool   "
Write-Output "=========================================================="

$jdkPath = "C:\Program Files\Android\Android Studio4\jbr"
if (Test-Path $jdkPath) {
    $env:JAVA_HOME = $jdkPath
    $env:PATH = "$jdkPath\bin;$env:PATH"
}

Write-Output "Using JAVA_HOME: $env:JAVA_HOME"

Write-Output "`n[1/3] Building Android Debug APK..."
.\gradlew :composeApp:assembleDebug -Dorg.gradle.java.home="$jdkPath" --no-daemon

Write-Output "`n[2/3] Building WasmJs Web Distribution..."
.\gradlew :composeApp:wasmJsBrowserDistribution -Dorg.gradle.java.home="$jdkPath" --no-daemon

Write-Output "`n[3/3] Building Desktop JVM Application..."
.\gradlew :composeApp:packageDistributionForCurrentOS -Dorg.gradle.java.home="$jdkPath" --no-daemon

Write-Output "`n=========================================================="
Write-Output "   BUILD COMPLETE! Generated artifacts:"
Write-Output "   • Android APK: composeApp/build/outputs/apk/debug/"
Write-Output "   • Web WasmJs:  composeApp/build/dist/wasmJs/productionExecutable/"
Write-Output "   • Desktop App: composeApp/build/compose/binaries/main/"
Write-Output "=========================================================="
