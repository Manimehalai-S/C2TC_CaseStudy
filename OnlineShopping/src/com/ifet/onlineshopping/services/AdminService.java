package com.ifet.onlineshopping.services;

import com.ifet.onlineshopping.entities.*;
import java.util.*;

public class AdminService {
    private Map<String, Admin> admins = new HashMap<>();
    private int idGen = 100;

    public AdminService() {
        // Default admin
        admins.put("admin", new Admin(idGen++, "admin", "admin@shop.com"));
    }

    public Admin login(String username) {
        return admins.get(username);
    }
}
