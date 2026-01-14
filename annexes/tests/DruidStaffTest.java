package tests;

import entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import capabilities.Damaging;
import capabilities.Healing;

import static org.junit.jupiter.api.Assertions.*;

public class DruidStaffTest {
    private DruidStaff druidStaff;
    private Target target;

    @BeforeEach
    void setUp() {
        Damaging damageSystem = new BattleMagicStrategy(50);
        Healing healingSystem = new HealingMagicStrategy(50);
        druidStaff = new DruidStaff("Staff of Nausicaä", healingSystem, damageSystem);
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
    void shouldReturnCorrectHealingPower() {
        assertEquals(50, druidStaff.getHealingPower());
    }

    @Test
    void shouldHaveHealingStrategy() {
        assertNotNull(druidStaff.getHealingSystem());
    }

    @Test
    void shouldHaveDamagingStrategy() {
        assertNotNull(druidStaff.getDamageSystem());
    }

    @Test
    void shouldChangeDamagingStrategy() {
        Damaging newStrategy = new MeleeDamageStrategy(50);
        druidStaff.setDamageSystem(newStrategy);

        assertInstanceOf(MeleeDamageStrategy.class, druidStaff.getDamageSystem());
    }

    @Test
    void shouldChangeHealingStrategy() {
        Healing newStrategy = new RegenerationStrategy(50);
        druidStaff.setHealingSystem(newStrategy);

        assertInstanceOf(RegenerationStrategy.class, druidStaff.getHealingSystem());
    }
}
