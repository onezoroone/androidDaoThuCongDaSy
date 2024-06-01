package com.example.daothucongdasy.views.activity;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.daothucongdasy.Database.DatabaseHelper;
import com.example.daothucongdasy.R;
import com.example.daothucongdasy.adapter.CartAdapter;

public class CartActivity extends AppCompatActivity {
    RecyclerView lvCart;
    DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);
        lvCart = findViewById(R.id.lvCart);
        lvCart.setLayoutManager(new LinearLayoutManager(this, RecyclerView.VERTICAL, false));
        databaseHelper = new DatabaseHelper(this);
        CartAdapter cartAdapter = new CartAdapter(this, databaseHelper.getProductsByOrder());
        lvCart.setAdapter(cartAdapter);
    }

    public void increaseQuantity(int productId, int quantity) {
        if(databaseHelper.increaseQuantity(productId, quantity)){
            CartAdapter cartAdapter = new CartAdapter(this, databaseHelper.getProductsByOrder());
            lvCart.setAdapter(cartAdapter);
        }
    }

    public void decreaseQuantity(int productId, int quantity) {
        if(databaseHelper.decreaseQuantity(productId, quantity)){
            CartAdapter cartAdapter = new CartAdapter(this, databaseHelper.getProductsByOrder());
            lvCart.setAdapter(cartAdapter);
        }
    }

    public void removeProduct(int productId) {
        databaseHelper.removeProduct(productId);
        CartAdapter cartAdapter = new CartAdapter(this, databaseHelper.getProductsByOrder());
        lvCart.setAdapter(cartAdapter);
    }
}