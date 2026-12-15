# מחלקה: HelperDB

## 1. מידע כללי
* **שם המחלקה:** HelperDB
* **סוג:** שכבת הנתונים / מסייע בסיס נתונים (`public class`, יורש מ-`SQLiteOpenHelper`, מממש תבנית Singleton)
* **ייעוד המחלקה:** אחראית על יצירה, עדכון וניהול בסיס הנתונים המקומי מסוג SQLite (`all_cars.db`). היא מבצעת את כל פעולות ה-CRUD (יצירה, קריאה, עדכון ומחיקה) וכן חיפוש לפי יצרן.
* **תבנית Singleton:** מופע המחלקה מנוהל דרך מתודה אחת ובטוחה לריבוי תהליכים (`getInstance(Context context)`) המשתמשת ב-`getApplicationContext()` כדי למנוע דליפות זיכרון של `Context`.
* **ניהול משאבים:** כל פתיחה של `SQLiteDatabase` ו-`Cursor` עטופה ב-`try-with-resources` לסגירה אוטומטית ובטוחה.

---

## 2. משתנים (שדות המחלקה)
| שם | סוג | מטרה | איפה בשימוש |
| :--- | :--- | :--- | :--- |
| instance | HelperDB | המופע היחיד של המחלקה (Singleton) | במתודה `getInstance()` |
| DB_FILE | String | שם קובץ בסיס הנתונים (`all_cars.db`) | בבנאי (Constructor) |
| TABLE_CARS | String | שם טבלת הרכבים (`Cars`) | בכל שאילתות ה-SQL |
| CODE, COMPANY, MODEL, YEAR, PRICE | String | שמות העמודות בטבלה | בשאילתות SQL (כאשר `CODE` הוא `PRIMARY KEY`) |

---

## 3. מתודות (שיטות)

### שם המתודה: getInstance
* **סוג:** public static synchronized
* **ערך חזור:** `HelperDB`
* **פרמטרים:** `Context context`
* **מה המתודה עושה:** מחזירה את המופע היחיד והמשותף של `HelperDB` בצורה בטוחה לריבוי תהליכים (Thread-Safe).

### שם המתודה: onCreate / onUpgrade
* **סוג:** public
* **ערך חזור:** void
* **מה המתודה עושה:** `onCreate` יוצרת את הטבלה `Cars` עם `CODE TEXT PRIMARY KEY`. המתודה `onUpgrade` מוחקת את הטבלה הקיימת ויוצרת אותה מחדש בעת שדרוג גרסת בסיס הנתונים.

### שם המתודה: addCar
* **סוג:** public
* **ערך חזור:** void
* **פרמטרים:** `Car car` (האובייקט לשמירה)
* **מה המתודה עושה:** מכניסה את נתוני הרכב לטבלה באמצעות `ContentValues` ו-`insertWithOnConflict` עם `SQLiteDatabase.CONFLICT_REPLACE`.

### שם המתודה: addCars
* **סוג:** public
* **ערך חזור:** void
* **פרמטרים:** `List<Car> cars`
* **מה המתודה עושה:** מכניסה רשימת רכבים באצווה אחת בתוך טרנזקציית SQLite (`beginTransaction` / `setTransactionSuccessful` / `endTransaction`) עם `CONFLICT_REPLACE` למניעת כפילויות.

### שם המתודה: getCarsCount
* **סוג:** public
* **ערך חזור:** `int`
* **מה המתודה עושה:** מחזירה את מספר הרשומות בטבלה `Cars` (`SELECT COUNT(*)`), ומשמשת לבדיקה אם בסיס הנתונים ריק.

### שם המתודה: allData
* **סוג:** public
* **ערך חזור:** `ArrayList<Car>`
* **מה המתודה עושה:** שולפת את כל הרכבים מהטבלה `Cars` באמצעות `Cursor` ומחזירה אותם כרשימת אובייקטי `Car`.

### שם המתודה: getCarsByCompany
* **סוג:** public
* **ערך חזור:** `ArrayList<Car>`
* **פרמטרים:** `String companyQuery`
* **מה המתודה עושה:** מבצעת חיפוש חלקי לפי יצרן (`COMPANY LIKE ?` עם `%companyQuery%`) ומחזירה רשימה של הרכבים התואמים.

### שם המתודה: deleteByCode / deleteByModel
* **סוג:** public
* **ערך חזור:** void
* **מה המתודה עושה:** מוחקת רשומות מהטבלה לפי קוד ייחודי (`CODE`) או לפי שם דגם (`MODEL`) באמצעות שאילתה פרמטרית.

### שם המתודה: updateCarField
* **סוג:** public
* **ערך חזור:** void
* **פרמטרים:** `String oldVal`, `String newVal`, `String field`
* **מה המתודה עושה:** מעדכנת ערך בעמודה שנבחרה עבור כל הרשומות התואמות לערך הישן.

---

## 7. לוגיקה כללית
המחלקה משמשת כגשר מרכזי ויחיד בין קוד ה-Java של האפליקציה לבין מסד הנתונים SQLite. היא מסתירה את פרטי ה-SQL ומבטיחה גישה בטוחה ונקייה למשאבים.

---

## 8. הסבר פשוט
**"הסבר במילים פשוטות"**
חשבו על `HelperDB` כעל **מנהל מחסן יחיד** (Singleton).
- `getInstance`: פנייה תמיד לאותו מנהל מחסן אחד.
- `addCar`: קבלת רכב חדש והחנייתו במקום מסודר לפי מספר זיהוי ייחודי.
- `allData` / `getCarsByCompany`: הכנת רשימת כל הרכבים או סינון לפי יצרן.
- `deleteByCode` / `deleteByModel` / `updateCarField`: הוצאת רכבים מהמחסן או עדכון פרטיהם.
