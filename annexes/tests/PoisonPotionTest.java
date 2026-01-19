package tests;

import capabilities.EnchantableDamaging;
import entities.BattleMagicStrategy;
import entities.MeleeDamageStrategy;
import entities.PoisonPotion;
import entities.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import capabilities.Damaging;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PoisonPotionTest {
    private PoisonPotion poisonPotion;
    private Target enemy;

    @BeforeEach
    void setUp() {
        EnchantableDamaging damageStrategy = new MeleeDamageStrategy(50);
        poisonPotion = new PoisonPotion("Nightshade Potion", damageStrategy);
        enemy = new Target(100);
    }

    @Test
    void shouldAttackTarget() {
        poisonPotion.attack(enemy);
        assertEquals(50, enemy.getCurrentHealth());
    }

    @Test
    void shouldReturnCorrectDamage() {
        assertEquals(50, poisonPotion.getDamage());
    }

    @Test
    void shouldHaveCorrectName() {
        assertEquals("Nightshade Potion", poisonPotion.getName());
    }

    @Test
    void shouldHaveStrategy() {
        assertNotNull(poisonPotion.getDamageStrategy());
    }
}
