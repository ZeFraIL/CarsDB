# מחלקת עזר: NotificationHelper

## 1. מידע כללי
* **שם המחלקה:** NotificationHelper
* **סוג:** מחלקת עזר (Helper Class)
* **ייעוד המחלקה:** אחראית על יצירת ערוץ ההתראות במערכת (`NotificationChannel`) ושליחת התראות בסרגל הכלים של אנדרואיד (`NotificationCompat`) עם סיום פעולות במסד הנתונים.
* **אינטראקציה:** נקראת מ-`Junction` בעת הפעלת האפליקציה לאתחול הערוץ, ומכל המסכים (`InsertCar`, `DeleteCarActivity`, `UpdateData`, `ViewData`) לאחר ביצוע משימות ברקע.

---

## 2. מתודות (שיטות)

### שם המתודה: createNotificationChannel
* **סוג:** public static
* **מה המתודה עושה:** יוצרת ערוץ התראות עם מזהה `cars_db_channel`. נדרש עבור התראות מערכת באנדרואיד 8.0+ (API 26+).

### שם המתודה: sendNotification
* **סוג:** public static
* **מה המתודה עושה:** בודקת הרשאות `POST_NOTIFICATIONS`, בונה התראה באמצעות `NotificationCompat.Builder` ושולחת אותה לסרגל הכלים.
