package entities;

import capabilities.Enchantable;
import capabilities.EnchantableHealing;

public class BasicHealingStrategy implements EnchantableHealing {
    private int healingPower;

    public BasicHealingStrategy(int healingPower) {
        this.healingPower = healingPower;
    }

    @Override
    public void heal(Target target, Enchantable enchantments) {
        if(enchantments == null) {
            this.heal(target);
        } else {
            this.getHealPower(enchantments);
        }
    }

    @Override
    public void heal(Target target) {
        target.heal(healingPower);
    }

    @Override
    public int getHealPower() {
        return this.healingPower;
    }

    @Override
    public void setHealPower(int healingPower) {
        this.healingPower = healingPower;
    }

    @Override
    public int getHealPower(Enchantable enchantments) {
        if(enchantments == null) {
            return this.healingPower;
        }
        return enchantments.modifyValue(healingPower);
    }
}
