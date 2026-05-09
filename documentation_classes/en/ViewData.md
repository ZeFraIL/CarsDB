# Activity: ViewData

## 1. General information
* **Class Name:** ViewData
* **Type:** Activity
* **Assigning a class:** This screen is used to display all the cars stored in the database. It allows the user to browse the list and perform actions on specific items, such as deleting them.
* **Interaction:** It calls `HelperDB.allData()` to get the list of cars and `HelperDB.deleteByCode()` to remove them.

---

## 2. Variables (class fields)
| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| helperDB | HelperDB | Connection to DB | To fetch and delete records |
| lvCars | ListView | UI List component | To display the rows of cars |
| alCars | ArrayList<Car> | List of Car objects | To hold the data in memory |
| adapter | ArrayAdapter | Bridge for the list | To translate the Car list into visual items for the ListView |

---

## 3. Classroom Methods

### Method name: viewAll
* **Type:** public
* **Return value:** void
* **What does the method do:** 
  1. Requests all car data from `helperDB`.
  2. Creates a list of Strings (descriptions) for the cars.
  3. Sets up an `ArrayAdapter` to link these Strings to the `ListView`.
  4. Defines what happens when an item is clicked (opens a dialog).
* **When called:** When the user clicks the "View All" button on this screen.

### Method name: onItemClick (Inside Listener)
* **Type:** public
* **What does the method do:** 
  1. Opens an `AlertDialog` (pop-up window).
  2. Shows the full details of the clicked car.
  3. Provides a "Delete" button. If clicked, it asks for confirmation and then calls `helperDB.deleteByCode()`.
* **When called:** When the user taps a car name in the list.

---

## 5. Interface Interaction (UI)
* **ListView:** The main area showing the list of cars.
* **AlertDialog:** Pop-up windows for details and confirmation.
* **ArrayAdapter:** Takes a list of Java objects and converts them into rows that the `ListView` can understand.

---

## 7. General logic of the class
It's a "List Viewer". It asks the database manager for all the cars, puts them into a list on the screen, and then watches for clicks. If you click a car, it shows you a card with more info and gives you the option to throw that card away (delete).

---

## 8. Simplified explanation
**"Explanation in simple words"**
Imagine you have a **photo album** of cars.
1. When you open the album (`ViewData`), the app puts all the photos inside.
2. If you tap on a photo, you see the details written on the back of it.
3. If you decide you don't like that car anymore, you can press "Delete" to tear that photo out of the album and throw it in the trash.
