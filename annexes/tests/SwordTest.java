package tests;

import entities.BattleMagicStrategy;
import entities.MeleeDamageStrategy;
import entities.Sword;
import entities.Target;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import capabilities.Damaging;

import static org.junit.jupiter.api.Assertions.*;

class SwordTest {
    private Sword sword;
    private Target enemy;

    @BeforeEach
    void setUp() {
        Damaging damageSystem = new BattleMagicStrategy(50);
        sword = new Sword(damageSystem, "Iron Blade");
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
        assertNotNull(sword.getDamageSystem());
    }

    @Test
    void shouldChangeStrategy() {
        Damaging newStrategy = new MeleeDamageStrategy(50);
        sword.setDamageSystem(newStrategy);

        assertInstanceOf(MeleeDamageStrategy.class, sword.getDamageSystem());
    }

    @Test
    void damageSystemShouldNotBeNull() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Sword newSword = new Sword(null, "Mournblade");
        });

        assertTrue(exception.getMessage().contains("Damage system should not be null"));
    }
}