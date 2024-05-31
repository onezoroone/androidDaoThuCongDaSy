package com.example.daothucongdasy.repository;

import com.example.daothucongdasy.model.Product;

import java.util.ArrayList;

public class ProductRepository {
    private static ArrayList<Product> products = new ArrayList<>();
    public ProductRepository(ArrayList<Product> products) {
        for(Product product: products) {
            this.products.add(product);
        }
    }

    public ProductRepository() {
    }

    public static ArrayList<Product> getProducts() {
        return products;
    }
    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public Product getProduct(Integer id) {
        for(Product p : products){
            if(id == p.getId()){
                return p;
            }
        }
        return null;
    }
}
