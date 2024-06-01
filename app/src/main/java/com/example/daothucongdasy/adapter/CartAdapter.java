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

import com.example.daothucongdasy.model.ProductOrder;

import java.util.ArrayList;
import java.util.List;

import com.example.daothucongdasy.R;
import com.example.daothucongdasy.views.activity.CartActivity;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder>{
    List<ProductOrder> mList;
    Context context;

    public CartAdapter(Context context, List<ProductOrder> mList) {
        this.mList = mList;
        this.context = context;
    }
    @NonNull
    @Override
    public CartAdapter.CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartAdapter.CartViewHolder holder, int position) {
        ProductOrder productOrder = mList.get(position);
        holder.productName.setText(productOrder.getName());
        holder.productPrice.setText(String.valueOf(productOrder.getPrice()));
        holder.productQuantity.setText(String.valueOf(productOrder.getQuantity()));
        holder.productImage.setImageURI(productOrder.getImage());
        holder.productTotalPrice.setText(String.valueOf(productOrder.getTotalPrice()));
        holder.btnRemove.setOnClickListener(v -> {
            mList.remove(position);
        });
        holder.btnIncrease.setOnClickListener(v -> {
            ((CartActivity)context).increaseQuantity(productOrder.getId(), productOrder.getQuantity() + 1);
        });

        holder.btnDecrease.setOnClickListener(v -> {
            if (productOrder.getQuantity() > 1) {
                ((CartActivity)context).decreaseQuantity(productOrder.getId());
            }
        });

        holder.btnRemove.setOnClickListener(v -> {
            ((CartActivity)context).removeProduct(productOrder.getId());
        });
    }

    @Override
    public int getItemCount() {
        return mList.size();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName, productPrice, productQuantity, productTotalPrice;
        Button btnRemove, btnIncrease, btnDecrease;
        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.ivProductImage);
            productName = itemView.findViewById(R.id.tvProductName);
            productPrice = itemView.findViewById(R.id.tvProductPrice);
            productQuantity = itemView.findViewById(R.id.tvProductQuantity);
            productTotalPrice = itemView.findViewById(R.id.tvTotalPrice);
            btnRemove = itemView.findViewById(R.id.btnRemove);
            btnIncrease = itemView.findViewById(R.id.btnPlus);
            btnDecrease = itemView.findViewById(R.id.btnMinus);
        }
    }

    public void updateList(List<ProductOrder> newList) {
        this.mList = newList;
        notifyDataSetChanged();
    }
}
