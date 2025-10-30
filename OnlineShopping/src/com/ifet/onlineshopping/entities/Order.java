package com.ifet.onlineshopping.entities;

import java.util.*;

public class Order {
    private int orderId;
    private Customer customer;
    private List<ProductQuantityPair> items;
    private String status; // Pending, Completed, Delivered, Cancelled
    public Order(int orderId, Customer customer, List<ProductQuantityPair> items) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>(items);
        this.status = "Pending";
        new Date();
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public List<ProductQuantityPair> getItems() { return items; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getTotal() {
        return items.stream()
            .mapToDouble(p -> p.getProduct().getPrice() * p.getQuantity())
            .sum();
    }

    @Override
    public String toString() {
        return "Order " + orderId + " | " + customer.getUsername() + " | " + status + " | Total ₹" + getTotal();
    }
}