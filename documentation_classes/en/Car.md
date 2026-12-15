# Class: Car

## 1. General information
* **Class Name:** Car
* **Type:** Public Data Class (`public class Car`, Model/POJO)
* **Purpose:** This class acts as a template (model) for a car object. It is responsible for storing all the information about a single car in a structured way.
* **Interaction:** It is used by `HelperDB` to pass data to and from the database, and by Activities (`InsertCar`, `ViewData`) to collect or display car information.

---

## 2. Class Fields
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| code | String | Unique identifier for the car (UUID, DB primary key) | In database insert, lookup, and delete operations |
| company | String | The brand/manufacturer of the car | Displayed in lists, used in company search, and saved in DB |
| model | String | The specific model name | Displayed in lists and saved in DB |
| year | int | Manufacturing year | Used for display and updates |
| price | double | The price of the car | Used for storing cost and display |

---

## 3. Class Methods

### Method: Car (Constructor)
* **Type:** public
* **Returns:** None (Constructor)
* **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| code | String | Unique ID (UUID) |
| company | String | Brand |
| model | String | Model |
| year | int | Year |
| price | double | Cost |
* **What does the method do:** Initializes a new instance of the `Car` class with the provided values.
* **When called:** When creating a car object in memory (e.g., when reading from the database or before saving).

### Method: Getters & Setters (`getCode`/`setCode`, `getCompany`/`setCompany`, `getModel`/`setModel`, `getYear`/`setYear`, `getPrice`/`setPrice`)
* **Type:** public
* **What does the method do:** Provide controlled read and write access to the private fields of the class (encapsulation).

### Method: toString
* **Type:** public
* **Returns:** String (Formatted description)
* **Parameters:** None
* **What does the method do:** Converts the object data into a clean multi-line readable string formatted as:
  `Company (Model)\nYear: Year\nPrice: $Price`.
* **When called:** When displaying the car in a `ListView` or an `AlertDialog`.

---

## 7. General logic of the class
This is a "Data Class". It doesn't perform complex logic; it just holds structured data. Imagine a "Form" that you fill out — the `Car` class is that form in the computer's memory.

---

## 8. Simplified explanation
**"Explanation in simple words"**
Think of the `Car` class as a **business card** for a car. Instead of carrying a whole car around (which is heavy), we carry this card that has the brand, model, year, and price written on it. Whenever the app needs to know about a car, it looks at this "card".
