// Concrete strategy 1
// This class implements the AttackStrategy interface
// and defines how a sword-based attack behaves.
public class SwordAttack implements AttackStrategy {
    @Override
    public void attack() {
        System.out.println("🗡️ Swings a sword with a powerful slash!");
    }
}
