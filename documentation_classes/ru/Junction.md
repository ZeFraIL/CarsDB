# Активность: Junction

## 1. Общая информация
* **Имя класса:** Junction
* **Тип:** Activity (Активность)
* **Назначение:** Это главный экран приложения. Он служит навигационным узлом для перехода к экранам CRUD, настраивает канал и разрешения уведомлений, а также позволяет заполнить базу данных 10 тестовыми автомобилями из встроенного файла `res/raw/cars_sample.txt` (автоматическое предложение при пустой БД и загрузка по кнопке через `AlertDialog`).
* **Взаимодействие:** Использует `HelperDB.getInstance(this)` для проверки пустоты БД (`getCarsCount()`) и пакетной вставки (`addCars()`), инициализирует `NotificationHelper` и запускает активности (`InsertCar`, `ViewData`, `UpdateData`, `DeleteCarActivity`) через `Intent`.

---

## 2. Переменные (поля класса)
| Имя | Тип | Назначение | Где используется |
| :--- | :--- | :--- | :--- |
| PERMISSION_REQUEST_CODE | static final int (`101`) | Код запроса разрешения на уведомления | В `checkNotificationPermission()` и `onRequestPermissionsResult()` |
| helperDB | HelperDB | Singleton-экземпляр базы данных | В `checkIfDatabaseEmpty()` и `loadSampleCarsFromRaw()` |

---

## 3. Методы класса

### Имя метода: onCreate
* **Тип:** protected
* **Возвращаемое значение:** void
* **Параметры:** `Bundle savedInstanceState`
* **Что делает метод:**
  1. Устанавливает макет экрана (`R.layout.activity_junction`).
  2. Получает `HelperDB.getInstance(this)`.
  3. Инициализирует канал системных уведомлений `NotificationHelper.createNotificationChannel(this)` и вызывает `checkNotificationPermission()`.
  4. Если `savedInstanceState == null`, вызывает `checkIfDatabaseEmpty()` для проверки, пуста ли база данных.

### Имя метода: checkNotificationPermission / onRequestPermissionsResult
* **Тип:** private / public
* **Что делает метод:** На Android 13+ (API 33+) проверяет и запрашивает разрешение `POST_NOTIFICATIONS`, а при получении ответа пользователя показывает подтверждающий `Toast`.

### Имя метода: checkIfDatabaseEmpty
* **Тип:** private
* **Возвращаемое значение:** void
* **Что делает метод:** В фоновом потоке `Thread` вызывает `helperDB.getCarsCount() == 0`; если таблица пуста, возвращает управление в UI-поток (`Handler`) с проверкой `isFinishing() || isDestroyed()` и показывает диалог `showLoadSampleDialog(true)`.

### Имя метода: goLoadSample / showLoadSampleDialog
* **Тип:** public / private
* **Что делает метод:** `goLoadSample(View)` вызывается по нажатию кнопки "Load sample cars" и открывает `AlertDialog` подтверждения (`showLoadSampleDialog(false)`). При подтверждении запускает `loadSampleCarsFromRaw()`.

### Имя метода: loadSampleCarsFromRaw / parseSampleCars
* **Тип:** private
* **Что делает метод:** В фоновом потоке читает файл `res/raw/cars_sample.txt` через `openRawResource(R.raw.cars_sample)` и `BufferedReader`, разбирает строки (`code,company,model,year,price`) в список `List<Car>`, сохраняет их через `helperDB.addCars(sampleCars)` и на главном потоке (с проверкой `isFinishing() || isDestroyed()`) показывает `Toast` и системное уведомление через `NotificationHelper`.

### Имя метода: goInsert / goView / goUpdate / goDelete
* **Тип:** public
* **Возвращаемое значение:** void
* **Параметры:** `View view` (кнопка, на которую нажали)
* **Что делает метод:** Создает `Intent` с контекстом активности (`this`) и запускает соответствующий экран (`InsertCar`, `ViewData`, `UpdateData` или `DeleteCarActivity`).

---

## 4. Жизненный цикл
* **onCreate():** Инициализация макета, БД, канала уведомлений, разрешений и первичная проверка на пустую базу данных.

---

## 5. Взаимодействие с интерфейсом (UI)
* **Кнопки:** Переход между экранами и ручная загрузка тестовых данных (обёрнуты в `ScrollView`).
* **AlertDialog:** Диалог подтверждения импорта 10 тестовых автомобилей.
* **Связь с кодом:** Методы привязаны к кнопкам через атрибут `android:onClick` в `activity_junction.xml`.

---

## 7. Общая логика класса
Это "пульт управления". При запуске он подготавливает уведомления и проверяет, есть ли данные в базе — если база пуста, предлагает загрузить готовый набор из `res/raw/cars_sample.txt`. В любой момент пользователь может перейти на нужный экран или вручную запустить импорт тестовых автомобилей.

---

## 8. Упрощенное объяснение
**"Объяснение простыми словами"**
Представьте, что `Junction` — это **ресепшн** в автосалоне. Когда вы заходите, администратор видит, что каталог пока пуст, и предлагает сразу загрузить 10 готовых машин из каталога-образца. А дальше направляет вас в нужный кабинет: добавить машину, посмотреть список, обновить данные или удалить запись.
