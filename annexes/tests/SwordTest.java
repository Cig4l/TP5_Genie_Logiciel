package tests;

import capabilities.EnchantableDamaging;
import entities.BattleMagicStrategy;
import entities.MeleeDamageStrategy;
import entities.Sword;
import entities.Target;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class SwordTest {
    private Sword sword;
    private Target enemy;

    @BeforeEach
    void setUp() {
        EnchantableDamaging DamageStrategy = new MeleeDamageStrategy(50);
        sword = new Sword(DamageStrategy, "Stormbringer");
        enemy = new Target(100);
    }

    @Test
    void shouldAttackTarget() {
        sword.attack(enemy);
        assertEquals(50, enemy.getCurrentHealth());
    }

    @Test
    void shouldReturnCorrectDamage() {
        assertEquals(50, sword.getDamage());
    }

    @Test
    void shouldHaveCorrectName() {
        assertEquals("Stormbringer", sword.getName());
    }

    @Test
    void shouldHaveStrategy() {
        assertNotNull(sword.getDamageStrategy());
    }

    @Test
    void shouldChangeStrategy() {
        EnchantableDamaging newStrategy = new MeleeDamageStrategy(50);
        sword.setDamageStrategy(newStrategy);

        assertInstanceOf(MeleeDamageStrategy.class, sword.getDamageStrategy());
    }

    @Test
    void DamageStrategyShouldNotBeNull() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Sword newSword = new Sword(null, "Mournblade");
        });

        assertTrue(exception.getMessage().contains("Damage strategy should not be null"));
    }
}