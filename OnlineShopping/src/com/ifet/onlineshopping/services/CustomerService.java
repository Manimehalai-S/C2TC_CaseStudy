package com.ifet.onlineshopping.services;

import com.ifet.onlineshopping.entities.*;
import java.util.*;

public class CustomerService {
    private Map<String, Customer> customers = new HashMap<>();
    private int idGen = 1;

    public Customer register(String username, String email, String address) {
        Customer c = new Customer(idGen++, username, email, address);
        customers.put(username, c);
        return c;
    }

    public Customer login(String username) {
        return customers.get(username);
    }
}
