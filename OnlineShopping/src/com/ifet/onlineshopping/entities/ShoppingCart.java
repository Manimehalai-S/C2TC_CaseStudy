package com.ifet.onlineshopping.entities;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private Customer owner;
    private Map<Product, Integer> items;

    public ShoppingCart(Customer owner) {
        this.owner = owner;
        this.items = new HashMap<>();
    }

    public void addProduct(Product product, int quantity) {
        items.merge(product, quantity, Integer::sum);
    }

    public void removeProduct(Product product) {
        items.remove(product);
    }

    public void clear() {
        items.clear();
    }

    public Map<Product, Integer> getItems() { return items; }

    public double getTotal() {
        return items.entrySet().stream()
            .mapToDouble(e -> e.getKey().getPrice() * e.getValue())
            .sum();
    }

    @Override
    public String toString() {
        if (items.isEmpty()) return "Cart is empty.";
        StringBuilder sb = new StringBuilder();
        items.forEach((p, q) -> sb.append(p.getName() + " x " + q + "\n"));
        sb.append("Total: ₹" + getTotal());
        return sb.toString();
    }
}