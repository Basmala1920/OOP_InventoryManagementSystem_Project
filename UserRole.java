package InventoryManagementSystem;

public enum UserRole {
    Supplier("SUPP"),
    MANAGER("MGR"),
    CUSTOMER("CUST"),
    GUEST("GST");

    private final String code;

    private UserRole(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static UserRole fromCode(String code) {
        for (UserRole role : values()) {
            if (role.code.startsWith(code)) {
                return role;
            }
        }
        throw new IllegalArgumentException("Unknown role code: " + code);
    }
}

