package tests;

import capabilities.EnchantableHealing;
import capabilities.Healing;
import entities.BasicHealingStrategy;
import entities.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BasicHealingStrategyTest {
    private Target target;

    private EnchantableHealing healingStrategy;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        target.setCurrentHealth(40);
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

    public EnchantableHealing getHealingStrategy() {
        return healingStrategy;
    }

    public void setHealingStrategy(EnchantableHealing healingStrategy) {
        this.healingStrategy = healingStrategy;
    }
}
