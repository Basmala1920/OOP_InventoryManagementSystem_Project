package InventoryManagementSystem;

public class User extends Person {

    private String userId;
    private UserRole role;


    public User() {
    }

    public User(String email, String password, String name, String contactInfo, String username, boolean isActive, String userId) {
        super(name, username, password, email, contactInfo, isActive);
        this.userId = userId;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    @Override
    public boolean isValidEmail(String email) {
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
        if(!email.toLowerCase().startsWith("user ")){
            System.err.println("Error: Email must start with user");
            return false;
        }
        if(email.indexOf('@') != email.lastIndexOf('@')) {
            return false;
        }
            return true;
    }


    public User(String email) {
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email!");
        }
        this.email = email;
        this.userId = getUserId();
    }


    public String getUserId() {
        this.userId = UserRole.CUSTOMER.getCode();
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    }
