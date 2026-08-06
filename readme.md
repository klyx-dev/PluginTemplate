# Klyx Plugin Template

A starting point for creating plugins for klyx.

## Build Tasks

The Klyx Gradle Plugin registers the following tasks in the `klyx` group:

- `klyxBundleDebug`: Packages the debug APK into a `.klyx` archive.
- `klyxBundleRelease`: Packages the release APK into a `.klyx` archive.
- `klyxBundle`: Alias for `klyxBundleRelease`.

Run the default task:

```
./gradlew klyxBundle
```

Output: `output/SamplePlugin.klyx`

## Bundle Contents

The generated `.klyx` archive contains:

- `plugin.apk`: The plugin APK (debug or release variant).
- `plugin.json`: The plugin descriptor with id, name, version, entryClass, author, links, and permissions.
- `icon.png`: The plugin icon.
- `readme.md`: This file.
- `changelog.md`: Version history.
- Extra files configured via `klyx.extraFiles` (if any).
