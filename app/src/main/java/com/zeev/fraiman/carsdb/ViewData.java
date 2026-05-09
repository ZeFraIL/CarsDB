package com.zeev.fraiman.carsdb;


import android.app.AlertDialog;
import android.content.DialogInterface;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ViewUtils;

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

        lvCars=findViewById(R.id.lvCars);
    }

    public void viewAll(View view) {
        helperDB = new HelperDB(this);
        alCars = helperDB.allData();
        info = new ArrayList<>();

        for (Car car : alCars) {
            info.add(car.toString());
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, info);
        lvCars.setAdapter(adapter);

        lvCars.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                AlertDialog.Builder adb=new AlertDialog.Builder(ViewData.this);
                adb.setTitle("Your data:");
                adb.setMessage(alCars.get(position).toString());
                adb.setPositiveButton("Update this item", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                    }
                });
                adb.setNegativeButton("Delete this item", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        AlertDialog.Builder confirm = new AlertDialog.Builder(ViewData.this);
                        confirm.setTitle("Удаление");
                        confirm.setMessage("Вы уверены, что хотите удалить эту запись?");
                        confirm.setPositiveButton("Да", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                helperDB.deleteByCode(alCars.get(position).getCode());
                                viewAll(null); // Обновляем список
                                Toast.makeText(ViewData.this, "Удалено", Toast.LENGTH_SHORT).show();
                            }
                        });
                        confirm.setNegativeButton("Нет", null);
                        confirm.show();
                    }
                });
                adb.setNeutralButton("Cancel", null);
                adb.create().show();
            }
        });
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
                // Здесь можно добавить логику поиска по компании
            }
        });
        adb.setNegativeButton("Cancel", null);
        adb.create().show();
    }
}