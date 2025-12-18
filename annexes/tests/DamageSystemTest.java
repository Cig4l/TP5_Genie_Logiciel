package tests;

import entities.BattleMagicStrategy;
import entities.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import capabilities.Damaging;

import static org.junit.jupiter.api.Assertions.*;

class DamageSystemTest {
    private Target target;
    private int baseDamages;
    private Damaging damageSystem;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        baseDamages = 10;
        damageSystem = new BattleMagicStrategy(baseDamages);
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