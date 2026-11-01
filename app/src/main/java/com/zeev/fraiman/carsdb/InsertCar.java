package com.zeev.fraiman.carsdb;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.Calendar;

public class InsertCar extends AppCompatActivity {

    HelperDB hlp;
    Button bInsert;
    EditText etCompany, etModel, etYear, etPrice;
    String stCode, stCompany, stModel, stYear, stPrice;
    int caryear;
    double carprice;
    Car car;
    Calendar c;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insert_car);

        hlp = new HelperDB(this);
        initComponents();

        bInsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                insertCarData();
            }
        });

    }

    private void initComponents() {
        bInsert=findViewById(R.id.bInsert);
        etCompany=findViewById(R.id.etCompany);
        etModel=findViewById(R.id.etModel);
        etYear=findViewById(R.id.etYear);
        etPrice=findViewById(R.id.etPrice);
    }

    public void insertCarData() {
        stCompany = etCompany.getText().toString().trim();
        stModel = etModel.getText().toString().trim();
        stYear = etYear.getText().toString().trim();
        stPrice = etPrice.getText().toString().trim();

        if (stCompany.isEmpty() || stModel.isEmpty() || stYear.isEmpty() || stPrice.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            caryear = Integer.parseInt(stYear);
            carprice = Double.parseDouble(stPrice);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Year and price must be numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        c = Calendar.getInstance();
        stCode=""+c.get(Calendar.YEAR)+c.get(Calendar.MONTH)+c.get(Calendar.DAY_OF_MONTH)+
                c.get(Calendar.HOUR_OF_DAY)+c.get(Calendar.MINUTE)+c.get(Calendar.MILLISECOND);




        car = new Car(stCode, stCompany, stModel, caryear, carprice);

        Handler mainHandler = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() {
            @Override
            public void run() {
                hlp.addCar(car);

                mainHandler.post(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(InsertCar.this, "Finish" + car.toString(), Toast.LENGTH_SHORT).show();

                        etCompany.setText("");
                        etModel.setText("");
                        etYear.setText("");
                        etPrice.setText("");

                        Toast.makeText(InsertCar.this, "Ok, new car added", Toast.LENGTH_LONG).show();

                        NotificationHelper.sendNotification(
                                InsertCar.this,
                                "Car Added",
                                "Car " + car.getCompany() + " " + car.getModel() + " saved successfully"
                        );
                    }
                });
            }
        }).start();
    }
}