# Class: Car

## 1. General information
* **Class Name:** Car
* **Type:** Normal Class (POJO - Plain Old Java Object)
* **Assigning a class:** This class acts as a template (model) for a car object. It is responsible for storing all the information about a single car in a structured way.
* **Interaction:** It is used by `HelperDB` to pass data to and from the database, and by Activities (`InsertCar`, `ViewData`) to display or collect car information.

---

## 2. Variables (class fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| code | String | Unique identifier for the car | In database operations and unique identification |
| company | String | The brand/manufacturer of the car | Displayed in lists and saved in DB |
| model | String | The specific model name | Displayed in lists and saved in DB |
| year | int | Manufacturing year | Used for filtering and display |
| price | double | The price of the car | Used for financial calculations and display |

---

## 3. Classroom Methods

### Method name: Car (Constructor)
* **Type:** public
* **Return value:** None (Constructor)
* **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| code | String | Unique ID |
| company | String | Brand |
| model | String | Model |
| year | int | Year |
| price | double | Cost |
* **What does the method do:** It initializes a new instance of the Car class with the provided values.
* **When called:** When we want to create a car object in memory (e.g., when reading from DB or before saving).

### Method name: toString
* **Type:** public
* **Return value:** String (Formatted description)
* **Parameters:** None
* **What does the method do:** It converts the object data into a readable piece of text.
* **When called:** When we display the car in a `ListView` or `Toast`.
* **Note:** The price is multiplied by 1000 in this method, likely for formatting purposes.

---

## 7. General logic of the class
This is a "Data Class". It doesn't perform complex logic; it just holds data. Imagine a "Form" that you fill out – the `Car` class is that form in the computer's memory.

---

## 8. Simplified explanation
**"Explanation in simple words"**
Think of the `Car` class as a **business card** for a car. Instead of carrying a whole car around (which is heavy), we carry this card that has the brand, year, and price written on it. Whenever the app needs to know about a car, it looks at this "card".
