# 🌐 Android WebView & Navigation App

A functional Android application demonstrating web content integration using a native `WebView` alongside explicit multi-activity navigation components using ConstraintLayout.

## 📱 Features
* **Embedded Web Browser**: Utilizes a fully constrained `WebView` component to load and render web pages directly inside the app interface.
* **Explicit Navigation**: Features custom navigational handling to switch dynamically between the application's view controllers.
* **Modern Constraint Layout**: Implements fluid, flat UI design constraints (`0dp` match-constraint configurations) to handle flexible view scaling.

## 🛠 Tech Stack
* **UI Framework**: Android XML with ConstraintLayout
* **Core Components**: WebView & Material Design Buttons
* **Logic Environment**: Java / Kotlin (Android Framework)

## 🏗 Project Architecture & Layouts
The user interface is split between two primary activity viewports:

1. **MainActivity Layout**: 
   * Acts as the main landing layer for the application ecosystem.

2. **WebViewActivity Layout**:
   * **WebView Component (`webView`)**: Anchored securely to the top, left, and right bounds, automatically stretching to fill the container down to the control action button.
   * **Navigation Trigger (`button3`)**: A prominent action button labeled `"Go to Main Activity"`, pinned flush against the bottom viewport margins to seamlessly redirect users.

## 🔒 Important Note
> ⚠️ Ensure you have declared the Internet permission inside your `AndroidManifest.xml` file for the WebView to load live URLs correctly:
> ```xml
> <uses-permission android:name="android.permission.INTERNET" />
> ```

## 🚀 Quick Setup & Deployment
1. Verify that your computer has the necessary Android SDK dependencies installed.
2. Clone this specific project repository onto your workspace directory.
3. Open or import the codebase architecture inside your preferred IDE environment.
4. Run the code cleanly on a target Android Emulator or direct deployment towards a connected debugging device.