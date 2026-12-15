# אקטיביטי: Junction

## 1. מידע כללי
* **שם המחלקה:** Junction
* **סוג:** Activity (אקטיביטי / מסך)
* **ייעוד המחלקה:** המסך הראשי ומרכז הניווט של האפליקציה. הוא מנתב בין מסכי ה-CRUD, מאתחל את ערוץ ההתראות והרשאותיהן, ומאפשר לייבא 10 רכבים לדוגמה מהקובץ `res/raw/cars_sample.txt` דרך `AlertDialog` (מוצע אוטומטית כשה-DB ריק וזמין בכל עת בלחיצת כפתור).
* **אינטראקציה:** משתמש ב-`HelperDB.getInstance(this)` עבור `getCarsCount()` ו-`addCars()`, מאתחל את `NotificationHelper`, ומפעיל את `InsertCar`, `ViewData`, `UpdateData` ו-`DeleteCarActivity` באמצעות `Intent`.

---

## 2. משתנים (שדות המחלקה)
| שם | סוג | מטרה | איפה בשימוש |
| :--- | :--- | :--- | :--- |
| PERMISSION_REQUEST_CODE | static final int (`101`) | קוד בקשת הרשאה להתראות | ב-`checkNotificationPermission()` וב-`onRequestPermissionsResult()` |
| helperDB | HelperDB | מופע ה-Singleton של בסיס הנתונים | ב-`checkIfDatabaseEmpty()` וב-`loadSampleCarsFromRaw()` |

---

## 3. מתודות (שיטות)

### שם המתודה: onCreate
* **סוג:** protected
* **ערך חזור:** void
* **פרמטרים:** `Bundle savedInstanceState`
* **מה המתודה עושה:**
  1. מגדירה את העיצוב (`R.layout.activity_junction`).
  2. מקבלת את `HelperDB.getInstance(this)`.
  3. מאתחלת את ערוץ ההתראות דרך `NotificationHelper.createNotificationChannel(this)` וקוראת ל-`checkNotificationPermission()`.
  4. אם `savedInstanceState == null`, קוראת ל-`checkIfDatabaseEmpty()` כדי לבדוק אם בסיס הנתונים ריק.

### שם המתודה: checkNotificationPermission / onRequestPermissionsResult
* **סוג:** private / public
* **מה המתודה עושה:** ב-Android 13+ (API 33+) בודקת ומבקשת הרשאת `POST_NOTIFICATIONS`, ומציגה `Toast` אישור אם ההרשאה אושרה.

### שם המתודה: checkIfDatabaseEmpty
* **סוג:** private
* **ערך חזור:** void
* **מה המתודה עושה:** בודקת בתהליך רקע (`Thread`) אם `helperDB.getCarsCount() == 0`; אם ה-DB ריק, חוזרת ל-UI Thread (עם בדיקת `isFinishing() || isDestroyed()`) ומציגה את `showLoadSampleDialog(true)`.

### שם המתודה: goLoadSample / showLoadSampleDialog
* **סוג:** public / private
* **מה המתודה עושה:** `goLoadSample(View)` מופעלת בלחיצה על כפתור "Load sample cars" ופותחת `AlertDialog` אישור (`showLoadSampleDialog(false)`). באישור המשתמש מופעלת `loadSampleCarsFromRaw()`.

### שם המתודה: loadSampleCarsFromRaw / parseSampleCars
* **סוג:** private
* **מה המתודה עושה:** קוראת בתהליך רקע את הקובץ `res/raw/cars_sample.txt` דרך `openRawResource(R.raw.cars_sample)` ו-`BufferedReader`, מפרקת כל שורה (`code,company,model,year,price`) לאובייקטי `Car`, שומרת אותם בטרנזקציה באמצעות `helperDB.addCars(sampleCars)`, ומציגה ב-UI Thread (עם בדיקת `isFinishing() || isDestroyed()`) הודעת `Toast` והתראה דרך `NotificationHelper`.

### שם המתודה: goInsert / goView / goUpdate / goDelete
* **סוג:** public
* **ערך חזור:** void
* **פרמטרים:** `View view` (הכפתור שנלחץ)
* **מה המתודה עושה:** יוצרת `Intent` עם ההקשר של האקטיביטי (`this`) ומפעילה את המסך המתאים (`InsertCar`, `ViewData`, `UpdateData` או `DeleteCarActivity`).

---

## 4. מחזור חיים (Lifecycle)
* **onCreate():** אתחול המסך, מופע ה-DB, ערוץ ההתראות, הרשאות ובדיקה ראשונית אם ה-DB ריק.

---

## 5. אינטראקציה עם הממשק (UI)
* **כפתורים:** ניווט בין מסכים וכפתור ייבוא נתונים לדוגמה (עטופים ב-`ScrollView`).
* **AlertDialog:** דיאלוג אישור לייבוא 10 הרכבים לדוגמה.
* **קישור לקוד:** המתודות מקושרות לכפתורים דרך `android:onClick` ב-`activity_junction.xml`.

---

## 7. לוגיקה כללית
זהו "מרכזיית הניתוב" של האפליקציה. בהפעלה הוא מכין את ההתראות ובודק אם בסיס הנתונים ריק — ואם כן, מציע למלא אותו מהקובץ `res/raw/cars_sample.txt`. בנוסף, המשתמש יכול לייבא נתונים לדוגמה או לעבור לכל מסך בכל עת.

---

## 8. הסבר פשוט
**"הסבר במילים פשוטות"**
חשבו על `Junction` כעל **דלפק הקבלה** בסוכנות רכב. אם הקטלוג ריק כשאתם נכנסים, הפקיד מציע למלא אותו מיד ב-10 מכוניות לדוגמה, ולאחר מכן מכוון אתכם למשרד המתאים להוספה, צפייה, עדכון או מחיקה.
