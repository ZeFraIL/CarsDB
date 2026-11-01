# CarsDB — המלצות לשיפור הפרויקט

**מה נבדק:** כל 8 מחלקות ה-Java, 5 קובצי ה-layout, משאבים (themes, strings, colors, menu, drawable), הקובץ `AndroidManifest.xml`, תצורת ה-Gradle (`build.gradle.kts`, `libs.versions.toml`, `gradle.properties`, wrapper) ותיעוד ב-`documentation/` וב-`documentation_classes/`.

**איך נבדק:** ניתוח קוד סטטי. לא ביצעתי בניה או הרצה של הפרויקט (בסביבה שלי אין Android SDK). סעיפים שמומלץ לאמת באמולטור או במכשיר מסומנים ב-**[לבחון]**.

**עדיפויות:** 🔴 P0 — שגיאות הגלויות למשתמש · 🟠 P1 — אמינות וארכיטקטורה · 🟡 P2 — UI/UX · 🔵 P3 — בניה ותצורה · ⚪ P4 — תיעוד.

---

## מה כבר נעשה היטב בפרויקט

- כל הערכים ב-SQL מועברים דרך פרמטרי `?`, ולכן הזרקת SQL (SQL Injection) דרך שדות קלט אינה אפשרית.
- ה-`Cursor` נסגר דרך try-with-resources, תוך שימוש ב-`getColumnIndexOrThrow` במקום אינדקסים "קסומים".
- פעולות בסיס הנתונים הוצאו מהשרשור הראשי, והתוצאה מוחזרת דרך `Handler(Looper.getMainLooper())`.
- הרשאת `POST_NOTIFICATIONS` מבוקשת עם בדיקת גרסה, ולפני שליחת ההתראה היא נבדקת שוב.
- אימות שדות ריקים וחריגת `NumberFormatException` מיושמים ב-`InsertCar`, יחד עם אישור לפני מחיקה ב-`ViewData`.
- לכל מחלקה יש תיאור בארבע שפות — עבור פרויקט לימודי זהו דבר נדיר ומשובח.

---

## סיכום

| מס' | בעיה | איפה | עדיפות |
|---|----------|-----|-----------|
| 1.1 | המחיר ב-`toString()` נקטע ומכופל ב-1000, ייתכן גלישת `int` | `Car.java` | 🔴 |
| 1.2 | הכפתור "Update this item" אינו עושה דבר, "By company" — מחזיק מופע ריק | `ViewData.java` | 🔴 |
| 1.3 | ערכת נושא כהה: רקעים לבנים מוגדרים נוקשית, ערכות נושא אב שונות | layouts, `themes.xml` | 🔴 [לבחון] |
| 1.4 | מרוץ נתונים ב-`InsertCar`: השדות `car`, `stCode` וכו' משותפים לכל הלחיצות | `InsertCar.java` | 🔴 |
| 1.5 | ה-`Update` אינו בודק טיפוס ערך ומעדכן את כל השורות התואמות בשקט | `UpdateData`, `HelperDB` | 🔴 |
| 1.6 | הודעת "הצלחה" מוצגת גם אם שום דבר לא השתנה/נמחק | כל ה-Activities | 🔴 |
| 1.7 | פסיק עשרוני במחיר (`12,5`) מעורר `NumberFormatException` | `InsertCar.java` | 🔴 [לבחון] |
| 1.8 | קוד רשומת `stCode` אינו מבטיח ייחודיות, אין PRIMARY KEY | `InsertCar`, `HelperDB` | 🔴 |
| 2.1 | `SQLiteDatabase` נסגר לאחר כל פעולה | `HelperDB.java` | 🟠 |
| 2.2 | `new Thread` לכל פעולה, Activity נלכדת על ידי מחלקות אנונימיות | כל ה-Activities | 🟠 |
| 2.3 | `onUpgrade` מוחק את כל נתוני המשתמש | `HelperDB.java` | 🟠 |
| 2.4 | קוד מת: טבלת `Users`, שתי מתודות מחיקה, תפריט, `savedInstanceState` | מספר קבצים | 🟠 |
| 2.5 | בקשת הרשאה להתראות: API מיושן, אין טיפול בדחייה | `Junction.java` | 🟠 |
| 2.6 | התראות: אייקון צבעוני, אין `contentIntent`, צליל בכל פעולה | `NotificationHelper.java` | 🟠 |
| 3.x | ScrollView, `ViewData` ללא orientation, טעינה אוטומטית של רשימה, מחרוזות במשאבים וכו' | layouts | 🟡 |
| 4.1 | `targetSdk/compileSdk = 34` מיושנים עבור Google Play | `app/build.gradle.kts` | 🔵 |
| 4.x | תלויות ישנות, ConstraintLayout שאינו בשימוש, דגלי תאימות, כללי גיבוי | Gradle, manifest | 🔵 |
| 5.x | התיעוד אינו תואם לקוד | `documentation/` | ⚪ |

---

## 1. 🔴 שגיאות הגלויות למשתמש

### 1.1 `Car.toString()`: המחיר מעוות

```java
return ""+company + " (" + model + ")\nfrom " + year +"\n"+ (int)price*1000;
```

המרת הטיפוס `(int)` מתייחסת רק ל-`price`, ואז מבוצעת ההכפלה. התוצאה:

- `25.5` מוצג כ-`25000` — החלק השברי אבד, והערך הוכפל ב-1000;
- במחיר החל מ-≈ 2,147,484 התוצאה `(int)price * 1000` גולשת מ-`int` והופכת לשלילית;
- בשום מקום לא צוין שהמחיר נשמר "באלפים". ב-`InsertCar` המשתמש מזין `Price`, וב-Toast וברשימה הוא רואה מספר הגדול פי 1000.

תיקון (אם אין צורך בהכפלה):

```java
@Override
public String toString() {
    return String.format(Locale.getDefault(), "%s (%s)\nfrom %d\n%.2f", company, model, year, price);
}
```

אם "אלפים" זו החלטה מודעת, ציינו זאת ב-hint (`Price, thousands`) ובתפוקה, ואת ההכפלה בצעו על `double`.

בנוסף: `toString()` משמש כטקסט עבור ה-UI. זה מערבב בין המודל לתצוגה; עבור הרשימה עדיפה מתודה נפרדת `getDisplayText()` או layout מותאם אישית לפריט.

### 1.2 פונקציות לא מושלמות ב-`ViewData`

- הדיאלוג בלחיצה על פריט מכיל את הכפתור **"Update this item"**, אך מטפל הלחיצה שלו ריק (`ViewData.java`, שורות 62–66). המשתמש לוחץ — ושום דבר לא קורה.
- המתודה `byCompany()` מציגה דיאלוג קלט, אך במטפל יש רק הערה `// Company search logic can be added here`.

מימוש מוצע לחיפוש (ב-`HelperDB`):

```java
private Car carFromCursor(Cursor c) {
    return new Car(
            c.getString(c.getColumnIndexOrThrow(CODE)),
            c.getString(c.getColumnIndexOrThrow(COMPANY)),
            c.getString(c.getColumnIndexOrThrow(MODEL)),
            c.getInt(c.getColumnIndexOrThrow(YEAR)),
            c.getDouble(c.getColumnIndexOrThrow(PRICE)));
}

public ArrayList<Car> findByCompany(String query) {
    ArrayList<Car> result = new ArrayList<>();
    SQLiteDatabase db = getReadableDatabase();
    try (Cursor c = db.query(TABLE_CARS, null,
            COMPANY + " LIKE ?", new String[]{"%" + query + "%"},
            null, null, COMPANY + ", " + MODEL)) {
        while (c.moveToNext()) {
            result.add(carFromCursor(c));
        }
    }
    return result;
}
```

עבור הכפתור "Update this item" אמין יותר לעדכן **רשומה בודדת לפי `Code`**, ולא "את כל מי שהשדה שלו שווה לערך הישן":

```java
public int updateCar(Car car) {
    SQLiteDatabase db = getWritableDatabase();
    ContentValues cv = new ContentValues();
    cv.put(COMPANY, car.getCompany());
    cv.put(MODEL, car.getModel());
    cv.put(YEAR, car.getYear());
    cv.put(PRICE, car.getPrice());
    return db.update(TABLE_CARS, cv, CODE + " = ?", new String[]{car.getCode()});
}
```

### 1.3 ערכת נושא כהה **[לבחון]**

- ב-layouts רבים מוגדרים רקעים לבנים קשיחים (`#FFFFFF`, `#AABBCC`, `#F4D7AC`, `#FFFAAA`), בעוד צבע הטקסט אינו מוגדר. בערכת נושא כהה של Material 3 צבע הטקסט כברירת מחדל הוא בהיר, ועל רקע לבן הטקסט ב-`EditText`/`ListView` יהפוך ככל הנראה לכמעט בלתי נראה.
- ערכות נושא האב שונות: `values/themes.xml` — `Theme.Material3.DayNight` (**עם ActionBar**), `values-night/themes.xml` — `Theme.Material3.DayNight.NoActionBar` (**ללא** ActionBar). ביום ובלילה המסכים נראים שונה.

מה לעשות:
1. להשאיר ערכת נושא אחת: למחוק את `values-night/themes.xml` (DayNight יחליף צבעים בעצמו), או בשני הקבצים להשתמש ב-`...NoActionBar` ולהוסיף `MaterialToolbar`.
2. להחליף צבעים קשיחים במאפייני נושא: `?attr/colorSurface`, `?attr/colorOnSurface`, `?attr/colorSurfaceVariant`.
3. עבור שדות קלט להשתמש ב-`TextInputLayout` + `TextInputEditText`.

### 1.4 מרוץ נתונים ולחיצה כפולה ב-`InsertCar`

ב-`InsertCar` כמעט הכל — שדות מחלקה: `stCode`, `stCompany`, `caryear`, `carprice`, `car`, `c`. שרשור הרקע ו-Runnable בשרשור ה-UI קוראים את השדה `car` כבר **לאחר** היציאה מ-`insertCarData()`. אם לוחצים על "Insert" פעמיים ברצף, הקריאה השנייה תדרוס את `car`.

תיקון — משתנים מקומיים ונעילת הכפתור בזמן השמירה:

```java
public void insertCarData() {
    String company = etCompany.getText().toString().trim();
    String model   = etModel.getText().toString().trim();
    // ... בדיקת שדות, המרת year ו-price למשתנים מקומיים ...

    final Car newCar = new Car(UUID.randomUUID().toString(), company, model, year, price);

    bInsert.setEnabled(false);
    DbExecutor.IO.execute(() -> {
        hlp.addCar(newCar);
        runOnUiThread(() -> {
            bInsert.setEnabled(true);
            clearFields();
            Toast.makeText(this, R.string.car_added, Toast.LENGTH_SHORT).show();
            NotificationHelper.sendNotification(this, "Car Added",
                    newCar.getCompany() + " " + newCar.getModel());
        });
    });
}
```

### 1.5 `UpdateData`: אין בדיקת טיפוס, כל ההתאמות מעודכנות

```java
cv.put(field, newVal);   // newVal — תמיד String
db.update(TABLE_CARS, cv, field + " = ?", new String[]{oldVal});
```

- עבור `Year` ו-`Price` אין בדיקה שהוזן מספר.
- משתנות **כל** השורות עם ערך ישן תואם (כל ה-"Toyota" בבת אחת).
- שם העמודה מועבר בשרשור SQL. מומלץ להוסיף רשימה ירוקה (whitelist) מורשת:

```java
private static final Set<String> UPDATABLE = new HashSet<>(Arrays.asList(COMPANY, MODEL, YEAR, PRICE));

public int updateCarField(String field, String oldVal, ContentValues newValues) {
    if (!UPDATABLE.contains(field)) throw new IllegalArgumentException("Bad field: " + field);
    return getWritableDatabase().update(TABLE_CARS, newValues, field + " = ?", new String[]{oldVal});
}
```

### 1.6 הודעת "הצלחה" מוטעית

`deleteByModel`, `updateCarField`, `deleteByCode` מחזירים `void`, וה-Activity תמיד מציגה "נמחק/עודכן". אם הדגם לא נמצא, המשתמש עדיין רואה "הרכב נמחק בהצלחה".

המתודות `SQLiteDatabase.delete()` ו-`update()` מחזירות את מספר השורות שהושפעו — החזירו ערך זה למעלה:

```java
public int deleteByModel(String model) {
    return getWritableDatabase().delete(TABLE_CARS, MODEL + " = ?", new String[]{model});
}
```

### 1.7 פסיק עשרוני **[לבחון]**

`inputType="numberDecimal"` בשפה עם פסיק עשרוני עשוי לאפשר להזין `12,5`, ו-`Double.parseDouble("12,5")` תזרוק `NumberFormatException`. תיקון מינימלי:

```java
carprice = Double.parseDouble(stPrice.replace(',', '.'));
```

### 1.8 מזהה רשומה

בטבלה `Cars` אין `PRIMARY KEY`, ולכן בסיס הנתונים לא ימנע כפילויות, ו-`deleteByCode` בעת התאמה ימחוק מספר שורות.

המלצה — סכמה סטנדרטית עם מפתח אוטומטי, או לפחות `UUID.randomUUID().toString()`.

---

## 2. 🟠 אמינות וארכיטקטורה

### 2.1 אל תסגרו את `SQLiteDatabase` לאחר כל פעולה

בכל מתודה ב-`HelperDB` נעשה שימוש ב-`try (SQLiteDatabase db = getWritableDatabase()) {...}`, כלומר `close()` נקרא לאחר כל שאילתה. סגירה בשרשור אחד עלולה לקטוע עבודה של שרשור אחר המשתמש באותו חיבור.

פרקטיקה מקובלת:

```java
private static HelperDB instance;

public static synchronized HelperDB getInstance(Context context) {
    if (instance == null) {
        instance = new HelperDB(context.getApplicationContext());
    }
    return instance;
}

public void addCar(Car car) {
    SQLiteDatabase db = getWritableDatabase();   // לא סוגרים את ה-db
    ContentValues cv = new ContentValues();
    // ...
    db.insert(TABLE_CARS, null, cv);
}
```

יש לסגור את ה-**`Cursor`** (כפי שנעשה אצלכם) — ועל בסיס הנתונים מנהל ה-helper.

### 2.2 שרשורים ומחזור חיים

כל פעולה יוצרת `new Thread(...)`, ו-`Runnable` אנונימי פנימי מחזיק הפניה ל-Activity. בעת סיבוב מסך או סגירת Activity ה-callback יבוצע על Activity מושמדת.

צעדים:
1. **Executor חד-שרשורי משותף**:
   ```java
   public final class DbExecutor {
       public static final ExecutorService IO = Executors.newSingleThreadExecutor();
       private DbExecutor() {}
   }
   ```
2. ב-callback לבדוק `if (isFinishing() || isDestroyed()) return;` לפני פנייה ל-UI.

### 2.3 `onUpgrade` מוחק נתונים

`db.execSQL("DROP TABLE IF EXISTS " + TABLE_CARS);` מוחק את כל הטבלאות בעת שדרוג גרסה. עבור פרויקט לימודי זה קביל, אך כדאי לציין זאת במפורש.

---

## 3. 🟡 UI/UX

1. **ScrollView:** ב-layouts רבים הרכיבים אינם נכנסים במסך קטן או במצב אופקי. עטפו ב-`ScrollView`/`NestedScrollView`.
2. **`activity_view_data.xml` [לבחון]:** ל-`LinearLayout` הראשי לא מוגדר `orientation` (ברירת מחדל — אופקי). ככל הנראה הכוונה הייתה לתצוגה אנכית.
3. **הסרגל נטען רק בלחיצה על "All":** כדאי שטעינת הנתונים תתרחש ב-`onResume()`.
4. **אדפטר יחיד במקום רשימות מקבילות:** נהלו אדפטר יחיד `ArrayAdapter<Car>` או `RecyclerView` + `ListAdapter`.

---

## 4. 🔵 בניה ותצורה

1. **`targetSdk` ו-`compileSdk`:** עדכנו לגרסאות עדכניות (API 35/36) בהתאם לדרישות Google Play.
2. **תלויות:** עדכנו את ספריות AndroidX ב-`libs.versions.toml`.
3. **Java 17:** עדכנו את `sourceCompatibility`/`targetCompatibility` ל-`VERSION_17`.
4. **ViewBinding:** מומלץ להפעיל ViewBinding לביטול `findViewById`.

---

## 5. ⚪ תיעוד

1. עדכנו את קובצי ה-`README_*` והתיעוד לאחר תיקון השגיאות בקוד.
2. דאגו לסנכרון בין ארבע השפות של התיעוד.
3. הוסיפו קובץ `README.md` ראשי בשורש הפרויקט.
