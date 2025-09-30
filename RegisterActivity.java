package com.example.teamproject;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText editLastName, editFirstName, editPhone, editEmail, editPassword, editConfirmPassword;
    Button buttonRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editLastName = findViewById(R.id.editLastName);
        editPhone = findViewById(R.id.editPhone);
        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        editConfirmPassword = findViewById(R.id.editConfirmPassword);
        buttonRegister = findViewById(R.id.buttonRegister);

        buttonRegister.setOnClickListener(v -> {

            String last      = editLastName.getText().toString().trim();
            String phone     = editPhone.getText().toString().trim();
            String email     = editEmail.getText().toString().trim();
            String pw        = editPassword.getText().toString();
            String pwConfirm = editConfirmPassword.getText().toString();


            if (last.isEmpty() || phone.isEmpty()
                    || email.isEmpty() || pw.isEmpty() || pwConfirm.isEmpty()) {
                Toast.makeText(this, "모든 항목을 입력해주세요.", Toast.LENGTH_SHORT).show();
                return;
            }


            if (!pw.equals(pwConfirm)) {
                Toast.makeText(this, "비밀번호가 틀렸어요.", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("userId", last);
            editor.putString("userPw", pw);
            editor.apply();


            Toast.makeText(this, "회원가입 성공!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}