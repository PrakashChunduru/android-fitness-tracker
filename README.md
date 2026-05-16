# 💪 Android Fitness Tracker

> A comprehensive fitness tracking app with real-time step counting via device sensor,
> 5 workout types with calorie estimation, BMI calculator, and a detailed activity log.

[![Android](https://img.shields.io/badge/Android-API%2024%2B-green?logo=android)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9.22-purple?logo=kotlin)](https://kotlinlang.org)
[![Room](https://img.shields.io/badge/Room-2.6.1-blue)](https://developer.android.com/training/data-storage/room)

---

## 📸 Screenshots

```
╔═══════════════╗  ╔═══════════════╗  ╔═══════════════╗  ╔═══════════════╗
║  Stats Cards  ║  ║   Workouts    ║  ║  BMI Calc     ║  ║  Activity Log ║
║               ║  ║               ║  ║               ║  ║               ║
║ 1,240  Steps  ║  ║ [🏃 Run]      ║  ║ Weight: 70kg  ║  ║ 🏃 Running    ║
║ 312    Kcal   ║  ║ [🚴 Cycle]    ║  ║ Height: 175cm ║  ║ 30min 320kcal ║
║ 0.99   KM     ║  ║ [💪 Gym]      ║  ║ BMI: 22.9     ║  ║ 09:35 today   ║
║ 3 workouts    ║  ║ [🧘 Yoga]     ║  ║ Normal ✅     ║  ║               ║
║ 135 min total ║  ║ [🏊 Swim]     ║  ║ Ideal: ~68kg  ║  ║ 💪 Gym        ║
╚═══════════════╝  ╚═══════════════╝  ╚═══════════════╝  ╚═══════════════╝
```

## 🎬 Demo

| Time | Action | Result |
|---|---|---|
| 0:00 | Open app | Stats show zeros |
| 0:08 | Walk with device | Steps auto-count via sensor |
| 0:18 | Tap 🏃 Run | Toast "+320 kcal", log entry added |
| 0:38 | Calculate BMI | "22.4 – Normal ✅" shown |
| 0:50 | View log | Timestamped workout history |

## ✨ Features

| Feature | Details |
|---|---|
| 👟 Step Counter | Real hardware step sensor via SensorManager |
| 🏋️ 5 Workout Types | Running, Cycling, Gym, Yoga, Swimming |
| 🔥 Calorie Estimator | Calories burned per workout type |
| ⏱️ Duration Tracking | Total minutes exercised today |
| 🧮 BMI Calculator | Weight + height → BMI + ideal weight |
| 📋 Activity Log | Timestamped history of all workouts |
| 📊 Stats Dashboard | Steps, calories, distance, workout count |

## 🛠 Tech Stack

| Component | Library |
|---|---|
| Language | Kotlin 1.9.22 |
| Sensor | SensorManager (TYPE_STEP_COUNTER) |
| Storage | Room Database 2.6.1 |
| UI | Material Design 1.11.0 |
| Min SDK | API 24 (Android 7.0) |

## ⚙️ Setup
```bash
git clone https://github.com/PrakashChunduru/android-fitness-tracker.git
# Open in Android Studio → Sync → Run on physical device (emulator has limited sensor support)
```

> ⚠️ Step counter requires a **physical Android device** — emulators don't have a step sensor.

## 📄 License
MIT © 2026 Sai Prakash Chunduru
