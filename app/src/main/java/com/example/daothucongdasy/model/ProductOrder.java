package com.example.daothucongdasy.model;

import android.net.Uri;

public class ProductOrder {
    private int id;
    private String name;
    private float price;
    private Uri image;
    private String description;
    private int quantity;
    private float totalPrice;

    public float getTotalPrice() {
        return totalPrice;
    }

    public ProductOrder(int id, String name, float price, Uri image, String description, int quantity, float totalPrice) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.image = image;
        this.description = description;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public float getPrice() {
        return price;
    }

    public Uri getImage() {
        return image;
    }

    public String getDescription() {
        return description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public void setImage(Uri image) {
        this.image = image;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setTotalPrice(float totalPrice) {
        this.totalPrice = totalPrice;
    }
}
