package capabilities;

import entities.Target;

public interface Healing {
    public void heal(Target target);
    public int getHealPower();
    public void setHealPower(int healingPower);
}
