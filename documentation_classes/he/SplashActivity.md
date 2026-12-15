# אקטיביטי: SplashActivity

## 1. מידע כללי
* **שם המחלקה:** SplashActivity
* **סוג:** Activity (מסך פתיחה / `LAUNCHER`)
* **ייעוד המחלקה:** מציג את מסך הפתיחה של האפליקציה עם הלוגו `R.drawable.logo` ועובר אוטומטית אל המסך `Junction` לאחר 4 שניות.
* **אינטראקציה:** מוגדר כנקודת הכניסה (`MAIN` / `LAUNCHER`) ב-`AndroidManifest.xml`, מפעיל את `Junction` באמצעות `Intent` וסוגר את עצמו עם `finish()`.

---

## 2. משתנים (שדות המחלקה)
| שם | סוג | מטרה | איפה בשימוש |
| :--- | :--- | :--- | :--- |
| SPLASH_DELAY_MS | static final long (`4000L`) | השהיה לפני המעבר (4 שניות) | ב-`onCreate()` |
| handler | Handler | מתזמן על ה-UI Thread (`Looper.getMainLooper()`) | ב-`onCreate()` וב-`onDestroy()` |
| navigateRunnable | Runnable | מבצע מעבר ל-`Junction` עם בדיקת `isFinishing() \|\| isDestroyed()` | ב-`onCreate()` וב-`onDestroy()` |

---

## 3. מתודות (שיטות)

### שם המתודה: onCreate
* **סוג:** protected
* **ערך חזור:** void
* **מה המתודה עושה:** טוענת את העיצוב `R.layout.activity_splash` עם הלוגו ומתזמנת את `navigateRunnable` לרוץ בעוד 4 שניות (`handler.postDelayed`).

### שם המתודה: onDestroy
* **סוג:** protected
* **ערך חזור:** void
* **מה המתודה עושה:** מבטלת את הטיימר (`handler.removeCallbacks(navigateRunnable)`) כדי למנוע דליפות זיכרון או פתיחה בלתי צפויה של `Junction` אם המשתמש יצא מוקדם.

---

## 5. אינטראקציה עם הממשק (UI)
* **ImageView (`ivLogo`):** מציג את `@drawable/logo` במרכז המסך (`activity_splash.xml`) עם תיאור נגישות `@string/cd_app_logo`.

---

## 7. לוגיקה כללית
מסך פתיחה פשוט ובטוח. מציג את לוגו האפליקציה למשך 4 שניות, עובר אל המסך הראשי (`Junction`) ומסיים את עצמו (`finish()`) כך שלחיצה על "חזרה" לא תחזיר למסך הפתיחה.

---

## 8. הסבר פשוט
**"הסבר במילים פשוטות"**
חשבו על `SplashActivity` כעל **שלט הכניסה** של סוכנות הרכב. אתם רואים את הלוגו למשך 4 שניות בזמן שהדלתות נפתחות, ומיד נכנסים אל דלפק הקבלה (`Junction`).
