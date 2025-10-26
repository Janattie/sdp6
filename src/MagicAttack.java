// Concrete strategy 2
// Another version of attack behavior, this time using magic.
// Each concrete strategy can have completely different logic.
public class MagicAttack implements AttackStrategy {
    @Override
    public void attack() {
        System.out.println("✨ Casts a blazing fireball spell!");
    }
}
