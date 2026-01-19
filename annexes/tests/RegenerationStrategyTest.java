package tests;

import capabilities.Healing;
import entities.BasicHealingStrategy;
import entities.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegenerationStrategyTest {
    private Target target;
    private Healing healingStrategy;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        target.setCurrentHealth(30);
        healingStrategy = new BasicHealingStrategy(10);
    }

    @Test
    void shouldHealTarget() {
        int initialHealth = target.getCurrentHealth();
        healingStrategy.heal(target);

        assertTrue(initialHealth < target.getCurrentHealth());
    }

    @Test
    void shouldNotExceedMaxHealth() {
        healingStrategy.heal(target);

        assertTrue(target.getCurrentHealth() <= target.getMaxHealth());
    }

    @Test
    void shouldNotAcceptNegativeValue() {
        healingStrategy.setHealPower(-20);

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            healingStrategy.heal(target);
        });

        assertTrue(exception.getMessage().contains("Heal amount cannot be negative"));
    }
}
