package entities;

import capabilities.Damaging;

public class CriticalDamageStrategy implements Damaging {
    private int baseDamages;
    private int accuracyPercent;

    public CriticalDamageStrategy(int baseDamages, int accuracyPercent) {
        this.baseDamages = baseDamages;
        this.accuracyPercent = accuracyPercent;
    }

    @Override
    public void attack(Target target) {
        int random = (int) (Math.random() * 100) + 1;

        if(random > 100 - accuracyPercent) {
            target.takeDamage(baseDamages * 2);
        } else {
            target.takeDamage(baseDamages);
        }
    }

    @Override
    public int getBaseDamages() {
        return this.baseDamages;
    }

    @Override
    public void setBaseDamages(int baseDamages) {
        this.baseDamages = baseDamages;
    }

    public int getAccuracyPercent() {
        return accuracyPercent;
    }

    public void setAccuracyPercent(int accuracyPercent) {
        this.accuracyPercent = accuracyPercent;
    }
}
