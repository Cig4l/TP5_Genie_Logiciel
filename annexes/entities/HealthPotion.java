package entities;

import capabilities.Healing;

public class HealthPotion extends Item {
    private Healing healingSystem;

    public HealthPotion(String name, Healing healingSystem) {
        super(name);
        this.healingSystem = healingSystem;
    }

    public void heal(Target target) {
        this.healingSystem.heal(target);
    }

    public Healing getHealingSystem() {
        return healingSystem;
    }

    public int getHealingPower() {
        return this.healingSystem.getBaseHealing();
    }

    public void setHealingPower(int healingPower) {
        this.healingSystem.setBaseHealing(healingPower);
    }
}
