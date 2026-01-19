package tests;

import capabilities.EnchantableDamaging;
import capabilities.EnchantableHealing;
import entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import capabilities.Healing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class HealthPotionTest {
    private HealthPotion healthPotion;
    private Target target;

    @BeforeEach
    void setUp() {
        EnchantableHealing healingStrategy = new HealingMagicStrategy(10);
        healthPotion = new HealthPotion("Minor Health Potion", healingStrategy);
        target = new Target(100);
        target.setCurrentHealth(90);
    }

    @Test
    void shouldHealTarget() {
        healthPotion.heal(target);
        assertEquals(100, target.getCurrentHealth());
    }

    @Test
    void shouldReturnCorrectHealPower() {
        assertEquals(10, healthPotion.getHealPower());
    }

    @Test
    void shouldHaveCorrectName() {
        assertEquals("Minor Health Potion", healthPotion.getName());
    }

    @Test
    void shouldHaveStrategy() {
        assertNotNull(healthPotion.getHealingStrategy());
    }
}
