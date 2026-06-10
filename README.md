 Campsite Commander
> **Your trail-ready gear inventory — built for the wild, runs offline.**
Campsite Commander is a dark-themed Android app for outdoor adventurers to manage, track, and organise their gear inventory. Add items by category, monitor total gear count in real time, and view your complete packing list before you head out — no internet required.
---
📸 Screenshots
Main Screen	Detail View	Add Gear
Gear list with live counter	Full table with category pills	Quick-add dialog
> _Screenshots can be added to `assets/screenshots/` and linked here._
---
 Features
Live item counter — total packed items calculated automatically using a running quantity loop
5 gear categories — Shelter, Food, Navigation, First Aid, Clothing — each colour-coded
Category filter chips — tap to filter the list by category instantly
Add gear dialog — name, category, quantity, and optional notes/comments per item
Full gear table — toggleable detail view with item, category, quantity, and notes columns
Swipe to delete — remove items directly from the list
Offline-first — all data stored locally using Room database, no account needed
Nature dark theme — deep forest greens and earthy tones, easy on the eyes at night
Splash screen — branded pine tree logo on launch
---
🗂️ Project Structure
```
app/src/main/
├── AndroidManifest.xml
├── java/com/yourpackage/campsite_commander/
│   ├── SplashActivity.kt               # Branded launch screen
│   ├── data/
│   │   ├── model/
│   │   │   └── GearItem.kt             # Room entity (id, name, category, quantity, notes)
│   │   ├── db/
│   │   │   ├── GearDao.kt              # DAO — CRUD + Flow queries
│   │   │   └── GearDatabase.kt         # Singleton Room DB + type converters
│   │   └── GearRepository.kt           # Data access layer
│   └── ui/
│       ├── GearViewModel.kt            # LiveData, item counter loop, category filter
│       ├── main/
│       │   ├── MainActivity.kt         # Home screen
│       │   └── GearAdapter.kt          # RecyclerView adapter with DiffUtil
│       └── detail/
│           ├── DetailActivity.kt       # Full gear list + trip notes
│           └── DetailGearAdapter.kt    # Detail table adapter
└── res/
    ├── layout/
    │   ├── activity_main.xml           # Stat cards, chips, gear list, add button
    │   ├── activity_detail.xml         # Collapsing toolbar, summary, toggle table
    │   ├── item_gear.xml               # Main list row
    │   ├── item_gear_detail.xml        # Detail table row
    │   └── dialog_add_gear.xml         # Add gear form
    ├── drawable/                       # Shapes, category drawables, mountain vector
    └── values/
        ├── colors.xml                  # Nature dark palette
        └── themes.xml                  # Material dark theme overrides
```
---
🚀 Getting Started
Prerequisites
Tool	Version
Android Studio	Hedgehog (2023.1.1) or later
Kotlin	1.9+
Minimum SDK	24 (Android 7.0)
Target SDK	34 (Android 14)
Java	17
Installation
Clone the repository
```bash
   git clone https://github.com/yourusername/campsite-commander.git
   cd campsite-commander
   ```
Open in Android Studio
`File → Open → select the project folder`
Replace the package name
Search-and-replace `com.yourpackage.campsite_commander` with your actual package name across all Kotlin files and `AndroidManifest.xml`.
Sync Gradle
Click Sync Now when prompted, or run:
```bash
   ./gradlew build
   ```
Run on device or emulator
Select a device from the toolbar and press ▶ Run.
---
📦 Dependencies
```dependencies {
    // Core
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.activity.ktx)

    // UI
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.recyclerview)
    implementation(libs.androidx.coordinatorlayout)

    // Room database
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    kapt(libs.androidx.room.compiler)

    // Coroutines
    implementation(libs.kotlinx.coroutines.android)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

```
---
🗃️ Database Schema
Table: `gear_items`
Column	Type	Description
`id`	INTEGER (PK, autoincrement)	Unique item ID
`name`	TEXT	Gear item name
`category`	TEXT	Enum: SHELTER, FOOD, NAVIGATION, FIRST_AID, CLOTHING
`quantity`	INTEGER	Number of units packed
`notes`	TEXT	Optional comments or reminders
---
⚙️ How the Item Counter Works
The total packed count is never stored — it is always derived live from the database:
```kotlin
// GearViewModel.kt
val totalPacked: LiveData<Int> = repository.allItems.map { list ->
    list.fold(0) { acc, item -> acc + item.quantity }
}.asLiveData()
```
Every time an item is added, updated, or deleted, Room emits a new list via `Flow`, the fold loop recalculates the sum, and the stat card on the main screen updates automatically — no manual refresh needed.
---
🎨 Colour Palette
Token	Hex	Used for
`bg_dark`	`#0F1A0E`	App background
`bg_card`	`#1A2E18`	Cards and list rows
`text_primary`	`#D4F0C8`	Headings and item names
`text_secondary`	`#5A8055`	Labels and notes
`green_accent`	`#82D97A`	Quantities and highlights
`green_btn`	`#2D6E29`	Primary action buttons
`cat_shelter`	`#5DC8B8`	Teal — Shelter
`cat_food`	`#C8A83C`	Amber — Food
`cat_nav`	`#5D8CE0`	Blue — Navigation
`cat_first_aid`	`#E07070`	Red — First Aid
`cat_clothing`	`#A07AD8`	Purple — Clothing
---
🗺️ Navigation Flow
```
SplashActivity (2.5s)
        ↓
MainActivity  ──── "View all →" ──→  DetailActivity
   │                                      │
   │  Add gear dialog (modal)             │  Toggle full gear table
   └──────────────────────────            └──────────────────────
```
---
🔧 Customisation
Change the trip name — update the header `TextView` in `activity_main.xml`:
```xml
android:text="Your Trip Name · X days"
```
Add a new category — add a value to the `GearCategory` enum in `GearItem.kt`, then add matching colour entries in `colors.xml` and the `when` blocks in both adapters.
Adjust splash duration — change the delay in `SplashActivity.kt`:
```kotlin
delay(2500L)  // milliseconds
```
---
🤝 Contributing
Fork the repo
Create a feature branch: `git checkout -b feature/my-feature`
Commit your changes: `git commit -m "Add my feature"`
Push to the branch: `git push origin feature/my-feature`
Open a Pull Request
---
📄 License
```
MIT License

Copyright (c) 2026 Campsite Commander

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in
all copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.
```
---
👤 MPHO CHABAKO
Campsite Commander — built for adventurers who prefer their trails long and their gear lists short.
> _"The best gear is the gear you remembered to pack."_
---
Built with ❤️ and Kotlin · Powered by Room · Styled for the wilderness
