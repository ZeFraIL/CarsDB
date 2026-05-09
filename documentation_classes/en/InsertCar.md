# Activity: InsertCar

## 1. General information
* **Class Name:** InsertCar
* **Type:** Activity
* **Assigning a class:** This screen allows the user to add a new car to the database. It is responsible for collecting user input, validating it, creating a `Car` object, and telling the database to save it.
* **Interaction:** It uses `HelperDB` to save data and returns the user to the `Junction` screen (or stays for more entries).

---

## 2. Variables (class fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| hlp | HelperDB | Connection to the database | To call the `addCar` method |
| etCompany, etModel... | EditText | UI fields for typing | To get text entered by the user |
| stCompany, stModel... | String | Temporary storage of text | To clean and check data before saving |

---

## 3. Classroom Methods

### Method name: onCreate
* **Type:** protected
* **Return value:** void
* **What does the method do:** Initializes the screen, connects the Java variables to the XML UI elements using `findViewById`, and sets up the click listener for the Insert button.
* **When called:** When the Activity starts.

### Method name: insertCarData
* **Type:** public
* **Return value:** void
* **What does the method do:** 
  1. Reads text from all `EditText` fields.
  2. **Validation:** Checks if any field is empty.
  3. **Conversion:** Converts year and price from String to numeric types (`int` and `double`).
  4. **Code Generation:** Uses the current time (`Calendar`) to create a unique ID code for the car.
  5. **Saving:** Creates a `Car` object and calls `hlp.addCar(car)`.
  6. **UI Update:** Shows a success message (`Toast`) and clears the fields.
* **When called:** When the user clicks the "Insert" button.

---

## 4. Lifecycle
* **onCreate():** Setting up the environment.

---

## 5. Interface Interaction (UI)
* **EditText:** Used for typing car details.
* **Button:** Used to submit the form.
* **Toast:** Used to show feedback (messages like "Ok, new car added").

---

## 7. General logic of the class
It's a "Data Entry Form". It waits for the user to finish typing, checks if the information is correct (numbers are numbers, nothing is empty), and then passes the finished "file" (the `Car` object) to the database librarian (`HelperDB`).

---

## 8. Simplified explanation
**"Explanation in simple words"**
Imagine you are at a **registration office**. You are given a form with 4 lines: Brand, Model, Year, Price. 
1. You fill it out.
2. The clerk (the `InsertCar` class) checks if you missed any lines.
3. The clerk stamps the form with the current date/time (the `code`).
4. The clerk then puts this form into a large file cabinet (the database).
