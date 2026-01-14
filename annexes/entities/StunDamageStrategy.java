package entities;

import capabilities.Damaging;

public class StunDamageStrategy implements Damaging {
    private int baseDamages;
    private int stunAccuracyPercent;

    public StunDamageStrategy(int baseDamages, int stunAccuracyPercent) {
        this.baseDamages = baseDamages;
        this.stunAccuracyPercent = stunAccuracyPercent;
    }

    @Override
    public void attack(Target target) {
        int random = (int) (Math.random() * 100) + 1;

        if(random > 50) {
            target.applyStun((double) baseDamages / 2);
        }
        target.takeDamage(baseDamages / 2);
    }

    @Override
    public int getBaseDamages() {
        return this.baseDamages;
    }

    @Override
    public void setBaseDamages(int baseDamages) {
        this.baseDamages = baseDamages;
    }

    public int getStunAccuracyPercent() {
        return stunAccuracyPercent;
    }

    public void setStunAccuracyPercent(int stunAccuracyPercent) {
        this.stunAccuracyPercent = stunAccuracyPercent;
    }
}
