package tests;

import entities.IceEnchantment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class IceEnchantmentTest {
    @Test
    void shouldRejectNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> {
            new IceEnchantment(-1.0);
        });
    }

    @Test
    void shouldAddDamageToBaseValue() {
        IceEnchantment ice = new IceEnchantment(1.5);

        int result = ice.modifyValue(50);

        assertEquals(75, result);
    }

    @Test
    void shouldAddPrefixToName() {
        IceEnchantment ice = new IceEnchantment(1.5);

        String result = ice.modifyName("Sword");

        assertEquals("Frozen Sword", result);
    }

    @Test
    void shouldChainWithNextEnchantment() {
        IceEnchantment ice = new IceEnchantment(1.5);
        IceEnchantment ice2 = new IceEnchantment(2.0);

        ice.setNext(ice2);

        int result = ice.modifyValue(50);

        assertEquals(150, result);
    }

    @Test
    void shouldChainNamesWithNextEnchantment() {
        IceEnchantment ice = new IceEnchantment(10);
        IceEnchantment ice2 = new IceEnchantment(10);

        ice.setNext(ice2);

        String result = ice.modifyName("Sword");

        assertEquals("Frozen Frozen Sword", result);
    }
}
