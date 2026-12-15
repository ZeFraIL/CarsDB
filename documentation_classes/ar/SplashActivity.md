# نشاط (Activity): SplashActivity

## 1. معلومات عامة
* **اسم الفئة:** SplashActivity
* **النوع:** نشاط (نشاط البداية / `LAUNCHER`)
* **وظيفة الفئة:** يعرض شاشة الترحيب الابتدائية التي تحتوي على الشعار `R.drawable.logo` ثم ينتقل تلقائياً إلى نشاط `Junction` بعد 4 ثوانٍ.
* **التفاعل:** مُعرّف كنقطة الدخول الرئيسية (`MAIN` / `LAUNCHER`) في `AndroidManifest.xml`، ويشغل `Junction` عبر `Intent` ثم يغلق نفسه باستدعاء `finish()`.

---

## 2. المتغيرات (حقول الفئة)
| الاسم | النوع | الغرض | مكان الاستخدام |
| :--- | :--- | :--- | :--- |
| SPLASH_DELAY_MS | static final long (`4000L`) | مدة التأخير قبل الانتقال (4 ثوانٍ) | في `onCreate()` |
| handler | Handler | مجدول على الخيط الرئيسي (`Looper.getMainLooper()`) | في `onCreate()` و `onDestroy()` |
| navigateRunnable | Runnable | ينفذ الانتقال إلى `Junction` مع التحقق من `isFinishing() \|\| isDestroyed()` | في `onCreate()` و `onDestroy()` |

---

## 3. طرق الفئة (Methods)

### اسم الطريقة: onCreate
* **النوع:** protected
* **قيمة الإرجاع:** void
* **ماذا تفعل الطريقة:** تضبط التخطيط `R.layout.activity_splash` لعرض الشعار وتجدول تنفيذ `navigateRunnable` بعد 4 ثوانٍ باستخدام `handler.postDelayed`.

### اسم الطريقة: onDestroy
* **النوع:** protected
* **قيمة الإرجاع:** void
* **ماذا تفعل الطريقة:** تلغي المهام المجدولة عبر `handler.removeCallbacks(navigateRunnable)` لمنع تسرب الذاكرة أو فتح `Junction` إذا أغلق المستخدم التطبيق قبل مرور 4 ثوانٍ.

---

## 5. التفاعل مع الواجهة (UI)
* **ImageView (`ivLogo`):** يعرض الشعار `@drawable/logo` في منتصف الشاشة (`activity_splash.xml`) مع وصف وصول `@string/cd_app_logo`.

---

## 7. المنطق العام للفئة
شاشة بداية خفيفة وآمنة تعرض شعار التطبيق لمدة 4 ثوانٍ، ثم تنتقل إلى القائمة الرئيسية (`Junction`) وتغلق نفسها (`finish()`) حتى لا يعود زر الرجوع إلى شاشة الترحيب.

---

## 8. شرح مبسط
**"شرح بكلمات بسيطة"**
فكر في `SplashActivity` على أنها **لافتة الترحيب** عند مدخل معرض السيارات. ترى شعار المعرض لمدة 4 ثوانٍ ريثما تُفتح الأبواب، ثم تدخل مباشرة إلى مكتب الاستقبال (`Junction`).
