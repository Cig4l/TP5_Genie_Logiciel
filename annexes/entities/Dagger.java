package entities;

import capabilities.Damaging;

public class Dagger extends Item {
        Damaging damageSystem;

        public Dagger(Damaging damageSystem, String name) {
            super(name);

            if(damageSystem == null) {
                throw new IllegalArgumentException("Damage system should not be null");
            }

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

        public void setDamageSystem(Damaging ds) {
            this.damageSystem = ds;
        }
}
