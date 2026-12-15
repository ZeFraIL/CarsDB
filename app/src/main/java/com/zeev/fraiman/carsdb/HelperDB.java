package com.zeev.fraiman.carsdb;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class HelperDB extends SQLiteOpenHelper {

    private static HelperDB instance;

    public static final String DB_FILE = "all_cars.db";

    public static final String TABLE_CARS = "Cars";
    public static final String CODE = "Code";
    public static final String COMPANY = "Company";
    public static final String MODEL = "Model";
    public static final String YEAR = "Year";
    public static final String PRICE = "Price";

    private HelperDB(Context context) {
        super(context.getApplicationContext(), DB_FILE, null, 3);
    }

    public static synchronized HelperDB getInstance(Context context) {
        if (instance == null) {
            instance = new HelperDB(context);
        }
        return instance;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String st = "CREATE TABLE IF NOT EXISTS " + TABLE_CARS + " ( "
                + CODE + " TEXT PRIMARY KEY, "
                + COMPANY + " TEXT, "
                + MODEL + " TEXT, "
                + YEAR + " INTEGER, "
                + PRICE + " REAL);";
        db.execSQL(st);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CARS);
        onCreate(db);
    }

    public void addCar(Car car) {
        try (SQLiteDatabase db = getWritableDatabase()) {
            ContentValues cv = new ContentValues();
            cv.put(CODE, car.getCode());
            cv.put(COMPANY, car.getCompany());
            cv.put(MODEL, car.getModel());
            cv.put(YEAR, car.getYear());
            cv.put(PRICE, car.getPrice());
            db.insertWithOnConflict(TABLE_CARS, null, cv, SQLiteDatabase.CONFLICT_REPLACE);
        }
    }

    public void addCars(List<Car> cars) {
        try (SQLiteDatabase db = getWritableDatabase()) {
            db.beginTransaction();
            try {
                for (Car car : cars) {
                    ContentValues cv = new ContentValues();
                    cv.put(CODE, car.getCode());
                    cv.put(COMPANY, car.getCompany());
                    cv.put(MODEL, car.getModel());
                    cv.put(YEAR, car.getYear());
                    cv.put(PRICE, car.getPrice());
                    db.insertWithOnConflict(TABLE_CARS, null, cv, SQLiteDatabase.CONFLICT_REPLACE);
                }
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }
        }
    }

    public int getCarsCount() {
        try (SQLiteDatabase db = getReadableDatabase();
             Cursor c = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_CARS, null)) {
            if (c != null && c.moveToFirst()) {
                return c.getInt(0);
            }
        }
        return 0;
    }

    public ArrayList<Car> allData() {
        ArrayList<Car> arrayList = new ArrayList<>();
        try (SQLiteDatabase db = getReadableDatabase();
             Cursor c = db.query(TABLE_CARS, null, null, null, null, null, null)) {

            if (c != null && c.moveToFirst()) {
                do {
                    String code = c.getString(c.getColumnIndexOrThrow(CODE));
                    String company = c.getString(c.getColumnIndexOrThrow(COMPANY));
                    String model = c.getString(c.getColumnIndexOrThrow(MODEL));
                    int year = c.getInt(c.getColumnIndexOrThrow(YEAR));
                    double price = c.getDouble(c.getColumnIndexOrThrow(PRICE));

                    Car car = new Car(code, company, model, year, price);
                    arrayList.add(car);
                } while (c.moveToNext());
            }
        }
        return arrayList;
    }

    public ArrayList<Car> getCarsByCompany(String companyQuery) {
        ArrayList<Car> arrayList = new ArrayList<>();
        try (SQLiteDatabase db = getReadableDatabase();
             Cursor c = db.query(TABLE_CARS, null, COMPANY + " LIKE ?",
                     new String[]{"%" + companyQuery + "%"}, null, null, null)) {

            if (c != null && c.moveToFirst()) {
                do {
                    String code = c.getString(c.getColumnIndexOrThrow(CODE));
                    String company = c.getString(c.getColumnIndexOrThrow(COMPANY));
                    String model = c.getString(c.getColumnIndexOrThrow(MODEL));
                    int year = c.getInt(c.getColumnIndexOrThrow(YEAR));
                    double price = c.getDouble(c.getColumnIndexOrThrow(PRICE));

                    Car car = new Car(code, company, model, year, price);
                    arrayList.add(car);
                } while (c.moveToNext());
            }
        }
        return arrayList;
    }

    public void deleteByCode(String code) {
        try (SQLiteDatabase db = getWritableDatabase()) {
            db.delete(TABLE_CARS, CODE + " = ?", new String[]{code});
        }
    }

    public void deleteByModel(String model) {
        try (SQLiteDatabase db = getWritableDatabase()) {
            db.delete(TABLE_CARS, MODEL + " = ?", new String[]{model});
        }
    }

    public void updateCarField(String oldVal, String newVal, String field) {
        try (SQLiteDatabase db = getWritableDatabase()) {
            ContentValues cv = new ContentValues();
            cv.put(field, newVal);
            db.update(TABLE_CARS, cv, field + " = ?", new String[]{oldVal});
        }
    }
}
