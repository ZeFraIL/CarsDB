# Activity: DeleteCarActivity

## 1. General information
* **Class Name:** DeleteCarActivity
* **Type:** Activity
* **Purpose:** This screen provides a simple way to delete cars from the database by entering their model name. It takes the model name from the user and deletes all matching entries on a background thread.
* **Interaction:** Uses `HelperDB.getInstance(this)` to call `deleteByModel()` and `NotificationHelper` to send system notifications.

---

## 2. Class Fields
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| etCarModelToDelete | EditText | Input field | For typing the car model |
| btnDeleteCar | Button | Action button | To trigger the deletion |
| helperDB | HelperDB | Singleton database helper instance | To call the delete method |

---

## 3. Class Methods

### Method: onCreate
* **Type:** protected
* **What does the method do:** Sets the layout (`activity_delete_car`), binds UI views, obtains `HelperDB.getInstance(this)`, and sets the click listener on the delete button.

### Method: onClick (Delete Button)
* **Type:** public
* **What does the method do:**
  1. Reads and trims the text from `etCarModelToDelete`.
  2. Checks if the field is not empty.
  3. If valid, starts a background `Thread` and calls `helperDB.deleteByModel(model)`.
  4. Posts back to the main thread via `Handler(Looper.getMainLooper())`, checks `if (isFinishing() || isDestroyed()) return;`, shows a localized `Toast` (`R.string.msg_car_deleted`), clears the input field, and sends a notification via `NotificationHelper`.
  5. If empty, shows a localized warning `Toast` (`R.string.msg_enter_model`).
* **When called:** When the user taps the Delete button.

---

## 5. Interface Interaction (UI)
* **EditText:** Where the user enters the model name.
* **Button:** Triggers the delete operation.
* **Toast:** Localized messages from `strings.xml` reporting the result.

---

## 7. General logic of the class
It's a "Delete by Name" tool. The user specifies a criterion (the model name), and the app instructs the database manager on a background thread: "Go through the records and delete every car that has this model name," then safely notifies the user.

---

## 8. Simplified explanation
**"Explanation in simple words"**
Imagine you have a **stack of papers**, each representing a car.
1. You write "Corolla" on a piece of scrap paper.
2. You give it to the manager (the `DeleteCarActivity`).
3. The manager goes through the stack and throws away every paper that says "Corolla" on it.
4. The manager tells you, "Done! Those cars are gone."
