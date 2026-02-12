package InventoryManagementSystem;

public class Inventory {
    
















    
    public Product findProductById(String productId) {
        for (Product product : productsList) {
            if (product.getProductID().equalsIgnoreCase(productId)) {
                return product;
            }
        }
        throw new IllegalArgumentException("Product with ID " + productId + " not found");
    }
}
