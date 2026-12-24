package com.epam;

public class Order {

    private Integer orderId;
    private String customerName;
    private Cart cart;

    public Order(Integer orderId, String customerName, Cart cart) {
        this.orderId=orderId;
        this.customerName=customerName;
        this.cart=cart;
    }

    public Order(){}

    // Getters
    public Integer getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Cart getCart() {
        return cart;
    }

}