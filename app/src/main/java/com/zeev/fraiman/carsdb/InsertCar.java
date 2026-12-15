package com.zeev.fraiman.carsdb;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.UUID;

public class InsertCar extends AppCompatActivity {

    private HelperDB hlp;
    private Button bInsert;
    private EditText etCompany, etModel, etYear, etPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insert_car);

        hlp = HelperDB.getInstance(this);
        initComponents();

        bInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                insertCarData();
            }
        });
    }

    private void initComponents() {
        bInsert = findViewById(R.id.bInsert);
        etCompany = findViewById(R.id.etCompany);
        etModel = findViewById(R.id.etModel);
        etYear = findViewById(R.id.etYear);
        etPrice = findViewById(R.id.etPrice);
    }

    public void insertCarData() {
        String stCompany = etCompany.getText().toString().trim();
        String stModel = etModel.getText().toString().trim();
        String stYear = etYear.getText().toString().trim();
        String stPrice = etPrice.getText().toString().trim();

        if (stCompany.isEmpty() || stModel.isEmpty() || stYear.isEmpty() || stPrice.isEmpty()) {
            Toast.makeText(this, R.string.msg_fill_all_fields, Toast.LENGTH_SHORT).show();
            return;
        }

        int caryear;
        double carprice;
        try {
            caryear = Integer.parseInt(stYear);
            carprice = Double.parseDouble(stPrice);
        } catch (NumberFormatException e) {
            Toast.makeText(this, R.string.msg_numbers_required, Toast.LENGTH_SHORT).show();
            return;
        }

        String stCode = UUID.randomUUID().toString();
        final Car car = new Car(stCode, stCompany, stModel, caryear, carprice);

        Handler mainHandler = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() {
            @Override
            public void run() {
                hlp.addCar(car);

                mainHandler.post(new Runnable() {
                    @Override
                    public void run() {
                        if (isFinishing() || isDestroyed()) return;

                        etCompany.setText("");
                        etModel.setText("");
                        etYear.setText("");
                        etPrice.setText("");

                        Toast.makeText(InsertCar.this, R.string.msg_car_added, Toast.LENGTH_LONG).show();

                        NotificationHelper.sendNotification(
                                InsertCar.this,
                                getString(R.string.notif_car_added_title),
                                "Car " + car.getCompany() + " " + car.getModel() + " saved successfully"
                        );
                    }
                });
            }
        }).start();
    }
}
