package com.example.project;

import org.junit.After;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;

public class CartManagerTest {

    @After
    public void tearDown() {
        CartManager.getCartInstance().clearCart();
    }

    @Test
    public void addItemCart_mergesProductsWithSameName() {
        Product product = new Product("1", "Cap", 10.0, "Short", "Long", new ArrayList<>());

        CartManager.getCartInstance().addItemCart(product, 1);
        CartManager.getCartInstance().addItemCart(product, 2);

        assertEquals(1, CartManager.getCartInstance().getCartList().size());
        assertEquals(3, CartManager.getCartInstance().getTotalProducts());
        assertEquals(30.0, CartManager.getCartInstance().getCartTotal(), 0.001);
    }

    @Test
    public void clearCart_removesAllItems() {
        Product product = new Product("1", "Cap", 10.0, "Short", "Long", new ArrayList<>());
        CartManager.getCartInstance().addItemCart(product, 2);

        CartManager.getCartInstance().clearCart();

        assertEquals(0, CartManager.getCartInstance().getCartList().size());
        assertEquals(0, CartManager.getCartInstance().getTotalProducts());
        assertEquals(0.0, CartManager.getCartInstance().getCartTotal(), 0.001);
    }
}
