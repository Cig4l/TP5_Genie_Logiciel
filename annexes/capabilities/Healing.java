package capabilities;

import entities.Target;

public interface Healing {
    public void heal(Target target);
    public int getBaseHealing();
    public void setBaseHealing(int baseHealing);
}
