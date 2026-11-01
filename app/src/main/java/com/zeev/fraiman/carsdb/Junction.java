package com.zeev.fraiman.carsdb;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;

public class Junction extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_junction);

        NotificationHelper.createNotificationChannel(this);
        checkNotificationPermission();

        if (savedInstanceState != null) {
            String value = savedInstanceState.getString("key");
            int count = savedInstanceState.getInt("count");
        }
    }

    private void checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("key", "value");
        outState.putInt("count", 10);
    }

    public void goInsert(View view) {
        Intent go=new Intent(getApplicationContext(), InsertCar.class);
        startActivity(go);
    }

    public void goView(View view) {
        Intent go=new Intent(getApplicationContext(), ViewData.class);
        startActivity(go);
    }

    public void goUpdate(View view) {
        Intent go=new Intent(getApplicationContext(), UpdateData.class);
        startActivity(go);
    }

    public void goDelete(View view) {
        Intent go=new Intent(getApplicationContext(), DeleteCarActivity.class);
        startActivity(go);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        return super.onCreateOptionsMenu(menu);
    }
}