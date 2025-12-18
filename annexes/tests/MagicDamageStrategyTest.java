package tests;

import capabilities.Damaging;
import entities.MagicDamageStrategy;
import entities.MeleeDamageStrategy;
import entities.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MagicDamageStrategyTest {
    private Target target;
    private int baseDamages;
    private Damaging damageSystem;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        baseDamages = 10;
        damageSystem = new MagicDamageStrategy(baseDamages);
    }

    @Test
    void shouldInflictDamagesToTarget() {
        damageSystem.attack(target);

        assertTrue(target.getCurrentHealth() < target.getMaxHealth());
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
