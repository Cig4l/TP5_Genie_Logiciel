package capabilities;

import entities.Target;

public interface Damaging {
    public void attack(Target target);
    public int getDamage();
    public void setDamage(int baseDamages);
}
