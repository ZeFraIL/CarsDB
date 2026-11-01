package com.zeev.fraiman.carsdb;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ViewData extends AppCompatActivity {

    HelperDB helperDB;

    ListView lvCars;
    ArrayList<Car> alCars;
    ArrayList<String> info;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_data);

        lvCars = findViewById(R.id.lvCars);
        helperDB = new HelperDB(this);
    }

    public void viewAll(View view) {
        Handler mainHandler = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() {
            @Override
            public void run() {
                alCars = helperDB.allData();
                info = new ArrayList<>();

                for (Car car : alCars) {
                    info.add(car.toString());
                }

                mainHandler.post(new Runnable() {
                    @Override
                    public void run() {
                        adapter = new ArrayAdapter<>(ViewData.this, android.R.layout.simple_list_item_1, info);
                        lvCars.setAdapter(adapter);

                        lvCars.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                            @Override
                            public void onItemClick(AdapterView<?> parent, View view, final int position, long id) {
                                final Car selectedCar = alCars.get(position);
                                AlertDialog.Builder adb = new AlertDialog.Builder(ViewData.this);
                                adb.setTitle("Your data:");
                                adb.setMessage(selectedCar.toString());
                                adb.setPositiveButton("Update this item", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {

                                    }
                                });
                                adb.setNegativeButton("Delete this item", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        AlertDialog.Builder confirm = new AlertDialog.Builder(ViewData.this);
                                        confirm.setTitle("Deletion");
                                        confirm.setMessage("Are you sure you want to delete this record?");
                                        confirm.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                                            @Override
                                            public void onClick(DialogInterface dialog, int which) {
                                                new Thread(new Runnable() {
                                                    @Override
                                                    public void run() {
                                                        helperDB.deleteByCode(selectedCar.getCode());

                                                        mainHandler.post(new Runnable() {
                                                            @Override
                                                            public void run() {
                                                                Toast.makeText(ViewData.this, "Deleted", Toast.LENGTH_SHORT).show();

                                                                NotificationHelper.sendNotification(
                                                                        ViewData.this,
                                                                        "Record Deleted",
                                                                        "Car " + selectedCar.getCompany() + " " + selectedCar.getModel() + " deleted"
                                                                );

                                                                viewAll(null);
                                                            }
                                                        });
                                                    }
                                                }).start();
                                            }
                                        });
                                        confirm.setNegativeButton("No", null);
                                        confirm.show();
                                    }
                                });
                                adb.setNeutralButton("Cancel", null);
                                adb.create().show();
                            }
                        });
                    }
                });
            }
        }).start();
    }

    public void byCompany(View view) {
        AlertDialog.Builder adb = new AlertDialog.Builder(ViewData.this);
        adb.setTitle("Write company by query");
        final EditText et = new EditText(this);
        adb.setView(et);
        adb.setPositiveButton("Ok", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String st = et.getText().toString();
                // Company search logic can be added here
            }
        });
        adb.setNegativeButton("Cancel", null);
        adb.create().show();
    }
}