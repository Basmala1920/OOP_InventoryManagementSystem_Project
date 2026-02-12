package InventoryManagementSystem;

import java.util.function.Supplier;

public class Product {
    private String productName;
    private double price;
    private Supplier supplier;
    private Category category;
    private String productID;

    public Product() {
    }

    public Product(Category category, String productName, double price, Supplier supplier, String productID) {
        this.productName = productName;
        this.price = price;
        this.supplier = supplier;
        this.category = category;
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public String getProductID() {
        return productID;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setProductID(String productID) {
        this.productID = productID;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}

