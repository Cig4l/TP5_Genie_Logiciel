package entities;

import capabilities.*;

public class ElementalistStaff extends Item implements EnchantableDamaging, EnchantableHealing {
    private EnchantableHealing healingStrategy;
    private EnchantableDamaging damageStrategy ;

    public ElementalistStaff(String name, EnchantableHealing healingStrategy, EnchantableDamaging damageStrategy ) {
        super(name);
        this.healingStrategy = healingStrategy;
        this.damageStrategy  = damageStrategy ;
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

    @Override
    public void heal(Target target) {
        this.healingStrategy.heal(target);
    }

    @Override
    public void heal(Target target, Enchantable enchantments) {
        this.healingStrategy.heal(target, enchantments);
    }

    @Override
    public int getHealPower(Enchantable enchantments) {
        return this.healingStrategy.getHealPower(enchantments);
    }

    @Override
    public int getHealPower() {
        return this.healingStrategy.getHealPower();
    }

    @Override
    public void setHealPower(int healingPower) {
        this.healingStrategy.setHealPower(healingPower);
    }

    public Damaging getDamageStrategy  () { return this.damageStrategy ; }

    public Healing getHealingStrategy() {
        return this.healingStrategy;
    }

    public void setHealingStrategy(EnchantableHealing hs) {
        this.healingStrategy = hs;
    }

    public void setDamageStrategy  (EnchantableDamaging ds) {
        this.damageStrategy  = ds;
    }
}
