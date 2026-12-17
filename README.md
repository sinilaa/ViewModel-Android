# BMI Calculator

## Description

This is a simple Android application that calculates the user's Body Mass Index (BMI) based on their height and weight.

The user enters their height in meters and weight in kilograms, and the application automatically calculates and displays their BMI.

## Formula

BMI is calculated using the following formula:

- **BMI:** weight / (height * height)

The result is displayed with one decimal place.

## Input validation

If the input is empty or contains a non-numeric value, it is treated as 0.

If the height is 0 or less, the BMI calculation returns 0 to prevent division by zero.

## Technologies used

- Kotlin
- Android Studio
- Jetpack Compose
- ViewModel

## Running the application

1. Clone the repository.
2. Open the project in Android Studio.
3. Wait for Gradle to sync the project.
4. Connect an Android phone with USB debugging enabled, or start an Android emulator.
5. Click the Run button in Android Studio to launch the application.
