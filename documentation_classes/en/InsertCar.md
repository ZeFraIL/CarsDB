# Activity: InsertCar

## 1. General information
* **Class Name:** InsertCar
* **Type:** Activity
* **Purpose:** This screen allows the user to add a new car to the database. It is responsible for collecting user input, validating it, creating a `Car` object with a unique UUID, and saving it to SQLite on a background thread.
* **Interaction:** Uses the shared `HelperDB.getInstance(this)` singleton to persist data and `NotificationHelper` to display system notifications.

---

## 2. Class Fields
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| hlp | HelperDB | Singleton database helper instance | To call the `addCar` method |
| bInsert | Button | Insert action button | Triggers `insertCarData()` |
| etCompany, etModel, etYear, etPrice | EditText | UI input fields | To read text entered by the user |

---

## 3. Class Methods

### Method: onCreate
* **Type:** protected
* **Returns:** void
* **What does the method do:** Loads the layout (`activity_insert_car`), obtains `HelperDB.getInstance(this)`, calls `initComponents()`, and attaches the click listener to the Insert button.
* **When called:** When the Activity starts.

### Method: initComponents
* **Type:** private
* **Returns:** void
* **What does the method do:** Connects the Java fields (`bInsert`, `etCompany`, `etModel`, `etYear`, `etPrice`) to their XML views via `findViewById`.

### Method: insertCarData
* **Type:** public
* **Returns:** void
* **What does the method do:**
  1. Reads and trims text from all `EditText` fields into local variables.
  2. **Validation:** Checks if any field is empty and shows a localized Toast from `strings.xml` (`R.string.msg_fill_all_fields`).
  3. **Conversion:** Parses year (`int`) and price (`double`) with `NumberFormatException` handling (`R.string.msg_numbers_required`).
  4. **Code Generation:** Generates a guaranteed unique ID using `UUID.randomUUID().toString()`.
  5. **Background Saving (`Thread`):** Creates a `Car` object and calls `hlp.addCar(car)` on a worker `Thread`.
  6. **Safe UI Update (`Handler`):** Posts back to the main thread via `Handler(Looper.getMainLooper())`, checks `if (isFinishing() || isDestroyed()) return;`, clears all fields, displays a localized `Toast` (`R.string.msg_car_added`), and sends a notification via `NotificationHelper`.
* **When called:** When the user taps the "Insert" button.

---

## 4. Lifecycle
* **onCreate():** Sets up the layout, singleton helper, and UI listeners.

---

## 5. Interface Interaction (UI)
* **EditText:** Fields for typing car details (wrapped in a `ScrollView` for smaller screens and keyboard visibility).
* **Button:** Submits the form.
* **Toast:** Localized feedback messages from `strings.xml`.

---

## 7. General logic of the class
It's a "Data Entry Form". It waits for the user to finish typing, verifies that all fields are filled and numeric fields are valid numbers, assigns a unique `UUID`, and passes the `Car` object to the database librarian (`HelperDB`) on a background thread.

---

## 8. Simplified explanation
**"Explanation in simple words"**
Imagine you are at a **registration office**. You are given a form with 4 lines: Brand, Model, Year, Price.
1. You fill it out.
2. The clerk (the `InsertCar` class) checks that no line was missed and that numbers are valid.
3. The clerk assigns a unique serial number (`UUID`) to the form.
4. The clerk files the form in the big cabinet (the database) and hands you a receipt (notification).
