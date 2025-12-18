package entities;

import capabilities.Damaging;

public class MeleeDamageStrategy implements Damaging {
    private int baseDamages;

    public MeleeDamageStrategy(int baseDamages) {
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
