# فئة (Class): HelperDB

## 1. معلومات عامة
* **اسم الفئة:** HelperDB
* **النوع:** طبقة البيانات / مساعد قاعدة البيانات (`public class`، يرث من `SQLiteOpenHelper`، ويطبق نمط Singleton)
* **وظيفة الفئة:** مسؤولة عن إنشاء وتحديث وإدارة قاعدة بيانات SQLite المحلية (`all_cars.db`). تقوم بمعالجة جميع عمليات CRUD (إنشاء، قراءة، تحديث، حذف) بالإضافة إلى البحث حسب الشركة المصنعة.
* **نمط Singleton:** تتم إدارة نسخة واحدة فقط من الفئة عبر الطريقة الآمنة لتعدد الخيوط `getInstance(Context context)` باستخدام `getApplicationContext()` لمنع تسرب الذاكرة (Context leaks).
* **إدارة الموارد:** جميع عمليات فتح `SQLiteDatabase` و `Cursor` محاطة بـ `try-with-resources` لضمان الإغلاق التلقائي والآمن.

---

## 2. المتغيرات (حقول الفئة)
| الاسم | النوع | الغرض | مكان الاستخدام |
| :--- | :--- | :--- | :--- |
| instance | HelperDB | النسخة الوحيدة المشتركة للفئة (Singleton) | في الطريقة `getInstance()` |
| DB_FILE | String | اسم ملف قاعدة البيانات (`all_cars.db`) | في المنشئ (Constructor) |
| TABLE_CARS | String | اسم جدول السيارات (`Cars`) | في جميع استعلامات SQL |
| CODE, COMPANY, MODEL, YEAR, PRICE | String | ثوابت أسماء الأعمدة في الجدول | في استعلامات SQL (مع `CODE` كمفتاح أساسي `PRIMARY KEY`) |

---

## 3. طرق الفئة (Methods)

### اسم الطريقة: getInstance
* **النوع:** public static synchronized
* **قيمة الإرجاع:** `HelperDB`
* **المعلمات:** `Context context`
* **ماذا تفعل الطريقة:** تُرجع النسخة الوحيدة المشتركة من `HelperDB` بشكل آمن لتعدد الخيوط (Thread-Safe).

### اسم الطريقة: onCreate / onUpgrade
* **النوع:** public
* **قيمة الإرجاع:** void
* **ماذا تفعل الطريقة:** تقوم `onCreate` بإنشاء جدول `Cars` مع `CODE TEXT PRIMARY KEY`، بينما تقوم `onUpgrade` بحذف الجدول القديم وإعادة إنشائه عند ترقية إصدار قاعدة البيانات.

### اسم الطريقة: addCar
* **النوع:** public
* **قيمة الإرجاع:** void
* **المعلمات:** `Car car` (الكائن المراد حفظه)
* **ماذا تفعل الطريقة:** تدرج بيانات السيارة في الجدول باستخدام `ContentValues` و `insertWithOnConflict` مع `SQLiteDatabase.CONFLICT_REPLACE`.

### اسم الطريقة: addCars
* **النوع:** public
* **قيمة الإرجاع:** void
* **المعلمات:** `List<Car> cars`
* **ماذا تفعل الطريقة:** تدرج قائمة من السيارات دفعة واحدة داخل معاملة SQLite (`beginTransaction` / `setTransactionSuccessful` / `endTransaction`) باستخدام `CONFLICT_REPLACE` لمنع التكرار.

### اسم الطريقة: getCarsCount
* **النوع:** public
* **قيمة الإرجاع:** `int`
* **ماذا تفعل الطريقة:** تُرجع إجمالي عدد السجلات في جدول `Cars` (`SELECT COUNT(*)`), وتُستخدم للتحقق مما إذا كانت قاعدة البيانات فارغة.

### اسم الطريقة: allData
* **النوع:** public
* **قيمة الإرجاع:** `ArrayList<Car>`
* **ماذا تفعل الطريقة:** تسترجع جميع سجلات السيارات من جدول `Cars` عبر `Cursor` وتعيدها كقائمة من كائنات `Car`.

### اسم الطريقة: getCarsByCompany
* **النوع:** public
* **قيمة الإرجاع:** `ArrayList<Car>`
* **المعلمات:** `String companyQuery`
* **ماذا تفعل الطريقة:** تبحث عن السيارات التي يطابق اسم شركتها نص البحث الجزئي (`COMPANY LIKE ?` مع `%companyQuery%`) وتعيد قائمة بالنتائج المطابقة.

### اسم الطريقة: deleteByCode / deleteByModel
* **النوع:** public
* **قيمة الإرجاع:** void
* **ماذا تفعل الطريقة:** تحذف السجلات حسب الكود الفريد (`CODE`) أو اسم الطراز (`MODEL`) باستخدام استعلامات معلمة وآمنة.

### اسم الطريقة: updateCarField
* **النوع:** public
* **قيمة الإرجاع:** void
* **المعلمات:** `String oldVal`, `String newVal`, `String field`
* **ماذا تفعل الطريقة:** تحدث قيمة العمود المحدد لجميع السجلات التي تطابق القيمة القديمة.

---

## 7. المنطق العام للفئة
تعمل كجسر مركزي ووحيد بين كود Java للتطبيق وقاعدة بيانات SQLite على الهاتف، وتخفي تفاصيل SQL مع ضمان إغلاق الموارد بأمان.

---

## 8. شرح مبسط
**"شرح بكلمات بسيطة"**
فكر في `HelperDB` على أنه **مدير مستودع واحد فقط** (Singleton).
- `getInstance`: التواصل دائماً مع نفس مدير المستودع.
- `addCar`: استلام سيارة جديدة وركنها برقم تعريف فريد.
- `allData` / `getCarsByCompany`: إعداد قائمة بكل السيارات أو تصفيتها حسب الشركة.
- `deleteByCode` / `deleteByModel` / `updateCarField`: إخراج السيارات من المستودع أو تعديل بياناتها.
