package tests;

import entities.BattleMagicStrategy;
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
        Damaging damageSystem = new BattleMagicStrategy(50);
        poisonPotion = new PoisonPotion("Nightshade Potion", damageSystem);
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
        assertNotNull(poisonPotion.getDamageSystem());
    }
}
