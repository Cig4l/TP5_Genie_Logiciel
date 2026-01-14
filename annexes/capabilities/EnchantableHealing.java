package capabilities;

import entities.Target;

public interface EnchantableHealing extends Healing {
    void heal(Target target, Enchantable enchantments); // Surcharge
    int getHealPower(Enchantable enchantments); // Surcharge
}
