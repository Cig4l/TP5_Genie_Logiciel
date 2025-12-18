package entities;

import capabilities.Damaging;

public class BattleMagicStrategy implements Damaging {
    private int baseDamages;

    public BattleMagicStrategy(int baseDamages) {
        this.baseDamages = baseDamages;
    }

    @Override
    public void attack(Target target) {
        target.takeDamage(baseDamages);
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
