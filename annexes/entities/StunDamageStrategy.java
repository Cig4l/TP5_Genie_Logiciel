package entities;

import capabilities.Damaging;
import capabilities.Enchantable;
import capabilities.EnchantableDamaging;

public class StunDamageStrategy implements EnchantableDamaging {
    private int baseDamages;
    private int stunAccuracyPercent;

    public StunDamageStrategy(int baseDamages, int stunAccuracyPercent) {
        this.baseDamages = baseDamages;
        this.stunAccuracyPercent = stunAccuracyPercent;
    }

    @Override
    public void attack(Target target) {
        int random = (int) (Math.random() * 100) + 1;
        int damages = this.baseDamages /2;

        if(random <= this.stunAccuracyPercent) {
            target.applyStun((double) damages);
        }
        target.takeDamage(damages);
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

    public int getStunAccuracyPercent() {
        return stunAccuracyPercent;
    }

    public void setStunAccuracyPercent(int stunAccuracyPercent) {
        this.stunAccuracyPercent = stunAccuracyPercent;
    }
}
