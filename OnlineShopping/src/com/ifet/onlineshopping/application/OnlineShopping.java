package com.ifet.onlineshopping.application;

import com.ifet.onlineshopping.entities.*;
import com.ifet.onlineshopping.services.*;
import java.util.*;

public class OnlineShopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductService ps = new ProductService();
        OrderService os = new OrderService();
        CustomerService cs = new CustomerService();
        AdminService as = new AdminService();

        // Seed sample products
        ps.addProduct("Laptop", 55000, 10);
        ps.addProduct("Mobile", 20000, 20);

        while (true) {
            System.out.println("--- Online Shopping Menu ---");
            System.out.println("1) Login as Customer");
            System.out.println("2) Login as Admin");
            System.out.println("3) Register as Customer");
            System.out.println("0) Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            if (choice == 0) break;

            switch (choice) {
                case 1:
                    System.out.print("Username: ");
                    Customer cust = cs.login(sc.next());
                    if (cust == null) System.out.println("Not found. Register first!");
                    else customerMenu(sc, cust, ps, os);
                    break;
                case 2:
                    System.out.print("Admin username: ");
                    Admin admin = as.login(sc.next());
                    if (admin == null) System.out.println("Invalid admin.");
                    else adminMenu(sc, admin, ps, os);
                    break;
                case 3:
                    System.out.print("Username: ");
                    String u = sc.next();
                    System.out.print("Email: ");
                    String e = sc.next();
                    System.out.print("Address: ");
                    String a = sc.next();
                    cs.register(u, e, a);
                    System.out.println("Registered successfully!");
                    break;
            }
        }
        sc.close();
    }

    private static void customerMenu(Scanner sc, Customer c, ProductService ps, OrderService os) {
        while (true) {
            System.out.println("\\n--- Customer Menu ---");
            System.out.println("1) Browse Products");
            System.out.println("2) Add to Cart");
            System.out.println("3) View Cart");
            System.out.println("4) Place Order");
            System.out.println("5) View My Orders");
            System.out.println("0) Logout");
            int ch = sc.nextInt();
            if (ch == 0) break;

            switch (ch) {
                case 1:
                    ps.listProducts().forEach(System.out::println);
                    break;
                case 2:
                    System.out.print("Product ID: ");
                    int id = sc.nextInt();
                    Product p = ps.findById(id);
                    if (p == null) System.out.println("Invalid product.");
                    else {
                        System.out.print("Quantity: ");
                        int q = sc.nextInt();
                        c.getShoppingCart().addProduct(p, q);
                        System.out.println("Added to cart.");
                    }
                    break;
                case 3:
                    System.out.println(c.getShoppingCart());
                    break;
                case 4:
                    try {
                        Order o = os.placeOrder(c);
                        System.out.println("Order placed: " + o);
                    } catch (Exception ex) {
                        System.out.println("Error: " + ex.getMessage());
                    }
                    break;
                case 5:
                    c.getOrders().forEach(System.out::println);
                    break;
            }
        }
    }

    private static void adminMenu(Scanner sc, Admin a, ProductService ps, OrderService os) {
        while (true) {
            System.out.println("\\n--- Admin Menu ---");
            System.out.println("1) View Products");
            System.out.println("2) Add Product");
            System.out.println("3) Remove Product");
            System.out.println("4) View All Orders");
            System.out.println("5) Update Order Status");
            System.out.println("0) Logout");
            int ch = sc.nextInt();
            if (ch == 0) break;

            switch (ch) {
                case 1: ps.listProducts().forEach(System.out::println); break;
                case 2:
                    System.out.print("Name: ");
                    String n = sc.next();
                    System.out.print("Price: ");
                    double pr = sc.nextDouble();
                    System.out.print("Stock: ");
                    int s = sc.nextInt();
                    ps.addProduct(n, pr, s);
                    System.out.println("Product added.");
                    break;
                case 3:
                    System.out.print("Product ID: ");
                    if (ps.removeProduct(sc.nextInt()))
                        System.out.println("Removed.");
                    else System.out.println("Not found.");
                    break;
                case 4:
                    os.listAllOrders().forEach(System.out::println);
                    break;
                case 5:
                    System.out.print("Order ID: ");
                    int oid = sc.nextInt();
                    System.out.print("Status: ");
                    String st = sc.next();
                    os.updateOrderStatus(oid, st);
                    System.out.println("Updated.");
                    break;
            }
        }
    }
}
