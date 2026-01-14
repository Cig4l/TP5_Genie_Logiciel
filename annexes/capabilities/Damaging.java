package capabilities;

import entities.Target;

public interface Damaging {
    public void attack(Target target);
    public int getBaseDamages();    // TODO renommer pour surcharge
    public void setBaseDamages(int baseDamages);
}
