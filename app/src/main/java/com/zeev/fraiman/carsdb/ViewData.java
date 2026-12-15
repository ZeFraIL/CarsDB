package com.zeev.fraiman.carsdb;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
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

    private HelperDB helperDB;
    private ListView lvCars;
    private ArrayList<Car> alCars;
    private ArrayList<String> info;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_data);

        lvCars = findViewById(R.id.lvCars);
        helperDB = HelperDB.getInstance(this);

        viewAll(null);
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
                        if (isFinishing() || isDestroyed()) return;

                        adapter = new ArrayAdapter<>(ViewData.this, android.R.layout.simple_list_item_1, info);
                        lvCars.setAdapter(adapter);

                        lvCars.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                            @Override
                            public void onItemClick(AdapterView<?> parent, View view, final int position, long id) {
                                final Car selectedCar = alCars.get(position);
                                AlertDialog.Builder adb = new AlertDialog.Builder(ViewData.this);
                                adb.setTitle(R.string.dialog_data_title);
                                adb.setMessage(selectedCar.toString());
                                adb.setPositiveButton(R.string.dialog_update_item, new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        Intent intent = new Intent(ViewData.this, UpdateData.class);
                                        startActivity(intent);
                                    }
                                });
                                adb.setNegativeButton(R.string.dialog_delete_item, new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        AlertDialog.Builder confirm = new AlertDialog.Builder(ViewData.this);
                                        confirm.setTitle(R.string.dialog_deletion_title);
                                        confirm.setMessage(R.string.dialog_confirm_deletion_msg);
                                        confirm.setPositiveButton(R.string.dialog_yes, new DialogInterface.OnClickListener() {
                                            @Override
                                            public void onClick(DialogInterface dialog, int which) {
                                                new Thread(new Runnable() {
                                                    @Override
                                                    public void run() {
                                                        helperDB.deleteByCode(selectedCar.getCode());

                                                        mainHandler.post(new Runnable() {
                                                            @Override
                                                            public void run() {
                                                                if (isFinishing() || isDestroyed()) return;

                                                                Toast.makeText(ViewData.this, R.string.msg_deleted, Toast.LENGTH_SHORT).show();

                                                                NotificationHelper.sendNotification(
                                                                        ViewData.this,
                                                                        getString(R.string.notif_record_deleted_title),
                                                                        "Car " + selectedCar.getCompany() + " " + selectedCar.getModel() + " deleted"
                                                                );

                                                                viewAll(null);
                                                            }
                                                        });
                                                    }
                                                }).start();
                                            }
                                        });
                                        confirm.setNegativeButton(R.string.dialog_no, null);
                                        confirm.show();
                                    }
                                });
                                adb.setNeutralButton(R.string.dialog_cancel, null);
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
        adb.setTitle(R.string.dialog_by_company_title);
        final EditText et = new EditText(this);
        et.setHint(R.string.hint_company);
        adb.setView(et);

        adb.setPositiveButton(R.string.dialog_ok, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                final String query = et.getText().toString().trim();
                if (query.isEmpty()) {
                    viewAll(null);
                    return;
                }

                Handler mainHandler = new Handler(Looper.getMainLooper());
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        alCars = helperDB.getCarsByCompany(query);
                        info = new ArrayList<>();

                        for (Car car : alCars) {
                            info.add(car.toString());
                        }

                        mainHandler.post(new Runnable() {
                            @Override
                            public void run() {
                                if (isFinishing() || isDestroyed()) return;

                                adapter = new ArrayAdapter<>(ViewData.this, android.R.layout.simple_list_item_1, info);
                                lvCars.setAdapter(adapter);
                            }
                        });
                    }
                }).start();
            }
        });

        adb.setNegativeButton(R.string.dialog_cancel, null);
        adb.create().show();
    }
}
