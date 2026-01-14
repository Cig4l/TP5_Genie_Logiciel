package capabilities;

import entities.Target;

public interface EnchantableDamaging extends Damaging {
    void attack(Target target, Enchantable enchantments); // Surcharge
    int getDamage(Enchantable enchantments); // Surcharge
}
