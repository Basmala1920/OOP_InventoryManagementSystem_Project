package InventoryManagementSystem;

public class Item extends Product {

    private Product product;
    private int quantity;
    private int itemID;
    private double unitPrice;

    public Item() {
        
    public Item(Product product, int quantity) {

    }

    public static void add(Item item) {
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        }
    }

    public void updateStock(int quantity) {
        this.quantity += quantity;
    }

    public void checkStockLevel(int quantity) {
        if (quantity > 0) {
            System.out.println("Availabile");
        }
        else {
            System.out.println("Not availabile");
        }
    }

    public Product getUnitPrice() {
        return product.getPrice() * 1.1;
    }
}
