package com.example.daothucongdasy.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.daothucongdasy.R;
import com.example.daothucongdasy.model.Cart;
import com.example.daothucongdasy.model.Product;
import com.example.daothucongdasy.views.activity.MainActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class HomeAdapter extends RecyclerView.Adapter<HomeAdapter.HomeViewHolder>{
    private ArrayList<Product> products;
    public Cart cart = new Cart();
    Context context;

    public HomeAdapter(Context context, ArrayList<Product> products) {
        this.products = products;
        this.context = context;
    }

    @NonNull
    @Override
    public HomeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new HomeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HomeViewHolder holder, int position) {
        Product product = products.get(position);
        holder.tvName.setText(product.getName());
        holder.tvPrice.setText(product.getPrice().toString());
        holder.image.setImageURI(product.getImage());
//        holder.btnAddToCart.setOnClickListener(v -> ((MainActivity)context).addOrder(product.getId(), 1, null, product.getPrice()));
        holder.btnAddToCart.setOnClickListener(v -> {
            if (context instanceof MainActivity) {
                String currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
                ((MainActivity) context).addOrder(product.getId(), 1, currentDate, product.getPrice());
            }
        });
    }

    private void addButtonClick(View view, Product p) {
        cart.addCart(p);
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    public static class HomeViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView tvName, tvPrice;
        Button btnAddToCart;
        public HomeViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.imageView);
            tvName = itemView.findViewById(R.id.tvName);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnAddToCart = itemView.findViewById(R.id.btnAddToCart);
        }
    }
}
