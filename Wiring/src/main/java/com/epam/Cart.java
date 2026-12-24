package com.epam;
import java.util.List;

public class Cart {

    private Integer cartId;
    private List<Product> products;

    public Cart() {
    }

    public Cart(Integer cartId,List<Product> products){
        this.cartId=cartId;
        this.products=products;
    }

    // Getters
    public Integer getCartId() {
        return cartId;
    }

    public List<Product> getProducts() {
        return products;
    }

}