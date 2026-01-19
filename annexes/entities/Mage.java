package entities;

import capabilities.Damaging;

public class Mage extends Target {
    private Damaging damageStrategy;

    public Mage(int maxHealth, BattleMagicStrategy damageStrategy) {
        super(maxHealth);

        if(damageStrategy == null) {
            throw new IllegalArgumentException("Damage strategy should not be null");
        }

        this.damageStrategy = damageStrategy;
    }

    public void attack(Target target) {
        damageStrategy.attack(target);
    }

    public Damaging getDamageStrategy() {
        return this.damageStrategy;
    }
}
