package entities;

public abstract class Item {
    protected String name;
    
    public Item(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
}