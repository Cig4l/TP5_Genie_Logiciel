package entities;

import capabilities.Enchantable;

public class IceEnchantment implements Enchantable{
    double value;
    String prefix;
    Enchantable next;

    public IceEnchantment(double value) {
        if(value < 0) {
            throw new IllegalArgumentException("Value cannot be negative");
        }

        this.value = value;
        this.prefix = "Frozen ";
        this.next = null;
    }

    public IceEnchantment() {
        this.value = 1.5;
        this.prefix = "Frozen ";
        this.next = null;
    }

    @Override
    public int modifyValue(int n) {
        int modifiedValue = (int) (this.value * n);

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

    @Override
    public void setNext(Enchantable next) {
        this.next = next;
    }

    public double getValue() {
        return value;
    }

    public void setValue(float value) {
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
}
