package tests;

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
        Healing healingSystem = new HealingMagicStrategy(10);
        healthPotion = new HealthPotion("Minor Health Potion", healingSystem);
        target = new Target(100);
        target.setCurrentHealth(90);
    }

    @Test
    void shouldHealTarget() {
        healthPotion.heal(target);
        assertEquals(100, target.getCurrentHealth());
    }

    @Test
    void shouldReturnCorrectHealingPower() {
        assertEquals(10, healthPotion.getHealingPower());
    }

    @Test
    void shouldHaveCorrectName() {
        assertEquals("Minor Health Potion", healthPotion.getName());
    }

    @Test
    void shouldHaveStrategy() {
        assertNotNull(healthPotion.getHealingSystem());
    }
}
