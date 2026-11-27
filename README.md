# 🦊 ITQ QuickFox Draw - Android Drawing & Canvas Application

**QuickFox Draw** is a modern, lightweight, feature-rich Android drawing application developed in Java and XML using Material Design 3 guidelines. This project serves as a practical educational reference for students learning Android application development.

---

## 📖 Description

QuickFox Draw provides an intuitive freehand drawing surface where users can sketch, draw, erase, customize brush sizes and colors, import background photos for annotation, and save/share their artwork directly to the device gallery.

The application follows best practices in modern Android UI design, including edge-to-edge layout inset handling, localized multi-language support (English and Spanish), and Android Scoped Storage compliant media handling.

---

## ✨ Features & Functionality

1. **🎨 Freehand Drawing Surface**:
   - Smooth vector path rendering.
   - **Undo & Redo** history stack to revert or restore brush strokes.

2. **🖌️ Color & Brush Controls**:
   - **Custom Color Picker Dialog**: Select any RGB color using an interactive color wheel and square selector.
   - **Quick Color Swatches**: One-tap access to common colors (Black, Red, Blue, Green, Yellow, Orange, Purple).
   - **Eraser Mode**: Dedicated eraser tool that toggles brush color to match canvas background.
   - **Adjustable Brush Thickness**: Dynamic `RangeSlider` with a live pixel size badge (e.g., `Tamaño: 10 px`).

3. **🖼️ Canvas & Background Options**:
   - Switch between **White Canvas** and **Dark Canvas** modes.
   - **Import Background Photo**: Pick an image from the photo gallery to sketch or annotate over.

4. **💾 Export & Sharing**:
   - **Gallery Export**: Saves artwork directly to `Pictures/DrawingApp` using modern `MediaStore` Scoped Storage APIs (compatible with Android 10+ / API 29-34+).
   - **Instant Share**: Share generated PNG drawings directly to other apps via `Intent.ACTION_SEND`.

5. **🛡️ Safety & Usability**:
   - **Clear Canvas Protection**: Confirmation `AlertDialog` before clearing the drawing board.
   - **Status Bar Insets**: Uses `ViewCompat.setOnApplyWindowInsetsListener` to ensure controls are never covered by display notches or system bars.

---

## 📦 Libraries & Dependencies

| Library | Module / Dependency | Purpose |
| :--- | :--- | :--- |
| **DrawingCanvas** | `com.github.Miihir79:DrawingCanvas:1.1.2` | Core drawing surface view and undo/redo path management. |
| **ColorPicker** | `com.github.Dhaval2404:ColorPicker:2.3` | Material color picker dialog for custom RGB color selection. |
| **Material Components** | `com.google.android.material:material:1.14.0` | AppBars, Material Toolbars, RangeSliders, and Dialogs. |
| **AndroidX Core & Activity**| `androidx.activity:activity-ktx:1.13.0` | Activity Result contracts for photo picking & modern lifecycle APIs. |

---

## 🛠️ Project Structure & Key Files

```
ITQQuickFoxDraw/
├── app/
│   ├── src/main/
│   │   ├── java/com/itq/quickfoxdraw/
│   │   │   └── MainActivity.java           # Main Activity containing logic & event listeners
│   │   └── res/
│   │       ├── layout/
│   │       │   └── activity_main.xml       # App UI layout with MaterialToolbar & Drawing Canvas
│   │       ├── menu/
│   │       │   └── main_menu.xml           # Top bar menu (Import photo, Canvas modes)
│   │       ├── drawable/
│   │       │   ├── bg_circle_button.xml    # Circular button shape with ripple effect
│   │       │   ├── bg_color_swatch.xml     # Quick color swatch oval background
│   │       │   └── eraser_icon.xml         # Vector eraser icon
│   │       ├── values/
│   │       │   ├── colors.xml              # ITQ Brand colors palette
│   │       │   ├── strings.xml             # Default string resources
│   │       │   └── themes.xml              # Material 3 application theme
│   │       └── values-es/
│   │           └── strings.xml             # Spanish localized strings
├── build.gradle.kts                        # Root build configuration
├── settings.gradle.kts                     # Repository & plugin management (JitPack enabled)
└── README.md                               # Project documentation
```

---

## 💻 How to Build and Run

### Prerequisites
- **Android Studio** (Ladybug / 2024.2+ recommended).
- **JDK 11** or higher.
- **Android SDK** API 34+ installed.
- Physical device or Emulator running Android 7.0 (API 24) or higher.

### Steps to Compile
1. **Clone or Open Project**:
   Open Android Studio and select `Open` -> navigate to `ITQQuickFoxDraw`.

2. **Gradle Sync**:
   Allow Android Studio to sync Gradle dependencies. (Ensure internet access so JitPack can resolve `DrawingCanvas` and `ColorPicker`).

3. **Build APK**:
   - In Android Studio: Click `Build` > `Make Project` (or press `Ctrl + F9` / `Cmd + F9`).
   - Via Command Line:
     ```bash
     ./gradlew assembleDebug
     ```
     *(On Windows: `gradlew.bat assembleDebug`)*

4. **Run Application**:
   Select your connected device or emulator and press **Run** (`Shift + F10`).

---

## 🎓 Educational Key Concepts Demonstrated

For students analyzing this codebase, pay special attention to:

1. **Scoped Storage (`MediaStore`)**:
   - Look at `saveBitmapToStorage()` in `MainActivity.java`. It uses `ContentValues` and `getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)` instead of deprecated file writing, ensuring compliance with Android 10+ storage policies.

2. **Modern Activity Result API**:
   - Examine `pickImageLauncher` in `MainActivity.java`. It uses `registerForActivityResult(new ActivityResultContracts.GetContent(), ...)` which replaces legacy `startActivityForResult()` and `onActivityResult()`.

3. **Window Insets Handling**:
   - See `ViewCompat.setOnApplyWindowInsetsListener()` in `onCreate()`. This dynamically adjusts padding for device cutouts, camera notches, and navigation bars.

4. **Resource Localization**:
   - Notice how UI text is separated into `res/values/strings.xml` and `res/values-es/strings.xml`, enabling automatic language switching based on device settings.
