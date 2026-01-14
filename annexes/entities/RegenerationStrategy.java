package entities;

import capabilities.Healing;

public class RegenerationStrategy implements Healing {
    private int healingPower;

    public RegenerationStrategy(int healingPower) {
        this.healingPower = healingPower;
    }

    @Override
    public void heal(Target target) {
        for(int i=0; i<healingPower; i++) {     // Progressive healing
            target.heal(2);
        }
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
