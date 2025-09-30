package com.example.teamproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ReserveActivity extends AppCompatActivity {

    ImageButton imagebutton1, imagebutton2, imagebutton3;
    UserInfo userInfo;
    String selectedDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reserve);

        imagebutton1 = findViewById(R.id.IMV1);
        imagebutton2 = findViewById(R.id.IMV2);
        imagebutton3 = findViewById(R.id.IMV3);

        userInfo = (UserInfo) getIntent().getSerializableExtra("userInfo");
        selectedDate = getIntent().getStringExtra("selectedDate");

        imagebutton1.setOnClickListener(createReservationClickListener("홍길동"));
        imagebutton2.setOnClickListener(createReservationClickListener("무궁화"));
        imagebutton3.setOnClickListener(createReservationClickListener("카리나"));
    }

    private View.OnClickListener createReservationClickListener(String caregiverName) {
        return v -> {
            SharedPreferences prefs = getSharedPreferences("ReservationData", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();

            if (userInfo != null && selectedDate != null) {
                editor.putString("name", userInfo.getName());
                editor.putString("age", userInfo.getAge());
                editor.putString("address", userInfo.getAddress());
                editor.putString("gender", userInfo.getGender());
                editor.putString("require", userInfo.getRequire());
                editor.putString("caution", userInfo.getCaution());
                editor.putString("cost", userInfo.getCost());
                editor.putString("date", selectedDate);
                editor.putString("caregiver", caregiverName);
                editor.apply();
            }

            Toast.makeText(ReserveActivity.this, "예약이 완료되었습니다!", Toast.LENGTH_SHORT).show();

            v.postDelayed(() -> {
                Intent intent = new Intent(ReserveActivity.this, MainActivity2.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }, 300);
        };
    }
}
