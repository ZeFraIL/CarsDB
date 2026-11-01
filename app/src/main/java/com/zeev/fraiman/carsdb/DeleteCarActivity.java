package com.zeev.fraiman.carsdb;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

// מחלקה המייצגת את הפעילות (Activity) למחיקת רכב
public class DeleteCarActivity extends AppCompatActivity {

    // הגדרת משתנים לרכיבי הממשק (שדה טקסט וכפתור)
    private EditText etCarModelToDelete;
    private Button btnDeleteCar;
    // משתנה לניהול מסד הנתונים
    private HelperDB helperDB;

    // המתודה הראשית שנקראת כאשר הפעילות נוצרת
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // טעינת קובץ העיצוב (XML) של המסך
        setContentView(R.layout.activity_delete_car);

        // קישור המשתנים לרכיבים הגרפיים בקובץ ה-XML לפי המזהה שלהם
        etCarModelToDelete = findViewById(R.id.etCarModelToDelete);
        btnDeleteCar = findViewById(R.id.btnDeleteCar);

        // יצירת מופע של מחלקת העזר למסד הנתונים
        helperDB = new HelperDB(this);

        // הגדרת מאזין ללחיצה על כפתור המחיקה
        btnDeleteCar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final String model = etCarModelToDelete.getText().toString().trim();

                if (!model.isEmpty()) {
                    Handler mainHandler = new Handler(Looper.getMainLooper());
                    new Thread(new Runnable() {
                        @Override
                        public void run() {
                            helperDB.deleteByModel(model);

                            mainHandler.post(new Runnable() {
                                @Override
                                public void run() {
                                    Toast.makeText(DeleteCarActivity.this, "הרכב נמחק בהצלחה", Toast.LENGTH_SHORT).show();
                                    etCarModelToDelete.setText("");

                                    NotificationHelper.sendNotification(
                                            DeleteCarActivity.this,
                                            "Car Deleted",
                                            "Car model \"" + model + "\" removed from database"
                                    );
                                }
                            });
                        }
                    }).start();
                } else {
                    Toast.makeText(DeleteCarActivity.this, "אנא הכנס דגם רכב", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
