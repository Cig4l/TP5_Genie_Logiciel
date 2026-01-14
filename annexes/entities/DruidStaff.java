package entities;

import capabilities.Damaging;
import capabilities.Healing;

public class DruidStaff extends Item {
    private Healing healingSystem;
    private Damaging damageSystem;

    public DruidStaff(String name, Healing healingSystem, Damaging damageSystem) {
        super(name);

        if(damageSystem == null) {
            throw new IllegalArgumentException("Damage system should not be null");
        }
        if(healingSystem == null) {
            throw new IllegalArgumentException("Healing system should not be null");
        }

        this.healingSystem = healingSystem;
        this.damageSystem = damageSystem;
    }

    public void attack(Target target) {
        damageSystem.attack(target);
    }

    public void heal(Target target) {
        this.healingSystem.heal(target);
    }

    public int getDamage() {
        return this.damageSystem.getBaseDamages();
    }

    public void setDamage(int baseDamages) {
        this.damageSystem.setBaseDamages(baseDamages);
    }

    public int getHealingPower() {
        return this.healingSystem.getBaseHealing();
    }

    public void setHealingPower(int healingPower) {
        this.healingSystem.setBaseHealing(healingPower);
    }

    public Healing getHealingSystem() {
        return healingSystem;
    }

    public Damaging getDamageSystem() {
        return this.damageSystem;
    }

    public void setDamageSystem(Damaging ds) {
        this.damageSystem = ds;
    }

    public void setHealingSystem(Healing hs) {
        this.healingSystem = hs;
    }
}
