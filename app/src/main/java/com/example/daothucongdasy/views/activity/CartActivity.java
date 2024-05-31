package com.example.daothucongdasy.views.activity;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.daothucongdasy.Database.DatabaseHelper;
import com.example.daothucongdasy.R;

public class CartActivity extends AppCompatActivity {
    ListView lvCart;
    DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);
        lvCart = findViewById(R.id.lvCart);
        databaseHelper = new DatabaseHelper(this);
    }
}