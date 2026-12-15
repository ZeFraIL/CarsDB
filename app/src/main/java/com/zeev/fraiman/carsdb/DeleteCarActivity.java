package com.zeev.fraiman.carsdb;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class DeleteCarActivity extends AppCompatActivity {

    private EditText etCarModelToDelete;
    private Button btnDeleteCar;
    private HelperDB helperDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_car);

        etCarModelToDelete = findViewById(R.id.etCarModelToDelete);
        btnDeleteCar = findViewById(R.id.btnDeleteCar);

        helperDB = HelperDB.getInstance(this);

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
                                    if (isFinishing() || isDestroyed()) return;

                                    Toast.makeText(DeleteCarActivity.this, R.string.msg_car_deleted, Toast.LENGTH_SHORT).show();
                                    etCarModelToDelete.setText("");

                                    NotificationHelper.sendNotification(
                                            DeleteCarActivity.this,
                                            getString(R.string.notif_car_deleted_title),
                                            "Car model \"" + model + "\" removed from database"
                                    );
                                }
                            });
                        }
                    }).start();
                } else {
                    Toast.makeText(DeleteCarActivity.this, R.string.msg_enter_model, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
