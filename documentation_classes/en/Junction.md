# Activity: Junction

## 1. General information
* **Class Name:** Junction
* **Type:** Activity
* **Purpose:** Main screen and navigation hub of the application. It routes the user to the CRUD screens, initializes notification channels and permissions, and offers importing 10 sample cars from `res/raw/cars_sample.txt` via an `AlertDialog` (automatically prompted when the database is empty and triggerable anytime via a button).
* **Interaction:** Uses `HelperDB.getInstance(this)` for `getCarsCount()` and `addCars()`, initializes `NotificationHelper`, and launches `InsertCar`, `ViewData`, `UpdateData`, and `DeleteCarActivity` via `Intent`.

---

## 2. Class Fields
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| PERMISSION_REQUEST_CODE | static final int (`101`) | Request code for notification permission | In `checkNotificationPermission()` and `onRequestPermissionsResult()` |
| helperDB | HelperDB | Singleton database helper instance | In `checkIfDatabaseEmpty()` and `loadSampleCarsFromRaw()` |

---

## 3. Class Methods

### Method: onCreate
* **Type:** protected
* **Returns:** void
* **Parameters:** `Bundle savedInstanceState`
* **What does the method do:**
  1. Sets the visual layout (`R.layout.activity_junction`).
  2. Acquires `HelperDB.getInstance(this)`.
  3. Initializes the notification channel via `NotificationHelper.createNotificationChannel(this)` and calls `checkNotificationPermission()`.
  4. When `savedInstanceState == null`, calls `checkIfDatabaseEmpty()` to check whether the database is empty.

### Method: checkNotificationPermission / onRequestPermissionsResult
* **Type:** private / public
* **What does the method do:** On Android 13+ (API 33+), checks and requests `POST_NOTIFICATIONS` permission and displays a confirmation `Toast` when granted.

### Method: checkIfDatabaseEmpty
* **Type:** private
* **Returns:** void
* **What does the method do:** Runs `helperDB.getCarsCount() == 0` on a background `Thread`; if empty, posts back to the main thread (checking `isFinishing() || isDestroyed()`) and displays `showLoadSampleDialog(true)`.

### Method: goLoadSample / showLoadSampleDialog
* **Type:** public / private
* **What does the method do:** `goLoadSample(View)` handles the "Load sample cars" button and opens the confirmation `AlertDialog` (`showLoadSampleDialog(false)`). On confirmation, starts `loadSampleCarsFromRaw()`.

### Method: loadSampleCarsFromRaw / parseSampleCars
* **Type:** private
* **What does the method do:** On a background `Thread`, reads `res/raw/cars_sample.txt` via `openRawResource(R.raw.cars_sample)` and `BufferedReader`, parses each line (`code,company,model,year,price`) into `List<Car>`, inserts them in a single transaction via `helperDB.addCars(sampleCars)`, and safely updates the UI on the main thread (`Toast` + `NotificationHelper`).

### Method: goInsert / goView / goUpdate / goDelete
* **Type:** public
* **Returns:** void
* **Parameters:** `View view` (The button that was clicked)
* **What does the method do:** Creates an `Intent` with the Activity context (`this`) and launches the corresponding Activity (`InsertCar`, `ViewData`, `UpdateData`, or `DeleteCarActivity`).

---

## 4. Lifecycle
* **onCreate():** Initializes layout, DB singleton, notification channel, permissions, and initial empty-DB check.

---

## 5. Interface Interaction (UI)
* **Buttons:** Navigation buttons and manual sample import button (wrapped in a `ScrollView`).
* **AlertDialog:** Confirmation dialog for importing the 10 sample cars.
* **XML Connection:** Linked to buttons via `android:onClick` in `activity_junction.xml`.

---

## 7. General logic of the class
It's the "Switchboard" of the app. On startup it configures notifications and checks whether the database is empty — offering to populate it from `res/raw/cars_sample.txt`. Users can navigate to any CRUD screen or trigger sample import at any time.

---

## 8. Simplified explanation
**"Explanation in simple words"**
Think of `Junction` as the **reception desk** of a car dealership. If the showroom catalog is empty when you arrive, the receptionist offers to load 10 ready-made sample cars for you right away, and then directs you to the right office for adding, viewing, updating, or deleting cars.
