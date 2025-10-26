// Context class: GameCharacter
// This class uses a reference to an AttackStrategy.
// The attack strategy can be changed at runtime, allowing the character's behavior to change dynamically.
public class GameCharacter {

    // Reference to the current attack strategy
    private AttackStrategy attackStrategy;

    // Constructor - sets the initial strategy
    public GameCharacter(AttackStrategy attackStrategy) {
        this.attackStrategy = attackStrategy;
    }

    // Method to change the strategy at runtime
    public void setAttackStrategy(AttackStrategy attackStrategy) {
        this.attackStrategy = attackStrategy;
    }

    // Delegates the attack action to the current strategy
    public void performAttack() {
        attackStrategy.attack();
    }
}
