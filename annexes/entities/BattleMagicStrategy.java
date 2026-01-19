package entities;

import capabilities.Damaging;
import capabilities.Enchantable;
import capabilities.EnchantableDamaging;

public class BattleMagicStrategy implements EnchantableDamaging {
    private int baseDamages;

    public BattleMagicStrategy(int baseDamages) {
        this.baseDamages = baseDamages;
    }

    @Override
    public void attack(Target target, Enchantable enchantments) {
        if(enchantments == null) {
            this.attack(target);
        } else {
            target.takeDamage(getDamage(enchantments));
        }
    }

    @Override
    public void attack(Target target) {
        target.takeDamage(baseDamages);
    }

    @Override
    public int getDamage(Enchantable enchantments) {
        if(enchantments == null) {
            return this.getDamage();
        }

        return enchantments.modifyValue(baseDamages);
    }

    @Override
    public int getDamage() {
        return this.baseDamages;
    }

    @Override
    public void setDamage(int baseDamages) {
        this.baseDamages = baseDamages;
    }
}
