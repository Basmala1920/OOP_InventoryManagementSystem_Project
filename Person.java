package InventoryManagementSystem;

public abstract class Person {
    protected String username;
    protected String email;
    protected String password;
    protected String name;
    protected String contactInfo;
    protected boolean isActive;

    public Person() {
    }

    public Person(String username, String email, String password, String name, String contactInfo, boolean isActive) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.name = name;
        this.contactInfo = contactInfo;
        this.isActive = isActive;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    @Override
    public boolean isValidEmail(String email) {
        if (email == null) {
            System.err.println("Error: Email cannot be empty");
            return false;
        }

        if (email.length() < 6 || email.length() > 50) {
            System.err.println("Error: Email must be between 6 and 50 characters");
            return false;
        }

        if (!email.toLowerCase().endsWith("@ctrlg.com")) {
            System.err.println("Error: Email must end with @ctrlg.com");
            return false;
        }
        if (email.indexOf('@') != email.lastIndexOf('@')) {
            return false;
        }
            return true;
    }


    public void setPassward(String password) {
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContactInfo() {
        if (isActive) {
            return "Email: " + email + "\nUsername: " + username + "\nName: " + name + "\nThis person is active: " + isActive;
        } else {
            return "Email: " + email + "\nUsername: " + username + "\nName: " + name + "\nThis person is inactive: " + isActive;
        }
    }

        public String Login (String username, String password){
            if (this.username.equals(username) && this.password.equals(password)) {
                return "Successfully logged in";
            } else {
                return "Failed to log in";
            }
        }

            public String Logout () {
            this.email = null ;
            this.username = null;
            this.password = null;
                    return "Successfully logged out";
                }

}
