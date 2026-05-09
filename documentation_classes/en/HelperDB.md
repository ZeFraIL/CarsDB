# Class: HelperDB

## 1. General information
* **Class Name:** HelperDB
* **Type:** Data Layer / Database Helper (Extends `SQLiteOpenHelper`)
* **Assigning a class:** This class is the "librarian" of the application. It is responsible for creating, updating, and managing the local SQLite database. It handles all "CRUD" operations (Create, Read, Update, Delete).
* **Interaction:** It is called by Activities when they need to save or retrieve data. It works closely with the `Car` class to transform database rows into Java objects.

---

## 2. Variables (class fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| DB_FILE | String | The name of the database file on the phone | In the constructor |
| TABLE_CARS | String | The name of the cars table | In all SQL queries |
| CODE, COMPANY... | String | Column names for the table | To identify fields in the database |

---

## 3. Classroom Methods

### Method name: onCreate
* **Type:** public
* **Return value:** void
* **Parameters:** `SQLiteDatabase db`
* **What does the method do:** It runs the SQL command `CREATE TABLE` to set up the database structure when the app is installed for the first time.
* **When called:** Automatically by the system when the database is first created.

### Method name: addCar
* **Type:** public
* **Return value:** void
* **Parameters:** `Car car` (The object to save)
* **What does the method do:** 
  1. Opens the database for writing.
  2. Puts the car's data into a `ContentValues` object (like a container).
  3. Inserts that container into the table.
* **When called:** When the user clicks "Insert" in the `InsertCar` activity.

### Method name: allData
* **Type:** public
* **Return value:** `ArrayList<Car>` (A list of all cars)
* **What does the method do:** 
  1. Opens the database for reading.
  2. Uses a `Cursor` to go through every row in the table.
  3. For each row, creates a `Car` object and adds it to the list.
* **When called:** In the `ViewData` activity to show the full list.

---

## 4. Lifecycle
This is not an Activity, so it doesn't have a standard Android lifecycle. However, it manages the **Database Lifecycle** (Create -> Open -> Close).

---

## 5. Interaction with other components
* **SQLite:** Directly executes SQL commands.
* **Activities:** Provides data to them so they can display it to the user.

---

## 7. General logic of the class
It acts as a bridge between the app's Java code and the storage on the phone. It hides the complex SQL language so the programmer can just say "addCar" or "allData".

---

## 8. Simplified explanation
**"Explanation in simple words"**
Think of `HelperDB` as a **warehouse manager**. 
- `onCreate`: Building the warehouse.
- `addCar`: Taking a new car and parking it in a specific spot.
- `allData`: Going through the warehouse and making a list of every car currently parked there.
- `deleteByCode`: Finding a specific car and removing it from the warehouse.
