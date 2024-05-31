package com.example.daothucongdasy.views.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.daothucongdasy.Database.DatabaseHelper;
import com.example.daothucongdasy.R;
import com.example.daothucongdasy.repository.UserRepository;

public class LoginActivity extends AppCompatActivity {
    Button btnLogin;
    EditText edEmail, edPassword;
    TextView tvRegisterNow;
    DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        databaseHelper = new DatabaseHelper(this);
        setContentView(R.layout.activity_login);
        btnLogin = findViewById(R.id.btnLogin);
        edEmail = findViewById(R.id.edEmail);
        edPassword = findViewById(R.id.edPassword);
        tvRegisterNow = findViewById(R.id.tvRegisterNow);
        tvRegisterNow.setOnClickListener(v -> {
            Intent intent = new Intent(this, SignUpActivity.class);
            startActivity(intent);
        });

        Intent intent = getIntent();
        if(intent != null){
            String email = intent.getStringExtra("email");
            String password = intent.getStringExtra("password");
            edEmail.setText(email);
            edPassword.setText(password);
        }
        btnLogin.setOnClickListener(v -> {
            login();
        });
    }

    private void login(){
        String email = edEmail.getText().toString();
        String password = edPassword.getText().toString();
        if (databaseHelper.checkUser(email, password)) {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        }else{
            Toast.makeText(this, "Email hoặc mật khẩu không chính xác.", Toast.LENGTH_SHORT).show();
        }
    }
}