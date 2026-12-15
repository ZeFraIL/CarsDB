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

    private RadioButton rbCompany, rbModel, rbYear, rbPrice;
    private EditText etOld, etNew;
    private Button bUpdate;
    private HelperDB hlp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_data);

        initElements();

        bUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String stOld = etOld.getText().toString().trim();
                String stNew = etNew.getText().toString().trim();
                String fieldUpdate = "";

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
                                    if (isFinishing() || isDestroyed()) return;

                                    etNew.setText("");
                                    etOld.setText("");
                                    Toast.makeText(UpdateData.this, R.string.msg_data_updated, Toast.LENGTH_SHORT).show();

                                    NotificationHelper.sendNotification(
                                            UpdateData.this,
                                            getString(R.string.notif_data_updated_title),
                                            "Field " + targetField + " changed from \"" + oldVal + "\" to \"" + newVal + "\""
                                    );
                                }
                            });
                        }
                    }).start();
                } else {
                    Toast.makeText(UpdateData.this, R.string.msg_fill_and_select_field, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void initElements() {
        rbCompany = findViewById(R.id.rbCompany);
        rbModel = findViewById(R.id.rbModel);
        rbYear = findViewById(R.id.rbYear);
        rbPrice = findViewById(R.id.rbPrice);
        etOld = findViewById(R.id.etOld);
        etNew = findViewById(R.id.etNew);
        bUpdate = findViewById(R.id.bUpdate);
        hlp = HelperDB.getInstance(this);
    }
}
