package com.example.daothucongdasy.repository;

import com.example.daothucongdasy.model.User;

import java.util.ArrayList;

public class UserRepository {
    private static ArrayList<User> users = new ArrayList<>();
    public static ArrayList<User> getUsers() {
        return users;
    }
    public static void addUser(User user) {
        users.add(user);
    }
    public static void removeUser(User user) {
        users.remove(user);
    }
    public User getUser(String email) {
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        return null;
    }

    public boolean checkUser(String email, String password) {
        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
}
