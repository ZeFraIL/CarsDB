# فئة مساعدة: NotificationHelper

## 1. معلومات عامة
* **اسم الفئة:** NotificationHelper
* **النوع:** فئة مساعدة (Helper Class)
* **الغرض:** مسؤولة عن إنشاء قناة الإشعارات (`NotificationChannel`) وإرسال إشعارات في شريط الحالة (`NotificationCompat`) عند اكتمال عمليات قاعدة البيانات.
* **التفاعل:** يتم استدعاؤها من `Junction` عند تشغيل التطبيق لتهيئة القناة ومن جميع الأنشطة بعد إنجاز المهام في الخلفية.

---

## 2. الطرق (Methods)

### اسم الطريقة: createNotificationChannel
* **النوع:** public static
* **ماذا تفعل الطريقة:** تنشئ قناة إشعارات بمعرف `cars_db_channel`. مطلوبة للإشعارات في Android 8.0+ (API 26+).

### اسم الطريقة: sendNotification
* **النوع:** public static
* **ماذا تفعل الطريقة:** تتحقق من إذن `POST_NOTIFICATIONS` وتنشئ الإشعار بواسطة `NotificationCompat.Builder` وترسله إلى شريط الحالة.
