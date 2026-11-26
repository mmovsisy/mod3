#!/usr/bin/env bash
set -euo pipefail

echo "Building mythic_arsenal-1.0.0.jar for Minecraft 26.2 (requires Java 25)..."

if [ -x "./gradlew" ]; then
  ./gradlew build --no-daemon
elif command -v gradle >/dev/null 2>&1; then
  gradle build --no-daemon
else
  echo "Error: Neither ./gradlew nor 'gradle' was found on PATH."
  echo "Install Java 25 and Gradle 9.5.1, or push this folder to GitHub to build via .github/workflows/build-jar.yml."
  exit 1
fi

echo "Done! Copy build/libs/mythic_arsenal-1.0.0.jar into your Fabric 26.2 server mods/ folder."
