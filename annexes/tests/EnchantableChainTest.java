package tests;

import capabilities.Enchantable;
import entities.CurseEnchantment;
import entities.FireEnchantment;
import entities.IceEnchantment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EnchantableChainTest {
    
    @Test
    void shouldChainMultipleEnchantments() {
        Enchantable fire = new FireEnchantment(10);
        Enchantable ice = new IceEnchantment();
        Enchantable curse = new CurseEnchantment(5);

        fire.setNext(ice);
        ice.setNext(curse);

        int result = fire.modifyValue(50); // (50+10)×1.5−5 = 85

        assertEquals(85, result);
    }

    @Test
    void shouldChainNamesWithNextEnchantment() {
        Enchantable fire = new FireEnchantment(10);
        Enchantable ice = new IceEnchantment();
        Enchantable curse = new CurseEnchantment(5);

        fire.setNext(ice);
        ice.setNext(curse);

        String result = fire.modifyName("Sword");

        assertEquals("Cursed Frozen Flaming Sword", result);
    }

    @Test
    void shouldHavePositiveChainedValue() {
        Enchantable fire = new FireEnchantment(10);
        Enchantable ice = new IceEnchantment();
        Enchantable curse = new CurseEnchantment(100);

        fire.setNext(ice);
        ice.setNext(curse);

        int result = fire.modifyValue(1);

        assertEquals(0, result);
    }
}