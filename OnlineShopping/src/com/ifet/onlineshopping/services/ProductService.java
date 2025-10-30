package com.ifet.onlineshopping.services;

import com.ifet.onlineshopping.entities.*;
import java.util.*;

public class ProductService {
    private Map<Integer, Product> products = new HashMap<>();
    private int productIdGen = 100;

    public Product addProduct(String name, double price, int stock) {
        Product p = new Product(productIdGen++, name, price, stock);
        products.put(p.getProductId(), p);
        return p;
    }

    public boolean removeProduct(int id) {
        return products.remove(id) != null;
    }

    public boolean updateProduct(int id, String name, Double price, Integer stock) {
        Product p = products.get(id);
        if (p == null) return false;
        if (name != null) p.setName(name);
        if (price != null) p.setPrice(price);
        if (stock != null) p.setStockQuantity(stock);
        return true;
    }

    public Collection<Product> listProducts() { return products.values(); }

    public Product findById(int id) { return products.get(id); }
}