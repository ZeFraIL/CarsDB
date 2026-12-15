# Activity: ViewData

## 1. General information
* **Class Name:** ViewData
* **Type:** Activity
* **Purpose:** This screen displays and searches cars stored in the database. It automatically loads all cars when opened, supports filtering by company name, and lets the user navigate to update data or delete a selected record.
* **Interaction:** Uses `HelperDB.getInstance(this)` to call `allData()`, `getCarsByCompany()`, and `deleteByCode()`, opens `UpdateData` via `Intent`, and sends notifications via `NotificationHelper`.

---

## 2. Class Fields
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| helperDB | HelperDB | Singleton database helper instance | To load, search, and delete records |
| lvCars | ListView | UI list component | Displays car rows |
| alCars | ArrayList<Car> | List of `Car` objects | Holds loaded or filtered records in memory |
| info | ArrayList<String> | List of formatted string descriptions | Passed into `ArrayAdapter` for rendering |
| adapter | ArrayAdapter<String> | Bridge for the list | Translates string descriptions into visual items for `ListView` |

---

## 3. Class Methods

### Method: onCreate
* **Type:** protected
* **Returns:** void
* **What does the method do:** Sets the layout (`activity_view_data`), binds `lvCars`, acquires `HelperDB.getInstance(this)`, and immediately calls `viewAll(null)` to load all cars automatically.

### Method: viewAll
* **Type:** public
* **Returns:** void
* **What does the method do:**
  1. Queries all car records from `helperDB.allData()` on a background `Thread`.
  2. Posts the result back to the UI thread via `Handler(Looper.getMainLooper())`, guarding against destroyed states with `if (isFinishing() || isDestroyed()) return;`.
  3. Sets up `ArrayAdapter` to bind the descriptions to `ListView`.
  4. Attaches an `OnItemClickListener` to open an action dialog when a car is tapped.
* **When called:** Automatically in `onCreate`, when tapping "View All", when submitting an empty company search, or after deleting a car.

### Method: onItemClick (Inside Listener)
* **Type:** public
* **What does the method do:**
  1. Opens an `AlertDialog` using localized strings from `strings.xml` showing the full details of the selected car (`selectedCar.toString()`).
  2. Provides **"Update this item"** — launches `UpdateData` via an `Intent`.
  3. Provides **"Delete this item"** — opens a confirmation `AlertDialog`, then calls `helperDB.deleteByCode(selectedCar.getCode())` on a background `Thread`.
  4. Posts back to the main thread (checking `isFinishing() || isDestroyed()`), shows a `Toast`, sends a notification via `NotificationHelper`, and refreshes the list with `viewAll(null)`.
* **When called:** When the user taps a car in the list.

### Method: byCompany
* **Type:** public
* **Returns:** void
* **What does the method do:**
  1. Opens an `AlertDialog` with an `EditText` input for entering a company name query.
  2. If the input is empty, calls `viewAll(null)` to display all records.
  3. Otherwise runs `helperDB.getCarsByCompany(query)` (substring `LIKE` match) on a background `Thread`.
  4. Posts the filtered results back to the UI thread (with `isFinishing() || isDestroyed()` check) and updates `lvCars`.
* **When called:** When the user taps the search-by-company button.

---

## 5. Interface Interaction (UI)
* **ListView:** Main scrollable area displaying the list of cars.
* **AlertDialog:** Pop-up dialogs for car details, delete confirmation, and company search input.
* **ArrayAdapter:** Converts the list of formatted car strings into rows for `ListView`.

---

## 7. General logic of the class
It's a "List Viewer & Searcher". As soon as the screen opens, it fetches all cars from the database on a background thread, renders them on screen, and handles user interactions such as filtering by company, jumping to update data, or deleting a record.

---

## 8. Simplified explanation
**"Explanation in simple words"**
Imagine you have a **photo album** of cars.
1. When you open the album (`ViewData`), all photos are already loaded inside.
2. You can quickly filter photos by brand using search (`byCompany`).
3. When you tap a photo, you see the details written on the back and can either go edit the information or tear the photo out and throw it away (delete).
