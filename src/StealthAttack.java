// Concrete strategy 3
// This strategy is for silent or stealth-style attacks.
public class StealthAttack implements AttackStrategy {
    @Override
    public void attack() {
        System.out.println("Silently eliminates the enemy from the shadows.");
    }
}
