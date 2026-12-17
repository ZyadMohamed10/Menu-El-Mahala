[Uploading README.md…]()
# Menu El Mahalla (منيو المحلة)

[![Android CI](https://github.com/ZyadMohamed10/Menu-El-Mahala/actions/workflows/android.yml/badge.svg)](https://github.com/ZyadMohamed10/Menu-El-Mahala/actions/workflows/android.yml)

An Arabic Android app that brings restaurant menus and contact details in El-Mahalla El-Kubra, Egypt, into one offline directory.

## Download

[Download the Android app](https://drive.google.com/file/d/1pVQ1abszXZSKzf1ibbbA5DLqSvvnV-wg/view?usp=drivesdk) (Android 7.0 or later)

## Screenshots

<p align="center">
  <img src="docs/screenshots/welcome.jpg" width="200" alt="Welcome screen">
  <img src="docs/screenshots/home.jpg" width="200" alt="Home screen">
  <img src="docs/screenshots/categories.jpg" width="200" alt="Categories sorted by rating">
  <img src="docs/screenshots/details.jpg" width="200" alt="Restaurant details and menu">
</p>

## Features

- Browse 27 restaurants with more than 1,500 menu items and prices in EGP
- Search by restaurant name, category or address
- Filter by category and sort by rating in either direction
- View each menu grouped by section
- Save favorites on the device, with no account needed
- Call a restaurant, open its location in a maps app, or visit its Facebook and Instagram pages

## Tech stack

| Area | Choice |
| --- | --- |
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Navigation | Navigation Compose |
| Data | JSON files in app assets, parsed with Gson |
| Persistence | SharedPreferences (favorites) |
| Images | Coil |
| SDK | min 24, target 37 |

## Getting started

Requirements: a version of Android Studio that supports Android Gradle Plugin 9.4, and Android SDK 37.

```bash
git clone https://github.com/ZyadMohamed10/Menu-El-Mahala.git
cd Menu-El-Mahala
./gradlew assembleDebug
```

You can also open the folder in Android Studio and run the `app` configuration. On Windows, use `gradlew.bat`.

To check the data files:

```bash
./gradlew testDebugUnitTest
```

To run the UI tests, start an emulator or connect a device, then:

```bash
./gradlew connectedAndroidTest
```

## Project structure

```
app/src/main/
  assets/                  restaurant info and menus (JSON)
  java/.../menu_elmahala0/
    MainActivity.kt        navigation and app state
    RestaurantModels.kt    data models, loading, favorites
    screens/               Compose screens and components
    ui/theme/              colors, typography, theme
  res/                     images, Cairo font, app icons
docs/                      project documentation
```

## Updating the data

Restaurant details are in `restaurants_info.json` and menus are in `restaurants_menus.json`, linked by restaurant ID. To add a restaurant:

1. Add its entry to both files.
2. Put its image in `app/src/main/res/drawable/`.
3. Map the image name in `getDrawableIdByName` in `RestaurantModels.kt`.

Prices and contact details were collected manually and may be out of date.

## Documentation

- [Software requirements specification](docs/requirements/SRS.pdf)
- UI/UX design: [English](docs/design/ui-ux-en.pdf), [Arabic](docs/design/ui-ux-ar.pdf)
- [System diagrams](docs/diagrams/system-diagrams.pdf) (editable `.simp` sources in the same folder)
- [Data collection](docs/data/data-collection.pdf)

## Team

- Zyad Mohamed Alaaeldien (team leader)
- Ahmed Mahmoud Abdrabou
- Mohamed Salah Hosny
- Ahmed Walid El-Khouga
- Mark Azer Fouad
- Shahd Ebrahim Ahmed

Supervised by Dr. Hany Said, Dr. Mohamed Kazem, Eng. Samaa Mohamed Talaat and Eng. Rahma Khaled.
