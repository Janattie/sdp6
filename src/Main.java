// Main class
// The GameCharacter can switch between different attack strategies without changing the GameCharacter class itself.
public class Main {
    public static void main(String[] args) {

        // Create a character with an initial attack strategy (Sword)
        GameCharacter hero = new GameCharacter(new SwordAttack());

        System.out.println("== Entering battle ==");
        hero.performAttack();  // performs sword attack

        // Change strategy to Magic at runtime
        System.out.println("\n== Found a magic staff! ==");
        hero.setAttackStrategy(new MagicAttack());
        hero.performAttack();  // performs magic attack

        // Change strategy to Stealth at runtime
        System.out.println("\n== Switching to stealth mission ==");
        hero.setAttackStrategy(new StealthAttack());
        hero.performAttack();  // performs stealth attack
    }
}
