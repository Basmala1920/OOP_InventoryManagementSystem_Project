package InventoryManagementSystem;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;


public class Transaction {

    private String transactionID;
    private LocalDateTime dateTime;
    private TransactionType type;
    private int quantity;
    private User user;
    private List<Product> product;
    private TransationStatus status_T;
    private OrderStatus status_O;
    private Item[] items;
    private String paymentMethod; // "CREDIT_CARD", "BANK_TRANSFER", etc.
    private String paymentReference;

    public Transaction() {
    }

    public Transaction(String transactionID, TransactionType type, int quantity, User user) {
        this.transactionID = transactionID;
        this.dateTime = LocalDateTime.now();
        this.status_T = TransationStatus.PENDING;
        this.type = type;
        this.quantity = quantity;
        this.user = user;
        this.product = new ArrayList < Product > ();
    }

    public void addItem(Product product, int quantity) {
        Item.add(new Item(product, quantity));
    }

    public List<Product> getProducts() {                          //for product-level operations
        List<Product> products = new ArrayList<>();
        for (Item item : items) {
            products.add(item.getProduct());
            products.add(item.getUnitPrice());
        }
        return products;
    }

    public List<Item> getOrder() {                                //when quantities matter.
        return new ArrayList<>(List.of(items));
    }

    public void complete() throws InvalidTransactionException {
        if (items.isEmpty()) {
            throw new InvalidTransactionException("Transaction has no items");
        }
        updateInventory();
        this.status_T = TransationStatus.COMPLETED;
    }

    private void updateInventory() {
        for (Item item : items) {
            switch (type) {
                case RECEIVE:
                    Inventory.addStock(item.getProduct(), item.getQuantity());
                    break;
                case CONSUME:
                    Inventory.removeStock(item.getProduct(), item.getQuantity());
                    break;
                case TRANSFER:
                    Inventory.transferStock(item.getProduct(), item.getQuantity());
                    break;
            }
        }
    }

    private static class InvalidTransactionException extends Exception {
        public InvalidTransactionException(String transactionHasNoItems) {
        }
    }

    public boolean processPayment() {
        // ابتأكد ان المعامله متعملتش قبل كده ً
        if (this.status_O != OrderStatus.PENDING) {
            throw new IllegalStateException("A previously processed transaction cannot be processed.");
        }

        try {
            validatePayment();
            boolean paymentResult = false;

            // معالجة الدفع حسب الطريقة
            switch (this.paymentMethod.toUpperCase()) {
                case "CREDIT_CARD":
                    paymentResult = processCreditCard();
                    break;
                case "BANK_TRANSFER":
                    paymentResult = processBankTransfer();
                    break;
                default:
                    throw new IllegalArgumentException("Payment method not supported");
            }

            // تحديث حالة المعاملة
            if (paymentResult) {
                this.status_O = OrderStatus.PAID;
                this.paymentReference = generatePaymentReference();
                sendReceipt();
                return true;
            } else {
                this.status_O = OrderStatus.FAILED;
                return false;
            }

        } catch (Exception e) {
            this.status_O = OrderStatus.FAILED;
            logError("Payment failed: " + e.getMessage());
            return false;
        }
    }



    private void logError(String errorMessage) {
        try (FileWriter fw = new FileWriter("payment_errors.log", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(LocalDateTime.now() + " - " + errorMessage);
        } catch (IOException ioEx) {
            System.err.println("Failed to log error: " + ioEx.getMessage());
        }
    }



    private void validatePayment() {
        // تنفيذ التحقق من صحة الدفع
    }

    private boolean processCreditCard() {
        // تنفيذ الدفع بالبطاقة
        return true;
    }

    private boolean processBankTransfer() {
        // تنفيذ التحويل البنكي
        return true;
    }

    private String generatePaymentReference() {
        return "REF-" + System.currentTimeMillis();
    }

    private void sendReceipt() {
        // إرسال إيصال الدفع
    }
}

