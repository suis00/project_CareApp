package com.example.teamproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CalendarActivity extends AppCompatActivity {

    private CalendarView calendarView;
    private EditText editTextDate;
    private Button nextButton;
    private String selectedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);

        calendarView = findViewById(R.id.calendarView);
        editTextDate = findViewById(R.id.editTextDate);
        nextButton = findViewById(R.id.Nextbutton);

        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            selectedDate = year + "-" + (month + 1) + "-" + dayOfMonth;
            editTextDate.setText(selectedDate);
        });

        nextButton.setOnClickListener(v -> {
            if (selectedDate.isEmpty()) {
                Toast.makeText(this, "날짜를 선택해주세요!", Toast.LENGTH_SHORT).show();
                return;
            }
            UserInfo userInfo = (UserInfo) getIntent().getSerializableExtra("userInfo");
            Intent intent = new Intent(this, ReserveActivity.class);
            intent.putExtra("userInfo", userInfo);
            intent.putExtra("selectedDate", selectedDate);
            startActivity(intent);
        });
    }
}