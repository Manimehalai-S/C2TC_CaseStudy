package com.ifet.onlineshopping.services;

import com.ifet.onlineshopping.entities.*;
import java.util.*;

public class OrderService {
    private Map<Integer, Order> orders = new HashMap<>();
    private int orderIdGen = 1000;

    public Order placeOrder(Customer customer) {
        if (customer.getShoppingCart().getItems().isEmpty())
            throw new IllegalStateException("Cart is empty.");

        List<ProductQuantityPair> items = new ArrayList<>();
        for (Map.Entry<Product, Integer> entry : customer.getShoppingCart().getItems().entrySet()) {
            Product p = entry.getKey();
            int qty = entry.getValue();
            if (p.getStockQuantity() < qty)
                throw new IllegalStateException("Insufficient stock for " + p.getName());
            p.setStockQuantity(p.getStockQuantity() - qty);
            items.add(new ProductQuantityPair(p, qty));
        }

        Order order = new Order(orderIdGen++, customer, items);
        orders.put(order.getOrderId(), order);
        customer.getOrders().add(order);
        customer.getShoppingCart().clear();
        return order;
    }

    public List<Order> getOrdersByCustomer(Customer customer) {
        return customer.getOrders();
    }

    public boolean updateOrderStatus(int id, String newStatus) {
        Order o = orders.get(id);
        if (o == null) return false;
        o.setStatus(newStatus);
        return true;
    }

    public Collection<Order> listAllOrders() { return orders.values(); }
}
