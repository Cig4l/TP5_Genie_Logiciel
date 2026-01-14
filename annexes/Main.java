import capabilities.Damaging;
import capabilities.Healing;
import entities.BasicHealingStrategy;
import entities.CriticalDamageStrategy;
import entities.DruidStaff;

public class Main {
    public static void main(String[] args) {
        Damaging critStrat = new CriticalDamageStrategy(10, 25);
        Healing healStrat = new BasicHealingStrategy(10);
        DruidStaff critStaff = new DruidStaff("Crit Staff", healStrat, critStrat);
    }
}

