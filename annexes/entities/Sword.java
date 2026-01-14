package entities;

import capabilities.Damaging;

public class Sword extends Item implements Damaging {
    protected Damaging damageSystem;

    public Sword(Damaging damageSystem, String name) {
        super(name);

        if(damageSystem == null) {
            throw new IllegalArgumentException("Damage system should not be null");
        }

        this.damageSystem = damageSystem;
    }

    public void attack(Target target) {
        damageSystem.attack(target);
    }

    // TODO
    @Override
    public int getBaseDamages() {
        return 0;
    }

    @Override
    public void setBaseDamages(int baseDamages) {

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

    public void setDamageSystem(Damaging ds) {
        this.damageSystem = ds;
    }
}
