package entities;

import capabilities.*;

public class DruidStaff extends Item implements EnchantableDamaging, EnchantableHealing {
    private EnchantableHealing healingStrategy;
    private EnchantableDamaging damageStrategy;

    public DruidStaff(String name, EnchantableHealing healingStrategy, EnchantableDamaging damageStrategy) {
        super(name);

        if(damageStrategy == null) {
            throw new IllegalArgumentException("Damage strategy should not be null");
        }
        if(healingStrategy == null) {
            throw new IllegalArgumentException("Healing strategy should not be null");
        }

        this.healingStrategy = healingStrategy;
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

    @Override
    public void heal(Target target, Enchantable enchantments) {
        this.healingStrategy.heal(target, enchantments);
    }

    @Override
    public void heal(Target target) {
        this.healingStrategy.heal(target);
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

    public EnchantableHealing getHealingStrategy() {
        return healingStrategy;
    }

    public EnchantableDamaging getDamageStrategy() {
        return this.damageStrategy;
    }

    public void setDamageStrategy(EnchantableDamaging ds) {
        this.damageStrategy = ds;
    }

    public void setHealingStrategy(EnchantableHealing hs) {
        this.healingStrategy = hs;
    }
}
