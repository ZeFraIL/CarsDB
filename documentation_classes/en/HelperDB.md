# Class: HelperDB

## 1. General information
* **Class Name:** HelperDB
* **Type:** Data Layer / Database Helper (Extends `SQLiteOpenHelper`, implements Singleton pattern)
* **Purpose:** Manages the local SQLite database (`all_cars.db`). Handles all CRUD operations (Create, Read, Update, Delete).
* **Singleton Pattern:** Managed via a thread-safe `getInstance(Context context)` method using `getApplicationContext()` to prevent Context leaks.

---

## 2. Class Fields
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| instance | HelperDB | Single shared instance | In `getInstance()` |
| DB_FILE | String | Database file name (`all_cars.db`) | Constructor |
| TABLE_CARS | String | Table name (`Cars`) | SQL queries |
| CODE, COMPANY... | String | Column name constants | SQL queries |

---

## 3. Class Methods

### Method: getInstance
* **Type:** public static synchronized
* **Returns:** HelperDB
* **Parameters:** `Context context`
* **Purpose:** Returns the thread-safe shared `HelperDB` instance.

### Method: addCar
* **Type:** public
* **Parameters:** `Car car`
* **Purpose:** Inserts a `Car` record into the database using `CONFLICT_REPLACE` on the primary key (`CODE`).

### Method: addCars
* **Type:** public
* **Parameters:** `List<Car> cars`
* **Purpose:** Batch-inserts a list of `Car` objects inside a single SQLite transaction (`beginTransaction` / `setTransactionSuccessful` / `endTransaction`) with `CONFLICT_REPLACE` to avoid duplicates.

### Method: getCarsCount
* **Type:** public
* **Returns:** `int`
* **Purpose:** Returns the total number of rows in the `Cars` table (`SELECT COUNT(*)`), used to check whether the database is empty.

### Method: getCarsByCompany
* **Type:** public
* **Returns:** `ArrayList<Car>`
* **Parameters:** `String companyQuery`
* **Purpose:** Queries and returns cars matching the given company substring (`LIKE`).

### Method: allData
* **Type:** public
* **Returns:** `ArrayList<Car>`
* **Purpose:** Retrieves all car records from the table.

### Method: deleteByCode / deleteByModel
* **Type:** public
* **Purpose:** Deletes entries by unique code or model name.

### Method: updateCarField
* **Type:** public
* **Purpose:** Updates a specific field value for matching records.
