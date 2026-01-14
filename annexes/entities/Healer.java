package entities;

import capabilities.Healing;

public class Healer extends Target {
    private Healing healingSystem;

    public Healer(int maxHealth, Healing healingSystem) {
        super(maxHealth);

        if(healingSystem == null) {
            throw new IllegalArgumentException("Healing system should not be null");
        }

        this.healingSystem = healingSystem;
    }

    public void heal(Target target) {
        this.healingSystem.heal(target);
    }

    public Healing getHealingSystem() {
        return healingSystem;
    }
}
