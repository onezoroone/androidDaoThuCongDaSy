package com.example.daothucongdasy.views.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.daothucongdasy.Database.DatabaseHelper;
import com.example.daothucongdasy.R;
import com.example.daothucongdasy.adapter.HomeAdapter;
import com.example.daothucongdasy.databinding.ActivityMainBinding;
import com.example.daothucongdasy.model.Cart;
import com.example.daothucongdasy.repository.ProductRepository;

import java.util.Date;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    RecyclerView rvProduct;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.toolbar);
        rvProduct = binding.rvProduct;
        databaseHelper = new DatabaseHelper(this);
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(this, 2);
        rvProduct.setLayoutManager(layoutManager);
        HomeAdapter homeAdapter = new HomeAdapter(this, databaseHelper.getAllProducts());
        rvProduct.setAdapter(homeAdapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;

    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();
        if (id == R.id.menu_cart){
            Intent intent = new Intent(this, CartActivity.class);
            startActivity(intent);
        }

        return super.onOptionsItemSelected(item);
    }

    public void addOrder(int productId, int quantity, String date, float totalPrice){
        if(databaseHelper.addOrder(productId, quantity, date, totalPrice)){
            Toast.makeText(this, "Đã thêm vào giỏ hàng", Toast.LENGTH_SHORT).show();
        }
    }
}