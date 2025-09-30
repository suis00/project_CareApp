package com.example.teamproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editTextId, editTextPassword;
    Button buttonLogin, buttonJoin;
    TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextId = findViewById(R.id.editTextId);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        buttonJoin = findViewById(R.id.buttonJoin);
        textViewResult = findViewById(R.id.textViewResult);

        buttonLogin.setOnClickListener(v -> {
            String inputId = editTextId.getText().toString().trim();
            String inputPw = editTextPassword.getText().toString().trim();

            SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String savedId = prefs.getString("userId", null);
            String savedPw = prefs.getString("userPw", null);

            if (savedId == null || savedPw == null) {
                Toast.makeText(this, "회원가입 먼저 진행해주세요!", Toast.LENGTH_SHORT).show();
                textViewResult.setText("회원가입 필요");
                return;
            }

            if (isUserValid(inputId, inputPw)) {
                Toast.makeText(this, "로그인 성공!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(intent);
                finish();
            } else {
                textViewResult.setText("로그인 실패: 정보가 일치하지 않습니다.");
            }
        });

        buttonJoin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private boolean isUserValid(String username, String password) {
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String savedId = prefs.getString("userId", "");
        String savedPw = prefs.getString("userPw", "");
        return username.equals(savedId) && password.equals(savedPw);
    }
}