package InventoryManagementSystem;

public enum TransactionType {

    CONSUME,      // Permanent use
    RECEIVE,      // Adding new stock from supplier
    TRANSFER,     // Moving items between locations
    OTHER;
}