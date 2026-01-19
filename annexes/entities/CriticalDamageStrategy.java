package entities;

import capabilities.Damaging;
import capabilities.Enchantable;
import capabilities.EnchantableDamaging;

public class CriticalDamageStrategy implements EnchantableDamaging {
    private int baseDamages;
    private int accuracyPercent;

    public CriticalDamageStrategy(int baseDamages, int accuracyPercent) {
        this.baseDamages = baseDamages;
        this.accuracyPercent = accuracyPercent;
    }

    @Override
    public void attack(Target target) {
        int random = (int) (Math.random() * 100) + 1;

        if(random > 100 - accuracyPercent) {
            target.takeDamage(baseDamages * 2);
        } else {
            target.takeDamage(baseDamages);
        }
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

    public int getAccuracyPercent() {
        return accuracyPercent;
    }

    public void setAccuracyPercent(int accuracyPercent) {
        this.accuracyPercent = accuracyPercent;
    }
}
