# Tip Calculator App

A clean, single-screen Android application built with **Java** and **XML** in Android Studio that calculates tips and splits bills in real time based on user input.

## Features

- **Bill Amount Input:** Numeric `EditText` field with live updates via `TextWatcher`.
- **Tip Percentage Slider:** Interactive `SeekBar` (0%–50%) with live percentage display.
- **Bill Splitting:** Plus (`+`) and minus (`-`) buttons to adjust the number of people.
- **Live Calculations:** Instantly displays **Tip Amount**, **Total Bill**, and **Per Person** share as you type or adjust controls.
- **Responsive Layout:** Wrapped in a `ScrollView` with a styled `CardView` container.

## Tech Stack

- **Language:** Java
- **UI / Layout:** XML (`ScrollView`, `CardView`, `LinearLayout`, `SeekBar`, custom `drawable` shape)
- **IDE:** Android Studio
- **Package Name:** `com.example.tipcalculator`

## Project Structure

```text
TipCalculator/
└── app/
    └── src/main/
        ├── java/com/example/tipcalculator/
        │   └── MainActivity.java
        └── res/
            ├── drawable/
            │   └── bg_result_box.xml
            ├── layout/
            │   └── activity_main.xml
            └── values/
                └── strings.xml
