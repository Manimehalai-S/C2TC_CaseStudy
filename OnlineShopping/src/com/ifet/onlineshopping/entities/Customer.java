package com.ifet.onlineshopping.entities;

import java.util.ArrayList;
import java.util.List;

public class Customer extends user {
    private String address;
    private ShoppingCart shoppingCart;
    private List<Order> orders;

    public Customer(int userId, String username, String email, String address) {
        super(userId, address, address);
        this.address = address;
        this.shoppingCart = new ShoppingCart(this);
        this.orders = new ArrayList<>();
    }

    public String getAddress() { return address; }
    public ShoppingCart getShoppingCart() { return shoppingCart; }
    public List<Order> getOrders() { return orders; }

    @Override
    public String getRole() { return "Customer"; }

    @Override
    public String toString() {
        return "Customer[" + userId + "] " + username;
    }
}
