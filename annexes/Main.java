import capabilities.EnchantableDamaging;
import capabilities.EnchantableHealing;
import entities.*;

public class Main {
    public static void main(String[] args) {
        Target target = new Target(100);

        EnchantableDamaging damageStrat = new BattleMagicStrategy(10);
        EnchantableHealing healStrat = new HealingMagicStrategy(50);
        DruidStaff druidStaff = new DruidStaff("Crit Staff", healStrat, damageStrat);

        System.out.println("Max health of target : " + "100");

        druidStaff.attack(target);

        System.out.println("Health of target after druid staff attack : " + target.getCurrentHealth());

        druidStaff.heal(target);

        System.out.println("Health of target after druid staff heal : " + target.getCurrentHealth() + "\n");

        EnchantableDamaging meleeStrat = new MeleeDamageStrategy(10);
        Sword sword = new Sword(meleeStrat, "Excalibur");

        sword.attack(target);

        System.out.println("Health of target after sword attack : " + target.getCurrentHealth());

        EnchantmentChainBuilder chainBuilder = new EnchantmentChainBuilder();
        chainBuilder.add(new FireEnchantment(5));
        chainBuilder.add(new IceEnchantment(2));

        sword.setEnchantments(chainBuilder.build());
        sword.attack(target);

        System.out.println("Health of target after enchanted sword attack : " + target.getCurrentHealth());

    }
}

