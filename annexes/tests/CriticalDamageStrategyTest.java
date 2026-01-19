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
    private CriticalDamageStrategy damageStrategy;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        baseDamages = 10;
        damageStrategy = new CriticalDamageStrategy(baseDamages, 100);
    }

    @Test
    void shouldInflictCritDmgOnTarget() {
        damageStrategy.attack(target);

        assertEquals(target.getCurrentHealth(), target.getMaxHealth() - (baseDamages * 2));
    }

    @Test
    void shouldInflictBasicDmgOnTarget() {
        damageStrategy.setAccuracyPercent(0);
        damageStrategy.attack(target);

        assertEquals(target.getCurrentHealth(), target.getMaxHealth() - baseDamages);
    }

    @Test
    void shouldReturnBaseDamages() {
        assertEquals(baseDamages, damageStrategy.getDamage());
    }

    @Test
    void shouldRejectNegativeDamages() {
        damageStrategy.setDamage(-5);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            damageStrategy.attack(target);
        });

        assertTrue(exception.getMessage().contains("Damage cannot be negative"));
    }
}
