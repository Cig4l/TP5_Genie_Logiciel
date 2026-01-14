package tests;

import entities.HolyEnchantment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class HolyEnchantmentTest {
    @Test
    void shouldRejectNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HolyEnchantment(-5);
        });
    }

    @Test
    void shouldAddDamageToBaseValue() {
        HolyEnchantment heal = new HolyEnchantment(10);

        int result = heal.modifyValue(50);

        assertEquals(60, result);
    }

    @Test
    void shouldAddPrefixToName() {
        HolyEnchantment heal = new HolyEnchantment(10);

        String result = heal.modifyName("Sword");

        assertEquals("Holy Sword", result);
    }

    @Test
    void shouldChainWithNextEnchantment() {
        HolyEnchantment heal = new HolyEnchantment(10);
        HolyEnchantment heal2 = new HolyEnchantment(30);

        heal.setNext(heal2);

        int result = heal.modifyValue(50);

        assertEquals(90, result);
    }

    @Test
    void shouldChainNamesWithNextEnchantment() {
        HolyEnchantment heal = new HolyEnchantment(10);
        HolyEnchantment heal2 = new HolyEnchantment(10);

        heal.setNext(heal2);

        String result = heal.modifyName("Sword");

        assertEquals("Holy Holy Sword", result);
    }
}
