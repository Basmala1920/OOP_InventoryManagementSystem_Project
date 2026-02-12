package InventoryManagementSystem;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Product product = new Product();
        Item item = new Item();
        Order order = new Order();
        Transaction transaction = new Transaction();

        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\nAre you:");
            System.out.println("1. Admin Manager");
            System.out.println("2. Inventory Staff");
            System.out.println("3. Client");
            System.out.println("4. Supplier");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");
            int Ur_choice = sc.nextInt();
            switch (Ur_choice) {
                case 1:
                    System.out.println("\nAdmin Manager Functions:");
                    System.out.println("1. View Products");
                    System.out.println("2. Add Product");
                    System.out.println("3. Update Product");
                    System.out.println("4. Delete Product");
                    System.out.println("5. Exit");
                    System.out.println("Enter your choice: ");
                    int adminChoice = sc.nextInt();
                    switch (adminChoice) {
                        case 1:
                            System.out.println("Choose which one is your target: Produts , Suppliers , Staff , Clients ?");
                            String choice = sc.next();
                            if (choice.equals("Products")) {
                                System.out.println("Available products: " + product.getProductName() + "& it's price: " + product.getPrice());  //(+ Transaction.getProducts)
                                System.out.println("Enter the product ID you want to update: ");
                                String productID = sc.next();
                                product.setProductID(productID);
                                System.out.println("Enter the new product name: ");
                                String productName = sc.next();
                                product.setProductName(productName);
                                System.out.println("Enter the new product price: ");
                                double productPrice = sc.nextDouble();
                                product.setPrice(productPrice);
                                System.out.println("Product updated successfully");
                                System.out.println("Enter the new product quantity: ");
                                int productQuantity = sc.nextInt();
                                product.setQuantity(productQuantity);
                                System.out.println("Product quantity updated successfully");
                            }
                            else if (choice.equals("Suppliers")) {
                                System.out.println("Available suppliers: " + Supplier.getSupplierName() + "& it's address: " + Supplier.getAddress()); //(Supplier.getSupplierDetails)
                                System.out.println("Enter the supplier ID you want to update: ");
                                String supplierID = sc.next();
                                Supplier.setSupplierID(supplierID);
                                System.out.println("Enter the new supplier name: ");
                                String supplierName = sc.next();
                                Supplier.setSupplierName(supplierName);
                                System.out.println("Supplier updated successfully");
                                System.out.println("Enter the new supplier address: ");
                                String supplierAddress = sc.next();
                                Supplier.setAddress(supplierAddress);
                                System.out.println("Supplier address updated successfully");
                                System.out.println("Enter the new supplier email: ");
                                String supplierEmail = sc.next();
                                System.out.println(Supplier.isValidEmail(supplierEmail));

                                //supplierEmail.setEmail();    ازاي اعمل set للايميل عشان يفضل عندي ؟ + ولا مش لازم ؟

                                System.out.println("Supplier email updated successfully");
                                System.out.println("Enter the new supplier contact info: ");
                                String supplierContactInfo = sc.next();
                                Supplier.setContactInfo(supplierContactInfo);
                                System.out.println("Supplier contact info updated successfully");
                                System.out.println("Enter the new supplied product: ");
                                String suppliedProduct = sc.next();
                                Supplier.addSuppliedProduct(suppliedProduct);
                                System.out.println("Supplier supplied product updated successfully");
                                System.out.println("If this is the last supplier, enter 1, otherwise enter 0: ");
                                 

//                                int lastSupplier = sc.nextInt();
//                                if (lastSupplier == 1) {
//                                    System.out.println("Supplier added successfully");
//
//                                } else if (lastSupplier == 0) {
//                                    System.out.println("Supplier added successfully");
//                                }
                            }
                            else if (choice.equals("Staff")) {




                            }

                            break;

                        case 2:
                            System.out.println("\nInventory Staff Functions:");
                            System.out.println("1. View Products");


                            break;
                    }

                case 3:
                    System.out.println("\nClient Functions:");
                    System.out.println("1. View Products");
                    System.out.println("2. Make Purchase");
                    System.out.print("Enter client choice: ");
                    int clientChoice = sc.nextInt();
                    if (clientChoice == 1) {
                        System.out.println("Available products: " + product.getProductName() + "& it's price: " + product.getPrice());  //(+ Transaction.getProducts)
                    } else {
                        System.out.println("Enter the quantity of the product you want to purchase: ");
                        int quantity = sc.nextInt();
                        order.addItem(item, quantity);
                        System.out.println("Order created successfully");
                        transaction.addItem(item, quantity);
                        System.out.println("Transaction");
                        transaction.complete();
                        System.out.println("Transaction completed successfully");
                        break;
//                        case 4:
//                            System.out.println("\nSupplier Functions:");
//
//
//                    }
//
//
//
//
//
////                        try {
////                            quantity = sc.nextInt();
////                        } catch (InputMismatchException e) {
////                            System.out.println("Please enter a valid number!");
////                            sc.next(); // مسح المدخل غير الصحيح
////                            continue;
////                        }
//            }
//            throw new IllegalArgumentException("Product with ID " + product.getProductID() + " not found");
//        }
//
//        break;
//
//        case 4:
//        break;
//
//        case 5:
//        running = false;
//
                    }
            }
        }
    }
    }