package entities;

import capabilities.Damaging;

public class Sword extends Item {
    Damaging damageSystem;

    public Sword(Damaging damageSystem, String name) {
        super(name);
        this.damageSystem = damageSystem;
    }

    public void attack(Target target) {
        damageSystem.attack(target);
    }

    public int getDamage() {
        return this.damageSystem.getBaseDamages();
    }

    public void setDamage(int baseDamages) {
        this.damageSystem.setBaseDamages(baseDamages);
    }

    public Damaging getDamageSystem() {
        return this.damageSystem;
    }
}
