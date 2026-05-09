# Activity: Junction

## 1. General information
* **Class Name:** Junction
* **Type:** Activity
* **Assigning a class:** This is the main screen of the application. Its primary responsibility is to act as a navigation hub (a "junction"), allowing the user to choose which operation they want to perform (Insert, View, Update, or Delete).
* **Interaction:** It launches other Activities (`InsertCar`, `ViewData`, `UpdateData`, `DeleteCarActivity`) using `Intent`.

---

## 2. Variables (class fields)
This class currently doesn't use permanent member variables, as it only handles transitions between screens.

---

## 3. Classroom Methods

### Method name: onCreate
* **Type:** protected
* **Return value:** void
* **Parameters:** `Bundle savedInstanceState`
* **What does the method do:** 
  1. Sets the visual layout using `setContentView(R.layout.activity_junction)`.
  2. Restores saved data if the screen was rotated or restarted.
* **When called:** When the Activity is first launched.

### Method name: goInsert / goView / goUpdate / goDelete
* **Type:** public
* **Return value:** void
* **Parameters:** `View view` (The button that was clicked)
* **What does the method do:** Creates an `Intent` (a message to the Android system) to start the corresponding activity.
* **When called:** When the user taps the respective button on the screen.

---

## 4. Lifecycle
* **onCreate():** Initializes the screen.
* **onSaveInstanceState():** Saves data (like temporary counters) if the system needs to kill the activity to free up memory.

---

## 5. Interface Interaction (UI)
* **Buttons:** Used to trigger navigation.
* **XML Connection:** The methods are linked to the buttons via the `android:onClick` attribute in the layout XML file.

---

## 7. General logic of the class
It's a "Switchboard". It waits for a button click and then tells Android: "Hey, open the Insert screen now!" or "Open the Delete screen now!".

---

## 8. Simplified explanation
**"Explanation in simple words"**
Think of `Junction` as the **reception desk** of a car dealership. When you walk in, the receptionist asks what you want to do. If you want to buy a car, they send you to one office; if you want to sell, to another. The `Junction` screen doesn't do the work itself; it just sends you to the right place.
