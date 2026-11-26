@echo off
setlocal
echo Building mythic_arsenal-1.0.0.jar for Minecraft 26.2 (requires Java 25)...

if exist gradlew.bat (
  call gradlew.bat build --no-daemon
) else (
  where gradle >nul 2>nul
  if errorlevel 1 (
    echo Error: Neither gradlew.bat nor 'gradle' was found on PATH.
    echo Install Java 25 and Gradle 9.5.1, or push this folder to GitHub to build via .github/workflows/build-jar.yml.
    exit /b 1
  )
  call gradle build --no-daemon
)

if errorlevel 1 exit /b %errorlevel%
echo Done! Copy build\libs\mythic_arsenal-1.0.0.jar into your Fabric 26.2 server mods\ folder.
