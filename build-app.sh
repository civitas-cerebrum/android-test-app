#!/bin/bash
set -e

echo "Building Android TestApp..."
./gradlew assembleDebug

mkdir -p dist
cp app/build/outputs/apk/debug/app-debug.apk dist/TestApp.apk

echo ""
echo "Done! Artifact: dist/TestApp.apk"
ls -lh dist/TestApp.apk
