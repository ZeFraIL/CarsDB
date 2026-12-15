# نشاط (Activity): Junction

## 1. معلومات عامة
* **اسم الفئة:** Junction
* **النوع:** نشاط (Activity)
* **وظيفة الفئة:** الشاشة الرئيسية ومركز التنقل في التطبيق. توجه المستخدم إلى شاشات CRUD، تهيئ قناة الإشعارات وأذوناتها، وتتيح استيراد 10 سيارات تجريبية من الملف `res/raw/cars_sample.txt` عبر `AlertDialog` (تُقترح تلقائياً عند فراغ قاعدة البيانات وتتوفر في أي وقت عبر زر).
* **التفاعل:** تستخدم `HelperDB.getInstance(this)` لاستدعاء `getCarsCount()` و `addCars()`، تهيئ `NotificationHelper`، وتشغّل `InsertCar` و `ViewData` و `UpdateData` و `DeleteCarActivity` عبر `Intent`.

---

## 2. المتغيرات (حقول الفئة)
| الاسم | النوع | الغرض | مكان الاستخدام |
| :--- | :--- | :--- | :--- |
| PERMISSION_REQUEST_CODE | static final int (`101`) | رمز طلب إذن الإشعارات | في `checkNotificationPermission()` و `onRequestPermissionsResult()` |
| helperDB | HelperDB | نسخة Singleton لقاعدة البيانات | في `checkIfDatabaseEmpty()` و `loadSampleCarsFromRaw()` |

---

## 3. طرق الفئة (Methods)

### اسم الطريقة: onCreate
* **النوع:** protected
* **قيمة الإرجاع:** void
* **المعلمات:** `Bundle savedInstanceState`
* **ماذا تفعل الطريقة:**
  1. تضبط التخطيط (`R.layout.activity_junction`).
  2. تحصل على `HelperDB.getInstance(this)`.
  3. تنشئ قناة الإشعارات عبر `NotificationHelper.createNotificationChannel(this)` وتستدعي `checkNotificationPermission()`.
  4. إذا كان `savedInstanceState == null`، تستدعي `checkIfDatabaseEmpty()` للتحقق مما إذا كانت قاعدة البيانات فارغة.

### اسم الطريقة: checkNotificationPermission / onRequestPermissionsResult
* **النوع:** private / public
* **ماذا تفعل الطريقة:** على Android 13+ (API 33+)، تتحقق من إذن `POST_NOTIFICATIONS` وتطلبه، وتعرض `Toast` تأكيدياً عند منحه.

### اسم الطريقة: checkIfDatabaseEmpty
* **النوع:** private
* **قيمة الإرجاع:** void
* **ماذا تفعل الطريقة:** تتحقق في خيط خلفي (`Thread`) مما إذا كان `helperDB.getCarsCount() == 0`؛ وإذا كانت فارغة، تعود إلى الخيط الرئيسي (مع فحص `isFinishing() || isDestroyed()`) وتعرض `showLoadSampleDialog(true)`.

### اسم الطريقة: goLoadSample / showLoadSampleDialog
* **النوع:** public / private
* **ماذا تفعل الطريقة:** تُستدعى `goLoadSample(View)` عند الضغط على زر "Load sample cars" وتفتح نافذة التأكيد `AlertDialog` (`showLoadSampleDialog(false)`). عند التأكيد تشغل `loadSampleCarsFromRaw()`.

### اسم الطريقة: loadSampleCarsFromRaw / parseSampleCars
* **النوع:** private
* **ماذا تفعل الطريقة:** تقرأ في خيط خلفي الملف `res/raw/cars_sample.txt` عبر `openRawResource(R.raw.cars_sample)` و `BufferedReader`، وتحول كل سطر (`code,company,model,year,price`) إلى كائنات `Car`، وتحفظها دفعة واحدة عبر `helperDB.addCars(sampleCars)`، ثم تعرض على الخيط الرئيسي (مع فحص `isFinishing() || isDestroyed()`) رسالة `Toast` وإشعاراً عبر `NotificationHelper`.

### اسم الطريقة: goInsert / goView / goUpdate / goDelete
* **النوع:** public
* **قيمة الإرجاع:** void
* **المعلمات:** `View view` (الزر الذي تم النقر عليه)
* **ماذا تفعل الطريقة:** تُنشئ `Intent` باستخدام سياق النشاط (`this`) وتبدأ النشاط المقابل (`InsertCar`, `ViewData`, `UpdateData` أو `DeleteCarActivity`).

---

## 4. دورة الحياة (Lifecycle)
* **onCreate():** تهيئة الشاشة، قاعدة البيانات، قناة الإشعارات، الأذونات، والفحص الأولي لقاعدة البيانات الفارغة.

---

## 5. التفاعل مع الواجهة (UI)
* **الأزرار:** التنقل بين الشاشات وزر استيراد البيانات التجريبية (مغلفة داخل `ScrollView`).
* **AlertDialog:** نافذة تأكيد لاستيراد 10 سيارات تجريبية.
* **الربط بالكود:** مرتبطة بالأزرار عبر `android:onClick` في `activity_junction.xml`.

---

## 7. المنطق العام للفئة
تعمل كـ "لوحة التحكم" الرئيسية. عند التشغيل تجهز الإشعارات وتتحقق من وجود بيانات في القاعدة — وإذا كانت فارغة تعرض استيراد 10 سيارات جاهزة من `res/raw/cars_sample.txt`، مع إتاحة الاستيراد اليدوي والتنقل في أي وقت.

---

## 8. شرح مبسط
**"شرح بكلمات بسيطة"**
فكر في `Junction` على أنها **مكتب الاستقبال** في معرض سيارات. إذا كان السجل فارغاً عند دخولك، يعرض عليك الموظف تحميل 10 سيارات تجريبية جاهزة فوراً، ثم يرشدك إلى المكتب المناسب للإضافة أو العرض أو التحديث أو الحذف.
