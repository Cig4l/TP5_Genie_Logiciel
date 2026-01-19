package entities;

import capabilities.Damaging;
import capabilities.Enchantable;
import capabilities.EnchantableDamaging;

public class PoisonPotion extends Item implements EnchantableDamaging {
    private EnchantableDamaging damageStrategy;

    public PoisonPotion(String name, EnchantableDamaging damageStrategy) {
        super(name);
        this.damageStrategy = damageStrategy;
    }

    @Override
    public void attack(Target target) {
        damageStrategy.attack(target, this.getEnchantments());
    }

    @Override
    public void attack(Target target, Enchantable enchantments) {
        this.damageStrategy.attack(target, enchantments);
    }

    @Override
    public int getDamage(Enchantable enchantments) {
        return this.damageStrategy.getDamage(enchantments);
    }

    @Override
    public int getDamage() {
        return this.damageStrategy.getDamage();
    }

    @Override
    public void setDamage(int baseDamages) {
        this.damageStrategy.setDamage(baseDamages);
    }

    public EnchantableDamaging getDamageStrategy() {
        return this.damageStrategy;
    }
}