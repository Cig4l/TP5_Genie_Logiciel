package entities;

import capabilities.Healing;

public class Healer extends Target {
    private Healing healingStrategy;

    public Healer(int maxHealth, Healing healingStrategy) {
        super(maxHealth);

        if(healingStrategy == null) {
            throw new IllegalArgumentException("Healing strategy should not be null");
        }

        this.healingStrategy = healingStrategy;
    }

    public void heal(Target target) {
        this.healingStrategy.heal(target);
    }

    public Healing getHealingStrategy() {
        return healingStrategy;
    }
}
