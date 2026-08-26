# Android Category Item Organizer

An Android/Kotlin exercise for building categories and adding items to them in memory.

## What it does

- Adds a named category from the first text field.
- Adds each new item to the most recently created category.
- Renders every category and its items in a single on-screen list.
- Clears the relevant input after a successful add.

Data is not persisted, so the list resets when the app process is restarted. The project is intentionally small and does not include editing, deletion, or category selection.

## Technology

- Kotlin
- Android Views with ConstraintLayout
- Android Gradle Plugin 8.8.2
- Minimum Android SDK 28; compile/target SDK 35

## Run and test

Open the folder in Android Studio, let Gradle sync, and run the `app` configuration on an emulator or Android device.

From a terminal:

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized project was verified with this task successfully.
