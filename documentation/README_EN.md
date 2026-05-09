# 📱 CarsDB Android Application Documentation

## 🧾 General Information
**Project Name:** CarsDB  
**Author:** Zeev Fraiman  
**Date:** May 2024  
**Language:** Java  
**Development Environment:** Android Studio  
**Android Version:** minSdk 28 / targetSdk 34  

---

## 🎯 Project Goals
• **Purpose:** Local accounting of a car database (add, view, update, and delete data).  
• **Importance:** Demonstrating the basics of working with relational databases (SQLite) in Android for beginner developers.  
• **Target Audience:** Students, novice Android developers.

---

## 📌 Application Requirements
**Functional Requirements:**
• Adding a new car (Company, Model, Year, Price).  
• Viewing a list of all records.  
• Deleting a specific record with confirmation.  
• Updating existing data by selected fields.  

**Non-Functional Requirements:**
• **Performance:** Fast access to local DB.  
• **Usability:** Intuitive menu (Junction).  
• **Reliability:** Input validation, crash prevention.  

---

## 🧠 General Architecture
• **Approach:** MVC (Model-View-Controller).  
• **Why:** Simplicity and clarity for an educational project.  
• **Main Components:** 
  - **Model:** `Car` class.
  - **View:** XML layouts.
  - **Controller/Data:** Activities and `HelperDB` class.

---

## 🧩 UML Diagram
`[Junction] -> [InsertCar | ViewData | UpdateData | DeleteCar]`  
`[Activities] -> [HelperDB] -> [SQLite Database]`  
`[HelperDB] <-> [Car]`

---

## 🧩 Class Descriptions

### 📌 Class: Junction
**Role:** Main Menu.  
**Responsibility:** Navigation between application modules.  

### 📌 Class: HelperDB
**Role:** Data Layer.  
**Responsibility:** Database creation, table management, CRUD operations using `SQLiteOpenHelper`. Uses `try-with-resources` for safety.

### 📌 Class: Car
**Role:** Model (Entity).  
**Responsibility:** Storing properties of the "Car" object.

---

## 🔄 Workflow Diagram
1. Launch (`Junction`).
2. Select action (e.g., "Insert").
3. Data entry -> Validation -> Saving to SQLite via `HelperDB`.
4. Navigate to "View Data" -> Loading list via `HelperDB` -> Displaying in `ListView`.

---

## 🎨 UI/UX Analysis
• Interface built on classic Android components (Button, EditText, ListView).  
• Principles: Simplicity and Logic. Each action has its own screen.  

---

## ⚙️ Threading
• In this educational version, operations are performed on the Main Thread due to the small data volume.  
• **Leak Prevention:** Use of `try-with-resources` in `HelperDB`.

---

## 💾 Data Handling
• **Storage:** SQLite (file `all_cars.db`).  
• **Correctness:** Field typing (INTEGER for year, REAL for price), code-level validation.

---

## 🐞 Error Handling
• Check for empty fields.  
• Handling `NumberFormatException` for numeric fields.  
• Confirmation dialogs before deletion.

---

## 📊 Self-Assessment
| Criterion | Rating (1–10) |
| :--- | :--- |
| Architecture | 8 |
| Code | 9 |
| UI/UX | 7 |
| Reliability | 9 |
| **Overall Level** | **8.5** |

---

## 🏁 Conclusion
The project successfully demonstrates the full CRUD cycle using pure SQLite. The main challenge was ensuring safe resource management, which was solved by implementing `try-with-resources`.
