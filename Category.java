package InventoryManagementSystem;

public enum Category {
    SEED (1),
    FERTILIZER (2),
    PESTICIDE (3),
    EQUIPMENT (4),
    ;

    private final int id;

    private Category(int id) {
        this.id = id;
    }
    
    public int getId() {
        return id;
    }
}
