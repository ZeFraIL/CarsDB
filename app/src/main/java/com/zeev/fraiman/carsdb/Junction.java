package com.zeev.fraiman.carsdb;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Junction extends AppCompatActivity {

    private static final int PERMISSION_REQUEST_CODE = 101;
    private HelperDB helperDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_junction);

        helperDB = HelperDB.getInstance(this);
        NotificationHelper.createNotificationChannel(this);
        checkNotificationPermission();

        if (savedInstanceState == null) {
            checkIfDatabaseEmpty();
        }
    }

    private void checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, PERMISSION_REQUEST_CODE);
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Notifications permission granted", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void checkIfDatabaseEmpty() {
        Handler mainHandler = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() {
            @Override
            public void run() {
                final boolean isEmpty = helperDB.getCarsCount() == 0;
                if (isEmpty) {
                    mainHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            if (isFinishing() || isDestroyed()) return;
                            showLoadSampleDialog(true);
                        }
                    });
                }
            }
        }).start();
    }

    public void goLoadSample(View view) {
        showLoadSampleDialog(false);
    }

    private void showLoadSampleDialog(boolean isEmptyDb) {
        AlertDialog.Builder adb = new AlertDialog.Builder(this);
        adb.setTitle(R.string.dialog_load_sample_title);
        adb.setMessage(isEmptyDb ? R.string.dialog_load_sample_empty_msg : R.string.dialog_load_sample_msg);
        adb.setPositiveButton(R.string.dialog_yes, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                loadSampleCarsFromRaw();
            }
        });
        adb.setNegativeButton(R.string.dialog_cancel, null);
        adb.create().show();
    }

    private void loadSampleCarsFromRaw() {
        Handler mainHandler = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    final List<Car> sampleCars = parseSampleCars();
                    helperDB.addCars(sampleCars);

                    mainHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            if (isFinishing() || isDestroyed()) return;

                            int count = sampleCars.size();
                            Toast.makeText(
                                    Junction.this,
                                    getString(R.string.msg_sample_cars_loaded, count),
                                    Toast.LENGTH_LONG
                            ).show();

                            NotificationHelper.sendNotification(
                                    Junction.this,
                                    getString(R.string.notif_sample_loaded_title),
                                    getString(R.string.notif_sample_loaded_msg, count)
                            );
                        }
                    });
                } catch (IOException | NumberFormatException e) {
                    mainHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            if (isFinishing() || isDestroyed()) return;

                            Toast.makeText(Junction.this, R.string.msg_sample_cars_error, Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        }).start();
    }

    private List<Car> parseSampleCars() throws IOException {
        List<Car> cars = new ArrayList<>();
        try (InputStream is = getResources().openRawResource(R.raw.cars_sample);
             BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    String code = parts[0].trim();
                    String company = parts[1].trim();
                    String model = parts[2].trim();
                    int year = Integer.parseInt(parts[3].trim());
                    double price = Double.parseDouble(parts[4].trim());
                    cars.add(new Car(code, company, model, year, price));
                } else if (parts.length == 4) {
                    String code = UUID.randomUUID().toString();
                    String company = parts[0].trim();
                    String model = parts[1].trim();
                    int year = Integer.parseInt(parts[2].trim());
                    double price = Double.parseDouble(parts[3].trim());
                    cars.add(new Car(code, company, model, year, price));
                }
            }
        }
        return cars;
    }

    public void goInsert(View view) {
        Intent go = new Intent(this, InsertCar.class);
        startActivity(go);
    }

    public void goView(View view) {
        Intent go = new Intent(this, ViewData.class);
        startActivity(go);
    }

    public void goUpdate(View view) {
        Intent go = new Intent(this, UpdateData.class);
        startActivity(go);
    }

    public void goDelete(View view) {
        Intent go = new Intent(this, DeleteCarActivity.class);
        startActivity(go);
    }
}
