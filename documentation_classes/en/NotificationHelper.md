# Helper Class: NotificationHelper

## 1. General information
* **Class Name:** NotificationHelper
* **Type:** Helper Class
* **Assigning a class:** Responsible for creating the system notification channel (`NotificationChannel`) and sending status bar notifications (`NotificationCompat`) upon completion of database operations.
* **Interaction:** Called from `Junction` on app launch to configure the channel and from all Activities (`InsertCar`, `DeleteCarActivity`, `UpdateData`, `ViewData`) after completing background tasks.

---

## 2. Classroom Methods

### Method name: createNotificationChannel
* **Type:** public static
* **Return value:** void
* **Parameters:** `Context context`
* **What does the method do:** Creates a notification channel (`NotificationChannel`) with ID `cars_db_channel` and default priority. Required for system notifications on Android 8.0+ (API 26+).
* **When called:** When the app launches in `Junction.onCreate()` and before sending each notification.

### Method name: sendNotification
* **Type:** public static
* **Return value:** void
* **Parameters:** `Context context, String title, String message`
* **What does the method do:** 
  1. Calls `createNotificationChannel(context)`.
  2. Checks for `POST_NOTIFICATIONS` permission on Android 13+ (API 33+).
  3. Builds a notification using `NotificationCompat.Builder` with app icon, title, and text.
  4. Posts the notification via `NotificationManagerCompat.notify(...)`.
* **When called:** From the UI thread (`Handler.post`) after successful execution of background SQLite database operations.

---

## 3. Simplified explanation
**"Explanation in simple words"**
Think of `NotificationHelper` as the **loudspeaker or bulletin board** of a car dealership. Whenever work in the back office (database) finishes, this class posts a message in the phone's status bar: "Car Added", "Record Deleted", or "Data Updated".
