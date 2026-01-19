package tests;

import capabilities.Damaging;
import capabilities.Enchantable;
import capabilities.EnchantableDamaging;
import entities.FireEnchantment;
import entities.MeleeDamageStrategy;
import entities.Target;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MeleeDamageStrategyTest {
    private Target target;
    private int baseDamages;
    private EnchantableDamaging damageStrategy;

    @BeforeEach
    void setUp() {
        target = new Target(50);
        baseDamages = 10;
        damageStrategy = new MeleeDamageStrategy(baseDamages);
    }

    @Test
    void shouldInflictDamagesToTarget() {
        damageStrategy.attack(target);

        assertTrue(target.getCurrentHealth() == 40);
    }

    @Test
    void shouldInflictEnchantedDamagesToTarget() {
        damageStrategy.attack(target, new FireEnchantment(10));

        assertTrue(target.getCurrentHealth() == 30);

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

        assertTrue(exception.getMessage().contains("Damage cannot be negative"));
    }
}
