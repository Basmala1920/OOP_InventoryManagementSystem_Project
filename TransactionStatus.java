package InventoryManagementSystem;

public enum TransactionStatus {
    
    DRAFT,       // Not yet submitted (still editable)
    PENDING,     // Submitted but awaiting approval
    APPROVED,    // Approved and ready to execute
    COMPLETED,   // Successfully processed (stock updated)
    REJECTED;    // Cancelled by approver (no stock impact)
}
