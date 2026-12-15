# Activity: SplashActivity

## 1. General information
* **Class Name:** SplashActivity
* **Type:** Activity (Startup / `LAUNCHER` Activity)
* **Purpose:** Displays the startup splash screen featuring `R.drawable.logo` and automatically navigates to `Junction` after 4 seconds.
* **Interaction:** Registered as the `MAIN` / `LAUNCHER` entry point in `AndroidManifest.xml`, launches `Junction` via `Intent`, and calls `finish()` so it is removed from the back stack.

---

## 2. Class Fields
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| SPLASH_DELAY_MS | static final long (`4000L`) | Delay before navigation (4 seconds) | In `onCreate()` |
| handler | Handler | Main-thread scheduler (`Looper.getMainLooper()`) | In `onCreate()` and `onDestroy()` |
| navigateRunnable | Runnable | Navigates to `Junction` after checking `isFinishing() \|\| isDestroyed()` | In `onCreate()` and `onDestroy()` |

---

## 3. Class Methods

### Method: onCreate
* **Type:** protected
* **Returns:** void
* **What does the method do:** Sets the layout `R.layout.activity_splash` displaying the app logo and schedules `navigateRunnable` after 4 seconds using `handler.postDelayed`.

### Method: onDestroy
* **Type:** protected
* **Returns:** void
* **What does the method do:** Cancels pending callbacks via `handler.removeCallbacks(navigateRunnable)` to prevent memory leaks or unintended navigation if the user exits before 4 seconds elapse.

---

## 5. Interface Interaction (UI)
* **ImageView (`ivLogo`):** Displays `@drawable/logo` centered in `activity_splash.xml` with `@string/cd_app_logo` content description.

---

## 7. General logic of the class
A lightweight startup splash screen. It shows the app logo for 4 seconds, transitions smoothly into `Junction`, and finishes itself so pressing Back from the main menu exits the app cleanly.

---

## 8. Simplified explanation
**"Explanation in simple words"**
Think of `SplashActivity` as the **welcome sign** at the entrance of a car dealership. You see the dealership logo for 4 seconds while the doors open, and then you step straight into the reception area (`Junction`).
