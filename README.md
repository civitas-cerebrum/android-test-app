# Android Test App

A native Android test application built with Kotlin, designed as a comprehensive UI component showcase for Appium automation testing.

## Quick Start

```bash
# Build and package
./build-app.sh

# Output: dist/TestApp.apk
```

## Build Instructions

### Prerequisites

- JDK 17
- Android SDK 36

### Build

```bash
./gradlew assembleDebug

# APK at: app/build/outputs/apk/debug/app-debug.apk
```

### Run Locally

```bash
# Start an emulator, then:
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## Using in Test Repos

### Option A: Pre-built artifact (quick setup)

Copy the APK into your test project:

```bash
# From this repo
./build-app.sh

# Copy to your test repo
cp dist/TestApp.apk /path/to/test-repo/apps/TestApp.apk
```

Then reference it in your Appium capabilities:

```java
// Pickleib (Java/Appium)
caps.setCapability("appium:app", System.getProperty("user.dir") + "/apps/TestApp.apk");
```

```typescript
// element-interactions (TS/Appium)
"appium:app": path.resolve("apps/TestApp.apk")
```

### Option B: CI builds fresh (recommended long-term)

GitHub Actions example:

```yaml
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          java-version: '17'
          distribution: 'temurin'
      - run: ./build-app.sh
      - uses: actions/upload-artifact@v4
        with:
          name: android-app
          path: dist/TestApp.apk

  test:
    needs: build
    runs-on: ubuntu-latest  # or macos-latest for emulator
    steps:
      - uses: actions/checkout@v4
        with:
          repository: your-org/your-test-repo
      - uses: actions/download-artifact@v4
        with:
          name: android-app
          path: apps/
      # Start Appium + emulator, then run tests
      - run: npm test  # or mvn test, etc.
```

### Option C: Hybrid (recommended starting point)

1. Build locally and commit the APK to your test repo for immediate use
2. Add CI pipeline later to keep it fresh automatically

```bash
# One-time setup
./build-app.sh
cp dist/TestApp.apk /path/to/test-repo/apps/TestApp.apk
cd /path/to/test-repo
git add apps/TestApp.apk
git commit -m "add android test app binary"
```

Rebuild and update whenever the app changes.

## Appium Setup

1. Install Appium and the UiAutomator2 driver:

```bash
npm install -g appium
appium driver install uiautomator2
```

2. Start Appium:

```bash
appium
```

3. Desired capabilities:

```json
{
  "platformName": "Android",
  "appium:automationName": "UiAutomator2",
  "appium:app": "/path/to/TestApp.apk"
}
```

4. Elements are identified via `contentDescription` attributes (mapped to `accessibility id` in Appium).

## Screens

### Elements
- **Buttons** - Button variants, states, and sizes
- **Radio Buttons** - Radio button groups
- **Text Inputs** - Text field types and validation
- **Checkboxes & Toggles** - Checkbox and switch controls
- **Sliders** - Slider/SeekBar controls
- **Slider Indicator** - Slider with value indicator
- **Drag Progress** - Drag-based progress control

### Forms
- **Submission Form** - Form with validation, date picker, gender selector, and modal result
- **Dropdown** - Dropdown/spinner selection
- **File Upload** - File upload simulation
- **Autocomplete** - Autocomplete text input
- **OTP Input** - One-time password with auto-submit and manual submit sections, 30s refresh timer

### Alerts & Dialogs
- **Alerts** - Alert dialogs
- **Modal** - Modal dialogs
- **Toast** - Toast notifications
- **Tooltip & Popover** - Tooltip and popover components
- **Drawer** - Navigation drawer

### Widgets
- **Tabs** - Tab navigation
- **Accordion** - Expandable/collapsible sections
- **Progress** - Progress indicators
- **Table** - Data table display

### Interactions
- **Sortable** - Drag-to-sort between two lists
- **Draggable** - Draggable elements
- **Droppable** - Color-matched drop target zones
- **Tall Page** - Scrollable long content
- **Loading States** - Skeleton and loading UI
- **Dynamic Form** - Dynamically generated form fields

### Media
- **Image Gallery** - Image grid gallery
- **Carousel** - Image carousel
- **Product Carousel** - Product cards with add-to-cart, quantity controls, and cart status

### Auth & State
- **Login Form** - Login with validation and simulated auth
- **Counter** - Counter with step size and operation history

### Edge Cases
- **Long List** - 200 items with live search filtering
- **Multi-step Form** - Three-step wizard with email/phone validation
- **State Viewer** - Toggle between empty, loading, error, and populated states
