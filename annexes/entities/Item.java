package entities;

import capabilities.Enchantable;

public abstract class Item {
    protected String name;
    protected Enchantable enchantmentChain;
    
    public Item(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        this.name = name;
        this.enchantmentChain = null;
    }
    
    public String getName() {
        return name;
    }

    public Enchantable getEnchantments() {
        return this.enchantmentChain;
    }

    public void setEnchantments(Enchantable first) {
        this.enchantmentChain = first;
    }
}