# BPM Counter Project

## Overview

This project is a multimedia networking application focused on beat detection and BPM (Beats Per Minute) counting. It leverages Pure Data (Pd) for real-time audio processing and analysis, integrated with Android applications for user interaction. The project includes various components for beat detection, classification, and music creation, utilizing Bluetooth MIDI and other multimedia features.

![Screenshots](docs/screenshots.PNG)

## Components

- **TravisBeatDetection**: An Android application for real-time beat detection in audio streams.
- **TravisBeatClassification**: An Android app for classifying beats and rhythms.
- **TravisBeatsMaker**: A tool for creating beats and rhythms.
- **PdCore**: The core Pure Data library adapted for Android, enabling audio processing capabilities.
- **BluetoothMidi**: Bluetooth MIDI integration for wireless music control.
- **LibPD-with-Android-Studio-master**: Example project demonstrating how to integrate LibPD (Pd for Android) with Android Studio.
- **disco8.0**: A collection of Pd patches and Android projects for disco-related audio processing.
- **gatechtravisbeatdetection-master-thevery**: Another version or fork of beat detection components.
- **source**: Additional source code and utilities, including a Hue Emulator for Philips Hue system simulation.
- **apv-d5d8eb254685**: PDF viewer component, possibly for displaying documentation or scores.
- **misc**: Miscellaneous files and backups.

## Prerequisites

- Android Studio (for building Android apps)
- Android NDK (for native Pd library compilation)
- Java Development Kit (JDK)
- Git (for version control)

## Installation

1. Clone the repository:
   ```
   git clone <repository-url>
   cd BPM_COUNTER
   ```

2. Open the desired Android project in Android Studio (e.g., TravisBeatDetection, PdCore).

3. For PdCore and native libraries:
   - Ensure Android NDK is installed.
   - Run `ndk-build` in the `jni` directory if native code changes are made.
   - Build the project using Android Studio or Gradle.

4. For LibPD integration, refer to the `LibPD-with-Android-Studio-master` folder for examples.

## Usage

- **Beat Detection**: Run the TravisBeatDetection app on an Android device to analyze audio input for beats.
- **Beat Classification**: Use TravisBeatClassification to categorize detected beats.
- **Music Creation**: Utilize TravisBeatsMaker for composing rhythms.
- **Pd Integration**: Load Pd patches in PdCore for custom audio processing.

Ensure proper permissions for audio recording and Bluetooth if applicable.

## Building

For Android projects:
- Use Android Studio to build APKs.
- For PdCore: Run `ant` or Gradle after building native libraries.

For Pd patches in `pd-0.45-4`:
- Follow the Pd documentation for compilation on your platform.

## Contributing

Contributions are welcome. Please fork the repository and submit pull requests for improvements or bug fixes.

## License

This project includes components with various licenses. Please check individual folders for specific license files (e.g., LICENSE.txt in PdCore, license.html in apv-d5d8eb254685).

## Acknowledgments

- Pure Data (Pd) community for the audio processing framework.
- Android developers for mobile integration.
- Original authors of beat detection algorithms (e.g., Travis from Georgia Tech).

For more information, refer to the README files in individual component folders.