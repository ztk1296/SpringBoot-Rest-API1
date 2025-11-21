package com.example.SpringBoot_Rest_API1.model;

import java.util.List;

public class OrderRequest {
    private Customer customer;

    private String orderId;
    private String orderDate;

    private double discounts;
    private double subtotal;
    private double shipping;
    private double tax;
    private double total;

    private List<OrderItem> orderItems;

    // Getters and Setters
}
