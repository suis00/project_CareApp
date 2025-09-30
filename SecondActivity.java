package com.example.teamproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    Button rgbutton;
    EditText eTName, eTAge, eTAddress, eTRequire, eTCaution, eTCost;
    RadioGroup radioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        rgbutton = findViewById(R.id.RGbutton);
        eTName = findViewById(R.id.editTextName);
        eTAge = findViewById(R.id.editTextAge);
        eTAddress = findViewById(R.id.editTextAddress);
        radioGroup = findViewById(R.id.radioGroup);
        eTRequire = findViewById(R.id.editTextRequire);
        eTCaution = findViewById(R.id.editTextCaution);
        eTCost = findViewById(R.id.editTextCost);


        rgbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = eTName.getText().toString().trim();
                String age = eTAge.getText().toString().trim();
                String address = eTAddress.getText().toString().trim();
                String require = eTRequire.getText().toString().trim();
                String caution = eTCaution.getText().toString().trim();
                String cost = eTCost.getText().toString().trim();

                int selectedGenderId = radioGroup.getCheckedRadioButtonId();
                if (name.isEmpty() || age.isEmpty() || address.isEmpty() || selectedGenderId == -1 || require.isEmpty() || caution.isEmpty() || cost.isEmpty()) {
                    Toast.makeText(SecondActivity.this, "정보를 모두 입력해주세요!", Toast.LENGTH_SHORT).show();
                    return;
                }

                String gender = ((android.widget.RadioButton) findViewById(selectedGenderId)).getText().toString();
                UserInfo userInfo = new UserInfo(name, age, address, gender, require, caution, cost);

                Intent intent = new Intent(SecondActivity.this, CalendarActivity.class);
                intent.putExtra("userInfo", userInfo);
                startActivity(intent);
            }
        });
    }
}