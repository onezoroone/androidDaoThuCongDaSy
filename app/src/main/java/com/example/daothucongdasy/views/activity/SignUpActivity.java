package com.example.daothucongdasy.views.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.daothucongdasy.Database.DatabaseHelper;
import com.example.daothucongdasy.R;

public class SignUpActivity extends AppCompatActivity {
    Button btnSignUp;
    EditText edUsername, edEmail, edPassword, edConfirmPassword;
    TextView tvLoginNow;
    private DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        databaseHelper = new DatabaseHelper(this);
        btnSignUp = findViewById(R.id.btnSignUp);
        edUsername = findViewById(R.id.edUsername);
        edEmail = findViewById(R.id.edEmail);
        edPassword = findViewById(R.id.edPassword);
        edConfirmPassword = findViewById(R.id.edConfirmPassword);
        tvLoginNow = findViewById(R.id.tvLoginNow);
        tvLoginNow.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
        });
        btnSignUp.setOnClickListener(v -> {
            addUser();
        });
    }

    private void addUser(){
        String username = edUsername.getText().toString();
        String email = edEmail.getText().toString();
        String password = edPassword.getText().toString();
        String confirmPassword = edConfirmPassword.getText().toString();
        if (password.equals(confirmPassword)) {
            if (databaseHelper.addUser(username, email, password)) {
                Intent intent = new Intent(this, LoginActivity.class);
                intent.putExtra("email", email);
                intent.putExtra("password", password);
                Toast.makeText(this, "Đăng ký thành công.", Toast.LENGTH_SHORT).show();
                startActivity(intent);
            } else {
                Toast.makeText(this, "Email đã tồn tại.", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Mật khẩu xác nhận không khớp.", Toast.LENGTH_SHORT).show();
        }
    }
}