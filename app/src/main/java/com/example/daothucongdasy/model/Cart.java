package com.example.daothucongdasy.model;

import com.example.daothucongdasy.repository.ProductRepository;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    public static Map<Integer, Integer> cart = new HashMap<>();
    Object keys[];
    ProductRepository productRepository = new ProductRepository();
    private static float totalPrice;

    public float getTotalPrice() {
        return totalPrice;
    }

    public void addCart(Product product) {
        Integer quantity = cart.getOrDefault(product.getId(), 0);
        if(quantity >= 10) return;
        cart.put(product.getId(), quantity + 1);
        totalPrice += product.getPrice();
    }

    public Product getProductByOrder(Integer pos){
        keys = cart.keySet().toArray();
        return productRepository.getProduct(Integer.parseInt(keys[pos].toString()));
    }

    public float getLinePrice (Product p){
        return p.getPrice() * cart.getOrDefault(p.getId(), 0);
    }
    public float getLinePrice (Integer pid){
        Product p = productRepository.getProduct(pid);
        return cart.get(pid) * p.getPrice();
    }

    public void removeCart(Product p){
        Integer quantity = cart.getOrDefault(p.getId(), 0);
        if (quantity <=0) return;
        cart.put(p.getId(), quantity - 1);
        totalPrice -= p.getPrice();
    }
}
