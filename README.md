<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Category Item Organizer: An Android/Kotlin exercise for building categories and adding items to them in memory.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-3ddc84?logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Kotlin-7f52ff?logo=kotlin&logoColor=white" alt="Kotlin">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a>
</p>

An Android/Kotlin exercise for building categories and adding items to them in memory.

## See it in action

<p align="center">
  <img src="docs/images/demo.webp" width="300" alt="Animated walkthrough of the screens shown below">
</p>

<table>
  <tr>
    <td align="center" width="33%"><img src="docs/screenshots/empty.png" width="240" alt="Start: One box for a category, one for an item, and an empty list below."></td>
    <td align="center" width="33%"><img src="docs/screenshots/items.png" width="240" alt="Add items: Each new item goes into the latest category."></td>
    <td align="center" width="33%"><img src="docs/screenshots/two.png" width="240" alt="Keep going: A second category starts a new line in the list."></td>
  </tr>
  <tr>
    <td align="center"><b>Start.</b> One box for a category, one for an item, and an empty list below.</td>
    <td align="center"><b>Add items.</b> Each new item goes into the latest category.</td>
    <td align="center"><b>Keep going.</b> A second category starts a new line in the list.</td>
  </tr>
</table>

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real app, running on an Android emulator.

</details>

## Main features

- Adds a named category from the first text field.
- Adds each new item to the most recently created category.
- Renders every category and its items in a single on-screen list.
- Clears the relevant input after a successful add.

Data is not persisted, so the list resets when the app process is restarted. The project is intentionally small and does not include editing, deletion, or category selection.

## Build and run

Open the folder in Android Studio, let Gradle sync, and run the `app` configuration on an emulator or Android device.

From a terminal:

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized project was verified with this task successfully.

<details>
<summary><b>Technical notes</b></summary>

### Technology

- Kotlin
- Android Views with ConstraintLayout
- Android Gradle Plugin 8.8.2
- Minimum Android SDK 28; compile/target SDK 35

</details>
