package entities;

import capabilities.Enchantable;
import capabilities.EnchantableDamaging;

public class MeleeDamageStrategy implements EnchantableDamaging {
    private int baseDamages;

    public MeleeDamageStrategy(int baseDamages) {
        this.baseDamages = baseDamages;
    }

    @Override
    public void attack(Target target, Enchantable enchantments) {
        if(enchantments == null) {
            this.attack(target);
        }
        target.takeDamage(getDamage(enchantments));
    }

    @Override
    public void attack(Target target) {
        target.takeDamage(baseDamages);
    }

    @Override
    public int getDamage(Enchantable enchantments) {
        if(enchantments == null) {
            return this.getBaseDamages();
        }

        return enchantments.modifyValue(baseDamages);
    }



    @Override
    public int getBaseDamages() {
        return this.baseDamages;
    }

    @Override
    public void setBaseDamages(int baseDamages) {
        this.baseDamages = baseDamages;
    }
}
