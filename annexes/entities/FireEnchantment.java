package entities;

import capabilities.Enchantable;

public class FireEnchantment implements Enchantable {
    int value;
    String prefix;
    Enchantable next;

    public FireEnchantment(int value) {
        if(value < 0) {
            throw new IllegalArgumentException("Value cannot be negative");
        }

        this.value = value;
        this.prefix = "Flaming ";
        this.next = null;
    }

    @Override
    public int modifyValue(int n) {
        int modifiedValue = n + this.value;

        if (this.next != null) {
            return this.next.modifyValue(modifiedValue);
        }

        return modifiedValue;
    }

    @Override
    public String modifyName(String baseName) {
        String modifiedName = this.prefix + baseName;

        if(next != null) {
            return this.next.modifyName(modifiedName);
        }
        return modifiedName;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getPrefix() {
        return prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public Enchantable getNext() {
        return next;
    }

    @Override
    public void setNext(Enchantable next) {
        this.next = next;
    }
}
