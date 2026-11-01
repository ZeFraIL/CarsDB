package com.zeev.fraiman.carsdb;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

public class UpdateData extends AppCompatActivity {

    RadioButton rbCompany, rbModel, rbYear, rbPrice;
    EditText etOld, etNew;
    Button bUpdate;
    String stOld = "", stNew = "", fieldUpdate = "";
    HelperDB hlp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_data);

        initElements();

        bUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stOld = etOld.getText().toString().trim();
                stNew = etNew.getText().toString().trim();
                fieldUpdate = "";

                if (rbCompany.isChecked()) {
                    fieldUpdate = HelperDB.COMPANY;
                } else if (rbModel.isChecked()) {
                    fieldUpdate = HelperDB.MODEL;
                } else if (rbYear.isChecked()) {
                    fieldUpdate = HelperDB.YEAR;
                } else if (rbPrice.isChecked()) {
                    fieldUpdate = HelperDB.PRICE;
                }

                if (!fieldUpdate.isEmpty() && !stOld.isEmpty() && !stNew.isEmpty()) {
                    final String oldVal = stOld;
                    final String newVal = stNew;
                    final String targetField = fieldUpdate;

                    Handler mainHandler = new Handler(Looper.getMainLooper());
                    new Thread(new Runnable() {
                        @Override
                        public void run() {
                            hlp.updateCarField(oldVal, newVal, targetField);

                            mainHandler.post(new Runnable() {
                                @Override
                                public void run() {
                                    etNew.setText("");
                                    etOld.setText("");
                                    Toast.makeText(UpdateData.this, "Data updated successfully", Toast.LENGTH_SHORT).show();

                                    NotificationHelper.sendNotification(
                                            UpdateData.this,
                                            "Data Updated",
                                            "Field " + targetField + " changed from \"" + oldVal + "\" to \"" + newVal + "\""
                                    );
                                }
                            });
                        }
                    }).start();
                } else {
                    Toast.makeText(UpdateData.this, "Please fill in fields and select a criterion", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void initElements() {
        rbCompany=findViewById(R.id.rbCompany);
        rbModel=findViewById(R.id.rbModel);
        rbYear=findViewById(R.id.rbYear);
        rbPrice=findViewById(R.id.rbPrice);
        etOld=findViewById(R.id.etOld);
        etNew=findViewById(R.id.etNew);
        bUpdate=findViewById(R.id.bUpdate);
        hlp=new HelperDB(UpdateData.this);
    }
}