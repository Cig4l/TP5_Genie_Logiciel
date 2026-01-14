package tests;

import entities.CriticalDamageStrategy;
import entities.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CriticalDamageStrategyTest {
    private Target target;
    private int baseDamages;
    private CriticalDamageStrategy damageSystem;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        baseDamages = 10;
        damageSystem = new CriticalDamageStrategy(baseDamages, 100);
    }

    @Test
    void shouldInflictCritDmgOnTarget() {
        damageSystem.attack(target);

        assertEquals(target.getCurrentHealth(), target.getMaxHealth() - (baseDamages * 2));
    }

    @Test
    void shouldInflictBasicDmgOnTarget() {
        damageSystem.setAccuracyPercent(0);
        damageSystem.attack(target);

        assertEquals(target.getCurrentHealth(), target.getMaxHealth() - baseDamages);
    }

    @Test
    void shouldReturnBaseDamages() {
        assertEquals(baseDamages, damageSystem.getBaseDamages());
    }

    @Test
    void shouldRejectNegativeDamages() {
        damageSystem.setBaseDamages(-5);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            damageSystem.attack(target);
        });

        assertTrue(exception.getMessage().contains("Damage cannot be negative"));
    }
}
