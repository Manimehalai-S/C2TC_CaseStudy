package com.ifet.onlineshopping.entities;

public class Admin extends user{
    public Admin(int userId, String username, String email) {
        super(userId, email, email);
    }

    @Override
    public String getRole() { return "Admin"; }

    @Override
    public String toString() {
        return "Admin[" + userId + "] " + username;
    }
}