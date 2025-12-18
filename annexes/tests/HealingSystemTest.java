package tests;

import entities.HealingMagicStrategy;
import entities.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import capabilities.Healing;

import static org.junit.jupiter.api.Assertions.*;

public class HealingSystemTest {
    private Target target;
    private Healing healingSystem;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        target.setCurrentHealth(40);
        healingSystem = new HealingMagicStrategy(10);
    }

    @Test
    void shouldHealTarget() {
        int initialHealth = target.getCurrentHealth();
        healingSystem.heal(target);

        assertTrue(initialHealth < target.getCurrentHealth());
    }

    @Test
    void shouldNotExceedMaxHealth() {
        healingSystem.heal(target);

        assertTrue(target.getCurrentHealth() <= target.getMaxHealth());
    }

    @Test
    void shouldNotAcceptNegativeValue() {
        healingSystem.setBaseHealing(-20);
        healingSystem.heal(target);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            healingSystem.heal(target);
        });

        assertTrue(exception.getMessage().contains("Heal amount cannot be negative"));
    }
}
