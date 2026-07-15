package com.example.project;
import java.util.List;

public class Product {
    private String id;
    private String productName;
    private Double productPrice;
    private String shortDescription;
    private String longDescription;
    private List<String> images;

    public Product() {}

    public Product(String id, String productName, Double productPrice, String shortDescription, String longDescription, List<String> images) {
        this.id = id;
        this.productName = productName;
        this.productPrice = productPrice;
        this.shortDescription = shortDescription;
        this.longDescription = longDescription;
        this.images = images;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
    }

    public String getLongDescription() {
        return longDescription;
    }

    public void setLongDescription(String longDescription) {
        this.longDescription = longDescription;
    }

    public Double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }

    public List<String> getImages() {
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images;
    }
}
