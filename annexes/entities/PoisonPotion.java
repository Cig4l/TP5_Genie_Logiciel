package entities;

import capabilities.Damaging;

public class PoisonPotion extends Item {
    private Damaging damageSystem;

    public PoisonPotion(String name, Damaging damageSystem) {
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