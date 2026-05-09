# Activity: DeleteCarActivity

## 1. General information
* **Class Name:** DeleteCarActivity
* **Type:** Activity
* **Assigning a class:** This screen provides a simple way to delete a car from the database by typing its model name. It is responsible for taking the model name from the user and instructing the database to remove all matching entries.
* **Interaction:** It uses `HelperDB.deleteByModel()` to perform the deletion.

---

## 2. Variables (class fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| etCarModelToDelete | EditText | Input field | For typing the car model |
| btnDeleteCar | Button | Action button | To trigger the deletion |
| helperDB | HelperDB | DB Connection | To call the delete method |

---

## 3. Classroom Methods

### Method name: onCreate
* **Type:** protected
* **What does the method do:** Links UI elements and sets the click listener for the delete button.

### Method name: onClick (Delete Button)
* **Type:** public
* **What does the method do:** 
  1. Gets the text from the `EditText`.
  2. Checks if the field is not empty.
  3. If valid, calls `helperDB.deleteByModel(model)`.
  4. Shows a "Success" Toast and clears the field.
  5. If empty, shows a warning Toast.
* **When called:** When the user taps the Delete button.

---

## 5. Interface Interaction (UI)
* **EditText:** User types the model name here.
* **Button:** Triggers the action.
* **Toast:** Informs the user about the result.

---

## 7. General logic of the class
It's a "Delete by Name" tool. The user specifies a criteria (the model name), and the app tells the database manager: "Go through the records and delete every car that has this model name."

---

## 8. Simplified explanation
**"Explanation in simple words"**
Imagine you have a **stack of papers**, each representing a car.
1. You write "Corolla" on a piece of scrap paper.
2. You give it to the manager (the `DeleteCarActivity`).
3. The manager goes through the stack and throws away every paper that says "Corolla" on it.
4. The manager tells you, "Done! Those cars are gone."
