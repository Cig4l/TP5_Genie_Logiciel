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
    private Damaging damageStrategy;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        baseDamages = 10;
        damageStrategy = new MagicDamageStrategy(baseDamages);
    }

    @Test
    void shouldInflictDamagesToTarget() {
        damageStrategy.attack(target);

        assertTrue(target.getCurrentHealth() < target.getMaxHealth());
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
