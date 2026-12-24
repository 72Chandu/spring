package com.epam;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext container = new FileSystemXmlApplicationContext("C:\\Users\\chandrashekharM\\Desktop\\SPRING\\Wiring\\src\\Beans.xml");

        Object order1 = container.getBean("order");
        Order order=(Order) order1;

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());

        Cart cart = order.getCart();

        System.out.println("Cart ID: " + cart.getCartId());

        for (Product product : cart.getProducts()) {
            System.out.println("Product ID: " + product.getProductId());
            System.out.println("Product Name: " + product.getProductName());
        }
    }
}
