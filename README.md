# Android Test App

A native Android test application built with Kotlin, designed as a comprehensive UI component showcase for Appium automation testing.

## Build Instructions

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK 34

### Build

```bash
# Debug APK
./gradlew assembleDebug

# The APK will be at:
# app/build/outputs/apk/debug/app-debug.apk
```

### Run

Open the project in Android Studio and run on an emulator or connected device.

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

3. Use the following desired capabilities:

```json
{
  "platformName": "Android",
  "appium:automationName": "UiAutomator2",
  "appium:app": "/path/to/app-debug.apk"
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
- **Submission Form** - Form with validation and submission
- **Dropdown** - Dropdown/spinner selection
- **File Upload** - File upload simulation
- **Autocomplete** - Autocomplete text input
- **OTP Input** - One-time password input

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
- **Sortable** - Drag-to-sort list
- **Draggable** - Draggable elements
- **Droppable** - Drop target zones
- **Tall Page** - Scrollable long content
- **Loading States** - Skeleton and loading UI
- **Dynamic Form** - Dynamically generated form fields

### Media
- **Image Gallery** - Image grid gallery
- **Carousel** - Image carousel
- **Product Carousel** - Product card carousel

### Auth & State
- **Login Form** - Login with validation and simulated auth
- **Counter** - Counter with step size and operation history

### Edge Cases
- **Long List** - 200 items with live search filtering
- **Multi-step Form** - Three-step wizard with per-step validation
- **State Viewer** - Toggle between empty, loading, error, and populated states
