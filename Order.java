package InventoryManagementSystem;

import java.util.ArrayList;
import java.util.Date;

    public class Order {
        private String orderID;
        private Date date;
        private ArrayList<Item> items;
        private OrderStatus status;
        private Date deliveryDate;
        private User user;

        public Order() {
        }
        
        public Order(String orderID, Date date, User user) {
            this.orderID = orderID;
            this.date = date;
            this.user = user;
            this.items = new ArrayList<>();
            this.status = OrderStatus.PENDING;
        }

        public void addItem(Product product, int quantity) {
            items.add(new Item(product, quantity));
        }

        public void addItem(Item item) {
            if (item != null) {
                items.add(item);
            }
        }

        public boolean removeItem(Item item) {
            return items.remove(item);
        }

        public double getTotalCost() {
            return calculateTotalCost();
        }

        public double calculateTotalCost() {
            double total = 0.0;
            for (Item item : items) {
                total += item.getUnitPrice() * item.getQuantity();
            }
            return total;
        }

        public String getOrderID() {
            return orderID;
        }

        public void setOrderID(String orderID) {
            this.orderID = orderID;
        }

        public Date getDate() {
            return date;
        }

        public void setDate(Date date) {
            this.date = date;
        }

        public ArrayList<Item> getItems() {
            return items;
        }

        public void setItems(ArrayList<Item> items) {
            this.items = items;
        }

        public OrderStatus getStatus() {
            return status;
        }

        public void setStatus(OrderStatus status) {
            this.status = status;
        }

        public Date getDeliveryDate() {
            return deliveryDate;
        }

        public void setDeliveryDate(Date deliveryDate) {
            this.deliveryDate = deliveryDate;
        }

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }
    }
