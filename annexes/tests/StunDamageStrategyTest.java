package tests;

import capabilities.Damaging;
import entities.StunDamageStrategy;
import entities.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StunDamageStrategyTest {
    private Target target;
    private int baseDamages;
    private StunDamageStrategy damageSystem;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        baseDamages = 10;
        damageSystem = new StunDamageStrategy(baseDamages, 100);
    }

    @Test
    void shouldInflictDamagesToTarget() {
        damageSystem.attack(target);

        assertEquals(target.getCurrentHealth(), target.getMaxHealth() - (baseDamages / 2));
    }

    @Test
    void shouldStunHitTarget() {
        damageSystem.attack(target);

        assertTrue(target.isStunned());
        assertEquals((double) baseDamages / 2, target.getStunDuration());
    }

    @Test
    void shouldNotStunMissedTarget() {
        damageSystem.setStunAccuracyPercent(0);

        assertFalse(target.isStunned());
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
