package com.zeev.fraiman.carsdb;

import androidx.appcompat.app.AppCompatActivity;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;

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
                stOld=etOld.getText().toString();
                stNew=etNew.getText().toString();

                if (rbCompany.isChecked()) {
                    fieldUpdate = HelperDB.COMPANY;
                } else if (rbModel.isChecked()) {
                    fieldUpdate = HelperDB.MODEL;
                } else if (rbYear.isChecked()) {
                    fieldUpdate = HelperDB.YEAR;
                } else if (rbPrice.isChecked()) {
                    fieldUpdate = HelperDB.PRICE;
                }

                if (!fieldUpdate.isEmpty()) {
                    hlp.updateCarField(stOld, stNew, fieldUpdate);
                }

                etNew.setText("");
                etOld.setText("");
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