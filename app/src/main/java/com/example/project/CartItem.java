package com.example.project;

public class CartItem {
    private final Product product;
    private int productQuantity;

    public CartItem(Product product, int productQuantity) {
        this.product = product;
        this.productQuantity = productQuantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity(){
        return productQuantity;
    }

    public void setQuantity(int quantity) {
        this.productQuantity = quantity;
    }

    public double getTotal() {
        return product.getProductPrice() * getQuantity();
    }
}
