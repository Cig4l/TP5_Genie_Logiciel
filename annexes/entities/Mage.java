package entities;

import capabilities.Damaging;

public class Mage extends Target {
    private Damaging damageSystem;

    public Mage(int maxHealth, BattleMagicStrategy damageSystem) {
        super(maxHealth);

        if(damageSystem == null) {
            throw new IllegalArgumentException("Damage system should not be null");
        }

        this.damageSystem = damageSystem;
    }

    public void attack(Target target) {
        damageSystem.attack(target);
    }

    public Damaging getDamageSystem() {
        return this.damageSystem;
    }
}
