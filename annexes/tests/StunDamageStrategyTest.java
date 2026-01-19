package tests;

import entities.StunDamageStrategy;
import entities.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StunDamageStrategyTest {
    private Target target;
    private int baseDamages;
    private StunDamageStrategy damageStrategy;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        baseDamages = 10;
        damageStrategy = new StunDamageStrategy(baseDamages, 100);
    }

    @Test
    void shouldInflictDamagesToTarget() {
        damageStrategy.attack(target);

        assertEquals(target.getCurrentHealth(), target.getMaxHealth() - (baseDamages / 2));
    }

    @Test
    void shouldStunHitTarget() {
        damageStrategy.attack(target);

        assertTrue(target.isStunned());
        assertEquals((double) baseDamages / 2, target.getStunDuration());
    }

    @Test
    void shouldNotStunMissedTarget() {
        damageStrategy.setStunAccuracyPercent(0);

        assertFalse(target.isStunned());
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

        assertTrue(exception.getMessage().contains("Stun duration cannot be negative"));
    }
}
