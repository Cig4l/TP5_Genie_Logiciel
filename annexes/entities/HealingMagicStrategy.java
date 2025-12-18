package entities;

import capabilities.Healing;

public class HealingMagicStrategy implements Healing {
    private int healingPower;

    public HealingMagicStrategy(int healingPower) {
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
