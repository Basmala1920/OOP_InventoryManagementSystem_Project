package InventoryManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class Supplier extends Person{
    private String address;
    private String supplierId;
    private List<String> suppliedProduct;
    private List<Supplier> suppliers;          //عايزه احطه ع اساس اني اعمل اراي ليست من كل التفاصيل بتاعت السابلايارز
    private Object UserRole;

    public Supplier(){}

    public   Supplier (String address ,String supplierId ,String email ,String password, String name, String contactInfo ,String userName , boolean isActive){
        super(name,userName,password,email,contactInfo,isActive);
        this .address= address;
        this.supplierId = supplierId;
        this.suppliedProduct=new ArrayList<String>();

    }

    public void addSuppliedProduct(String product){
        suppliedProduct.add(product);
    }

    public static void setContactInfo(String supplierContactInfo) {
    }

    public static void setSupplierName(String supplierName) {
    }

    public static void setSupplierID(String supplierID) {
    }

    public static String getSupplierName() {
    }

    public boolean removeSuppliedProduct(Product product){
        return suppliedProduct.remove(product);
    }

    public  String getSupplierDetails(){
        StringBuilder details = new StringBuilder();
        details.append("Name: ").append(name);
        details .append("\n Username: ").append(username);
        details  .append("\n Contact Info: ").append(contactInfo);

        details.append("\n Email: ").append(email);
        details.append("\n Address: ").append(address);
        details  .append("\n Active: ").append(isActive);
        details .append("\n Supplied Products: ");

        if (suppliedProduct.isEmpty()) {
            details.append("None");
        } else {
            for(  String p : suppliedProduct ){
                details.append("\n ").append(p.toString());
            }
        }

        return details.toString()+
                ("name "+ name +" email" + email+"address"+address+"IsActive"+isActive + "Password"+passwaord+"ContactInfo"+contactInfo+"UserName"+userName );
    }

    public String getSupplierId() {
        this.supplierId = UserRole.Supplier.getCode();
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }







    //    public void updateSupplierDetails (String newInfo){
//        this.name = newInfo.name;
//        this.contactInfo = newInfo.contactInfo;
//        this.email = newInfo.email;
//        this.address = newInfo.address;
//        this.isActive = newInfo.isActive;
//        this.password = newInfo.password;
//
//        // username غالباً ما يتغيرش، لكن لو حابة تغيريه ضيفي السطر ده:
//
//        // this.username = newInfo.username;
//
//    }




    public void updateSupplierDetails(Supplier newInfo) {
        if(newInfo == null) {
            throw new IllegalArgumentException("New supplier information cannot be empty.");
        }

        if(newInfo.getName() != null) {
            this.name = newInfo.getName();
        }

        if(newInfo.getContactInfo() != null) {
            this.contactInfo = newInfo.getContactInfo();
        }

        if(newInfo.getEmail() != null && isValidEmail(newInfo.getEmail())) {
            this.email = newInfo.getEmail();
        }

        if(newInfo.getAddress() != null) {
            this.address = newInfo.getAddress();
        }

        this.isActive = newInfo.isActive();

    }

    @Override
    public static boolean isValidEmail(String email) {
        if(email == null) {
            System.err.println("Error: Email cannot be empty");
            return false;
        }

        if(email.length() < 6 || email.length() > 50) {
            System.err.println("Error: Email must be between 6 and 50 characters");
            return false;
        }

        if(!email.toLowerCase().endsWith("@ctrlg.com")) {
            System.err.println("Error: Email must end with @ctrlg.com");
            return false;
        }

        if(!email.toLowerCase().startsWith("supp ")) {
            System.err.println("Error: Email must start with supp");
            return false;
        }

        return true;
    }



    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

}




