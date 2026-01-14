package entities;

import capabilities.Healing;

public class BasicHealingStrategy implements Healing {
    private int healingPower;

    public BasicHealingStrategy(int healingPower) {
        this.healingPower = healingPower;
    }

    @Override
    public void heal(Target target) {
        target.heal(healingPower);
    }

    @Override
    public int getBaseHealing() {
        return this.healingPower;
    }

    @Override
    public void setBaseHealing(int baseHealing) {
        this.healingPower = baseHealing;
    }
}
