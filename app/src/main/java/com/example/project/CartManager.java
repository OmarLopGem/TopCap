package com.example.project;

import java.util.ArrayList;
import java.util.List;

public class CartManager {

    private static final CartManager cartInstance = new CartManager();
    private final List<CartItem> cartList;

    private CartManager() {
        cartList = new ArrayList<>();
    }

    public static CartManager getCartInstance() {
        return cartInstance;
    }

    public void addItemCart(Product product, int productQuantity) {
        for (CartItem item : cartList) {
            if (item.getProduct().getProductName().equals(product.getProductName())) {
                item.setQuantity(item.getQuantity() + productQuantity);
                return;
            }
        }

        cartList.add(new CartItem(product, productQuantity));
    }

    public List<CartItem> getCartList() {
        return cartList;
    }

    public double getCartTotal() {
        double total = 0;
        for (CartItem item : cartList) {
            total += item.getTotal();
        }
        return total;
    }

    public int getTotalProducts() {
        int count = 0;
        for (CartItem item : cartList) {
            count += item.getQuantity();
        }
        return count;
    }


    public void clearCart() {
        cartList.clear();
    }
}
