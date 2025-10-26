// This interface defines a common method (attack) that
// all concrete attack strategies will implement differently.
// It represents the "behavior" that can change dynamically.
public interface AttackStrategy {
    void attack();  // method to perform an attack
}