package entities;

import capabilities.Damaging;
import capabilities.Enchantable;
import capabilities.EnchantableDamaging;

public class Dagger extends Item implements EnchantableDamaging {
        EnchantableDamaging damageStrategy;

        public Dagger(EnchantableDamaging damageStrategy, String name) {
            super(name);

            if(damageStrategy == null) {
                throw new IllegalArgumentException("Damage strategy should not be null");
            }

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

        public void setDamageStrategy(EnchantableDamaging ds) {
            this.damageStrategy = ds;
        }
}
