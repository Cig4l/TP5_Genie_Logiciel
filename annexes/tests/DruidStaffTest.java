package tests;

import capabilities.EnchantableDamaging;
import capabilities.EnchantableHealing;
import entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DruidStaffTest {
    private DruidStaff druidStaff;
    private Target target;

    @BeforeEach
    void setUp() {
        EnchantableDamaging damageStrategy = new MeleeDamageStrategy(50);
        EnchantableHealing healingStrategy = new HealingMagicStrategy(50);
        druidStaff = new DruidStaff("Staff of Nausicaä", healingStrategy, damageStrategy);
        target = new Target(100);
    }

    @Test
    void shouldAttackTarget() {
        druidStaff.attack(target);
        assertEquals(50, target.getCurrentHealth());
    }

    @Test
    void shouldReturnCorrectDamage() {
        assertEquals(50, druidStaff.getDamage());
    }

    @Test
    void shouldHaveCorrectName() {
        assertEquals("Staff of Nausicaä", druidStaff.getName());
    }

    @Test
    void shouldHealTarget() {
        target.setCurrentHealth(50);
        druidStaff.heal(target);
        assertEquals(100, target.getCurrentHealth());
    }

    @Test
    void shouldReturnCorrectHealPower() {
        assertEquals(50, druidStaff.getHealPower());
    }

    @Test
    void shouldHaveHealingStrategy() {
        assertNotNull(druidStaff.getHealingStrategy());
    }

    @Test
    void shouldHaveDamageStrategy () {
        assertNotNull(druidStaff.getDamageStrategy());
    }

    @Test
    void shouldChangeDamageStrategy () {
        EnchantableDamaging newStrategy = new MeleeDamageStrategy(50);
        druidStaff.setDamageStrategy(newStrategy);

        assertInstanceOf(MeleeDamageStrategy.class, druidStaff.getDamageStrategy());
    }

    @Test
    void shouldChangeHealingStrategy() {
        EnchantableHealing newStrategy = new RegenerationStrategy(50);
        druidStaff.setHealingStrategy(newStrategy);

        assertInstanceOf(RegenerationStrategy.class, druidStaff.getHealingStrategy());
    }
}
