# 📱 CarsDB Android Application Documentation

## 🧾 General Information
**Project Name:** CarsDB  
**Author:** Zeev Fraiman  
**Update Date:** May 2026  
**Language:** Java  
**Development Environment:** Android Studio  
**Android Version:** minSdk 28 / targetSdk 34  

---

## 🎯 Project Goals
• **Purpose:** Local car database accounting (add, search, view, update, and delete records).  
• **Importance:** Demonstrating clean code principles, the Singleton pattern, responsive layout design (Material Design & Dark Mode), and safe SQLite threading in Android.  
• **Target Audience:** Students, Android developers.

---

## 📌 Application Requirements
**Functional Requirements:**
• Startup splash screen (`SplashActivity`) displaying `res/drawable/logo.png` and automatically transitioning to `Junction` after 4 seconds.  
• Adding a new car with automatic UUID code generation.  
• Importing 10 sample cars from the built-in `res/raw/cars_sample.txt` file via confirmation dialog (auto-prompted when the DB is empty and available anytime via button).  
• Viewing the complete database list and filtering cars by company/brand.  
• Deleting a specific record with confirmation and status notification.  
• Updating existing fields with targeted criteria.  

**Non-Functional Requirements:**
• **Performance & Thread Safety:** SQLite operations executed in background threads with Activity lifecycle checks (`isFinishing()` / `isDestroyed()`).  
• **Singleton Pattern:** Thread-safe `HelperDB` instance management using `getApplicationContext()`.  
• **Adaptive UI:** Wrapped inside `ScrollView`, responsive padding, full Dark Mode support.  
• **Localization:** All user-facing strings centralized in `res/values/strings.xml`.  
• **Notifications:** System status bar notifications (`NotificationCompat`) with runtime permission handling (`POST_NOTIFICATIONS`).

---

## 🧠 General Architecture
• **Approach:** MVC (Model-View-Controller) + Data Singleton.  
• **Main Components:** 
  - **Model:** `Car` class.
  - **View:** XML layouts with `ScrollView` and Material 3 theme integration.
  - **Controller/Data:** Activities, Singleton `HelperDB`, and `NotificationHelper`.

---

## 🧩 UML Diagram
`[SplashActivity (4s)] -> [Junction] -> [InsertCar | ViewData | UpdateData | DeleteCarActivity]`  
`[Activities] -> [HelperDB (Singleton)] -> [SQLite Database]`  
`[HelperDB] <-> [Car]`  
`[Activities] -> [NotificationHelper] -> [Android System Notifications]`

---

## 🧩 Class Descriptions

### 📌 Class: Junction
**Role:** Main Menu and navigation hub.  
**Responsibility:** Module navigation, notification channel setup, handling `POST_NOTIFICATIONS` runtime permission responses in `onRequestPermissionsResult`, and importing 10 sample cars from `res/raw/cars_sample.txt` via `AlertDialog` (auto-prompt on empty DB and manual button).  

### 📌 Class: HelperDB (Singleton)
**Role:** Data Layer.  
**Responsibility:** Database connection management (`all_cars.db`), providing `addCar`, `addCars` (transactional batch insert), `getCarsCount`, `allData`, `getCarsByCompany`, `deleteByCode`, `deleteByModel`, and `updateCarField` methods.

### 📌 Class: NotificationHelper
**Role:** Notification Helper Layer.  
**Responsibility:** `NotificationChannel` management and status bar notification dispatching.

### 📌 Class: Car
**Role:** Model (Entity).  
**Responsibility:** Car properties storage and formatted output string generation via `toString()`.

---

## 📊 Self-Assessment
| Criterion | Rating (1–10) |
| :--- | :--- |
| Architecture | 9 |
| Code | 9.5 |
| UI/UX | 9 |
| Reliability | 9.5 |
| **Overall Level** | **9.3** |
