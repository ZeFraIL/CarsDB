# Activity: UpdateData

## 1. General information
* **Class Name:** UpdateData
* **Type:** Activity
* **Assigning a class:** This screen is used to modify existing information in the database. For example, if a car's price has changed, the user can use this screen to update it.
* **Interaction:** It uses `HelperDB.updateCarField()` to change data in the SQLite database.

---

## 2. Variables (class fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| hlp | HelperDB | Database connection | To perform the update |
| rbCompany, rbModel... | RadioButton | Choice of field | To let the user choose *what* to update |
| etOld, etNew | EditText | Text input | To know the old value (for search) and the new value |

---

## 3. Classroom Methods

### Method name: onCreate
* **Type:** protected
* **What does the method do:** Initializes the UI elements and sets a listener for the Update button.

### Method name: onClick (Update Button)
* **Type:** public
* **What does the method do:** 
  1. Reads the old and new values from the text fields.
  2. Checks which `RadioButton` is selected to determine which column (Company, Model, Year, or Price) should be changed.
  3. Calls `hlp.updateCarField(oldValue, newValue, columnName)`.
  4. Clears the inputs for the next operation.
* **When called:** When the user clicks the "Update" button.

---

## 5. Interface Interaction (UI)
* **RadioButtons:** These work like a "Multiple Choice" question. Only one can be selected at a time.
* **EditText:** Used to specify which record to find and what the new info is.

---

## 7. General logic of the class
It's a "Find and Replace" tool. You tell the app: "Find the car where the **Company** is **Toyota**, and change it to **Lexus**." The class identifies your choice, packages the request, and sends it to the database.

---

## 8. Simplified explanation
**"Explanation in simple words"**
Think of a **spreadsheet** where you made a mistake.
1. You pick an eraser and a pencil.
2. You point to the cell you want to change (the `RadioButton`).
3. You tell the app what was written there before (`etOld`) and what should be written now (`etNew`).
4. The app goes into the big book of cars and swaps the old text for the new one.
