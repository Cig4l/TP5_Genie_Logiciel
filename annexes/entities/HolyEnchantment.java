package entities;

import capabilities.Enchantable;

public class HolyEnchantment implements Enchantable {
    int value;
    String prefix;
    Enchantable next;

    public HolyEnchantment(int value) {
        if(value < 0) {
            throw new IllegalArgumentException("Value cannot be negative");
        }

        this.value = value;
        this.prefix = "Holy ";
        this.next = null;
    }

    @Override
    public int modifyValue(int n) {
        if(this.next != null) {
            return this.value + this.next.modifyValue(n);
        }

        return this.value + n;
    }

    @Override
    public String modifyName(String baseName) {
        if(next != null) {
            return this.prefix + this.next.modifyName(baseName);
        }
        return this.prefix + baseName;
    }

    @Override
    public void setNext(Enchantable next) {
        this.next = next;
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

}
