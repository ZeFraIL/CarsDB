package com.zeev.fraiman.carsdb;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

class HelperDB extends SQLiteOpenHelper {

    public static final String DB_FILE = "all_cars.db";

    public static final String TABLE_CARS = "Cars";
    public static final String CODE = "Code";
    public static final String COMPANY = "Company";
    public static final String MODEL = "Model";
    public static final String YEAR = "Year";
    public static final String PRICE = "Price";

    public static final String USERS = "Users";
    public static final String USER_ID = "User_id";
    public static final String USER_NAME = "User_name";

    public HelperDB(Context context) {
        super(context, DB_FILE, null, 3);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String st = "CREATE TABLE IF NOT EXISTS " + TABLE_CARS + " ( "
                + CODE + " TEXT, "
                + COMPANY + " TEXT, "
                + MODEL + " TEXT, "
                + YEAR + " INTEGER, "
                + PRICE + " REAL);";
        db.execSQL(st);
        String st2 = "CREATE TABLE IF NOT EXISTS " + USERS + " ( "
                + USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + USER_NAME + " TEXT);";
        db.execSQL(st2);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CARS);
        db.execSQL("DROP TABLE IF EXISTS " + USERS);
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
            db.insert(TABLE_CARS, null, cv);
        }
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

    public void deleteByCompanyAndYearBefore2010(String company) {
        try (SQLiteDatabase db = getWritableDatabase()) {
            db.delete(TABLE_CARS, COMPANY + " = ? AND " + YEAR + " < 2010", new String[]{company});
        }
    }

    public void deleteByPriceGreaterThan2000() {
        try (SQLiteDatabase db = getWritableDatabase()) {
            db.delete(TABLE_CARS, PRICE + " > 2000", null);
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
