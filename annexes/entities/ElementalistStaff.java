package entities;

import capabilities.Damaging;
import capabilities.Healing;

public class ElementalistStaff extends Item {
    private Healing healingSystem;
    private Damaging damagingSystem;

    public ElementalistStaff(String name, Healing healingSystem, Damaging damagingSystem) {
        super(name);
        this.healingSystem = healingSystem;
        this.damagingSystem = damagingSystem;
    }

    public void attack(Target target) { this.damagingSystem.attack(target); }

    public void heal(Target target) {
        this.healingSystem.heal(target);
    }

    public Damaging getDamagingSystem() { return this.damagingSystem; }

    public Healing getHealingSystem() {
        return this.healingSystem;
    }

    public void setHealingSystem(Healing hs) {
        this.healingSystem = hs;
    }

    public void setDamagingSystem(Damaging ds) {
        this.damagingSystem = ds;
    }

    public int getHealingPower() {
        return this.healingSystem.getBaseHealing();
    }

    public void setHealingPower(int healingPower) {
        this.healingSystem.setBaseHealing(healingPower);
    }
}
