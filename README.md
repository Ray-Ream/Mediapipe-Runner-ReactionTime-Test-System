# Mediapipe-Runner-ReactionTime-Test-System

This project uses **Google Mediapipe Pose** deployed on Android to measure **human reaction time** based on body motion analysis.  
Tutorial reference: [Google Mediapipe Pose for Android](https://ai.google.dev/edge/mediapipe/solutions/vision/pose_landmarker/android?hl=zh-tw#code_example)

---

## Table of Contents
- [Overview](#overview)
- [Getting Started](#getting-started)
- [System Architecture](#system-architecture)
- [Features](#features)
- [Usage Flow](#usage-flow)
- [Reaction Time Computation Logic](#reaction-time-computation-logic)

---

## Overview
This system integrates **Mediapipe Pose**, **Android USB OTG**, and a **presentation clicker (Bluetooth receiver)** to build an experimental platform for reaction time measurement.  

- The presentation clicker’s receiver is connected to the Android phone via **USB OTG**.  
- The clicker’s button press is used to **trigger state transitions** in the system (Red → Yellow → Green).  
- When the **Green** state is activated, the app starts measuring the subject’s **reaction time**.

Reaction time is estimated from **Mediapipe’s 3D pose skeleton output**, specifically by calculating the **relative distance between the two shoulders** as detected by the pose model.  
When the user notices the screen turning green and physically turns their body, the time taken for this motion is recorded as their **reaction time**.

---

## Getting Started
This project runs on Android and uses **Google Mediapipe** for pose detection.

### Development Requirements
1. **IDE:** [Android Studio](https://developer.android.com/studio) (Arctic Fox or newer)  
2. **Android SDK:** API Level 30 (Android 10) or higher  
3. **Mediapipe:** Version [0.10+](https://developers.google.com/mediapipe/solutions/vision/pose_landmarker/android?hl=zh-tw#setup)  
4. **Hardware:**  
   - Android phone supporting **USB OTG**  
   - Bluetooth presentation clicker (standard HID receiver type)

### Installation Steps
Clone the repository:
```sh
git clone https://github.com/Ray-Ream/Mediapipe-Runner-ReactionTime-Test-System.git
```

---

## System Architecture

| Component | Description |
|------------|--------------|
| **Mediapipe Pose** | Real-time pose estimation on Android (used for skeleton tracking). |
| **USB OTG** | Connects a Bluetooth receiver of the presentation clicker to the phone. |
| **Presentation Clicker** | Used to send “start/next” signals (button up/down events). |
| **Reaction Time Module** | Calculates the time difference between visual cue (green screen) and the detected pose change (shoulder distance threshold). |

---

## Features
- Real-time human pose tracking via Mediapipe Pose on Android.  
- External hardware input via USB OTG.  
- Visual feedback system with three states (**Red / Yellow / Green**).  
- Automatic reaction time computation based on shoulder motion.  
- Modular and easily extensible for sports or cognitive research.

## Usage Flow
1. Connect the presentation clicker receiver to the Android device via USB OTG.  
2. Launch the app.  
3. Press the clicker to cycle through system states:  
   - **Red** – Ready  
   - **Yellow** – Prepare  
   - **Green** – Start (reaction time measurement begins)  
4. The system tracks the subject’s movement using Mediapipe Pose.  
5. Reaction time is calculated and displayed.

---

## Reaction Time Computation Logic

The reaction time $T_r$ is defined as:

$$
T_r = t_{pose\_change} - t_{green}
$$

Where:  
- $t_{green}$: The timestamp when the system enters the **green** state.  
- $t_{pose\_change}$: The timestamp when the **shoulder distance** exceeds a predefined threshold, indicating a turn motion.
