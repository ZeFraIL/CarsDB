# Activity: UpdateData

## 1. General information
* **Class Name:** UpdateData
* **Type:** Activity
* **Purpose:** This screen is used to modify existing information in the database. For example, if a car's price or company name changed, the user can update matching records here.
* **Interaction:** Uses `HelperDB.getInstance(this)` to call `updateCarField()` on a background thread and `NotificationHelper` to send system notifications.

---

## 2. Class Fields
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| hlp | HelperDB | Singleton database helper instance | To perform the update |
| rbCompany, rbModel, rbYear, rbPrice | RadioButton | Field selection | Lets the user choose *which* column to update |
| etOld, etNew | EditText | Text inputs | Holds the old value (to match) and the new value |
| bUpdate | Button | Update action button | Triggers the update operation |

---

## 3. Class Methods

### Method: onCreate
* **Type:** protected
* **What does the method do:** Sets the layout (`activity_update_data`), calls `initElements()`, and attaches the click listener to the Update button.

### Method: initElements
* **Type:** private
* **What does the method do:** Links UI elements via `findViewById` and obtains the shared database helper via `HelperDB.getInstance(this)`.

### Method: onClick (Update Button)
* **Type:** public
* **What does the method do:**
  1. Reads and trims the old and new values from the text fields into local variables.
  2. Checks which `RadioButton` is selected to determine the target column (`HelperDB.COMPANY`, `MODEL`, `YEAR`, or `PRICE`).
  3. If a column is selected and both inputs are non-empty, runs `hlp.updateCarField(oldVal, newVal, targetField)` on a background `Thread`.
  4. Posts back to the main thread via `Handler(Looper.getMainLooper())`, checks `if (isFinishing() || isDestroyed()) return;`, clears the input fields, shows a localized `Toast` (`R.string.msg_data_updated`), and sends a notification via `NotificationHelper`.
  5. If inputs or selection are missing, shows a localized warning `Toast` (`R.string.msg_fill_and_select_field`).
* **When called:** When the user taps the "Update" button.

---

## 5. Interface Interaction (UI)
* **RadioButtons:** Single-choice selector ensuring only one column is targeted at a time.
* **EditText:** Inputs for the old and new values (wrapped in a `ScrollView`).
* **Toast:** Localized messages from `strings.xml`.

---

## 7. General logic of the class
It's a "Find and Replace" tool. You tell the app: "Find the car where **Company** is **Toyota**, and change it to **Lexus**." The class identifies your selection, executes the update on a background thread, and safely updates the UI.

---

## 8. Simplified explanation
**"Explanation in simple words"**
Think of a **spreadsheet** where you made a mistake.
1. You pick an eraser and a pencil.
2. You point to the column you want to change (the `RadioButton`).
3. You tell the app what was written there before (`etOld`) and what should be written now (`etNew`).
4. The app updates the big book of cars in the background and lets you know when it's done.
