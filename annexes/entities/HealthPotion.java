package entities;

import capabilities.Enchantable;
import capabilities.EnchantableHealing;
import capabilities.Healing;

public class HealthPotion extends Item implements EnchantableHealing {
    private EnchantableHealing healingStrategy;

    public HealthPotion(String name, EnchantableHealing healingStrategy) {
        super(name);
        this.healingStrategy = healingStrategy;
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

    public EnchantableHealing getHealingStrategy() {
        return healingStrategy;
    }

    public void setHealingStrategy(EnchantableHealing healingStrategy) {
        this.healingStrategy = healingStrategy;
    }
}
