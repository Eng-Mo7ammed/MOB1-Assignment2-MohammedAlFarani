# Android Versions

Assignment 2 for Mobile App Development 1. This Android app displays 12 versions,
from Donut to Oreo.

## Run the app

1. Extract the ZIP and open the `AndroidVersions` folder in Android Studio.
2. Let Gradle sync (JDK 17 or newer and Android SDK 35).
3. Select the `app` run configuration and run it on an emulator or Android device.

## Features

- A vertical RecyclerView with a LinearLayoutManager.
- One CardView per release, with an image, code name, and version number.
- Alternating card background colors and a flexible ConstraintLayout inside each card.
- Tapping a card shows its code name and version in a Toast.
- Java and XML with View Binding.

`MainActivity` prepares the list. Each `AndroidVersion` holds the data for one
card. `AndroidVersionAdapter` connects the list to the card layout and handles taps.

See [ASSET_CREDITS.md](ASSET_CREDITS.md) for logo sources and licenses.
