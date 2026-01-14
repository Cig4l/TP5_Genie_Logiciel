package tests;

import entities.CurseEnchantment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CurseEnchantmentTest {

    @Test
    void shouldRejectNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> {
            new CurseEnchantment(-5);
        });
    }

    @Test
    void shouldAddDamageToBaseValue() {
        CurseEnchantment curse = new CurseEnchantment(10);

        int result = curse.modifyValue(50);

        assertEquals(40, result);
    }

    @Test
    void shouldAddPrefixToName() {
        CurseEnchantment curse = new CurseEnchantment(10);

        String result = curse.modifyName("Sword");

        assertEquals("Cursed Sword", result);
    }

    @Test
    void shouldHavePositiveBaseValue() {
        CurseEnchantment curse = new CurseEnchantment(30);

        int result = curse.modifyValue(20);

        assertEquals(0, result);
    }

    @Test
    void shouldChainWithNextEnchantment() {
        CurseEnchantment curse = new CurseEnchantment(10);
        CurseEnchantment curse2 = new CurseEnchantment(30);

        curse.setNext(curse2);

        int result = curse.modifyValue(50);

        assertEquals(10, result);
    }

    @Test
    void shouldChainNamesWithNextEnchantment() {
        CurseEnchantment curse = new CurseEnchantment(10);
        CurseEnchantment curse2 = new CurseEnchantment(10);

        curse.setNext(curse2);

        String result = curse.modifyName("Sword");

        assertEquals("Cursed Cursed Sword", result);
    }
}
