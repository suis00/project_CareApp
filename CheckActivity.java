package com.example.teamproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CheckActivity extends AppCompatActivity {

    private LinearLayout reservationInfoLayout;
    private TextView tvNoReservation;
    private Button btnreset, btnback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check);

        reservationInfoLayout = findViewById(R.id.reservationInfoLayout);
        tvNoReservation = findViewById(R.id.tvNoReservation);
        btnreset = findViewById(R.id.btnReset);
        btnback = findViewById(R.id.btnBack);

        SharedPreferences prefs = getSharedPreferences("ReservationData", MODE_PRIVATE);
        String name = prefs.getString("name", null);
        String age = prefs.getString("age", null);
        String gender = prefs.getString("gender", null);
        String address = prefs.getString("address", null);
        String require = prefs.getString("require", null);
        String caution = prefs.getString("caution", null);
        String cost = prefs.getString("cost", null);
        String date = prefs.getString("date", null);
        String caregiver = prefs.getString("caregiver", null);

        if (name != null && date != null && caregiver != null) {
            tvNoReservation.setVisibility(TextView.GONE);
            reservationInfoLayout.setVisibility(LinearLayout.VISIBLE);

            addInfoTextView("예약 날짜 : " + date);
            addInfoTextView("담당 요양보호사 : " + caregiver);
            addInfoTextView("이름 : " + name);
            addInfoTextView("나이 : " + age);
            addInfoTextView("성별 : " + gender);
            addInfoTextView("주소 : " + address);
            addInfoTextView("요청사항 : " + require);
            addInfoTextView("주의사항 : " + caution);
            addInfoTextView("시간당 금액 : " + cost);
        } else {
            tvNoReservation.setVisibility(TextView.VISIBLE);
            reservationInfoLayout.setVisibility(LinearLayout.GONE);
        }

        btnback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CheckActivity.this, MainActivity2.class);
                startActivity(intent);
                finish();
            }
        });

        btnreset.setOnClickListener(v -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();

            reservationInfoLayout.removeAllViews();
            reservationInfoLayout.setVisibility(LinearLayout.GONE);
            tvNoReservation.setVisibility(TextView.VISIBLE);
            Toast.makeText(CheckActivity.this, "예약 정보가 초기화되었습니다.", Toast.LENGTH_SHORT).show();
        });
    }

    private void addInfoTextView(String text) {
        TextView textView = new TextView(this);
        textView.setText(text);
        textView.setTextSize(16);
        textView.setPadding(0, 16, 0, 0);
        reservationInfoLayout.addView(textView);
    }
}
