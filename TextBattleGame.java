import java.util.Random;
import java.util.Scanner;
public class TextBattleGame {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rand = new Random();
        int score = 0;
        int healPotions = 1;
        int manaPotions = 1;
        int difficulty = 1;

        System.out.println("Choose your class:");
        System.out.println("1. Paladin");
        System.out.println("2. Warlock");
        int choice = in.nextInt();

        Characterss player = (choice == 1) ? new Paladins() : new Warlocks();
        Characterss enemy = (choice == 1) ? new Warlocks() : new Paladins();

        System.out.println("You are the " + player.name + "! Your enemy is a " + enemy.name + ".");
        System.out.println("Battle begins!");

        while (player.isAlive()) {
            player.showStatus();
            enemy.showStatus();
            player.defending = false;
            enemy.defending = false;

            System.out.println("\nActions: 1. Attack  2. Defend  3. Skill  4. Use Potion");
            System.out.print("Choose action: ");
            int action = in.nextInt();

            switch (action) {
                case 1 -> player.attack(enemy);
                case 2 -> player.defend();
                case 3 -> player.useSkill(enemy, in);
                case 4 -> {
                    System.out.println("1. Healing Potion (" + healPotions + ")  2. Mana Potion (" + manaPotions + ")");
                    System.out.print("Use: ");
                    int item = in.nextInt();
                    if (item == 1 && healPotions > 0) {
                        player.hp = Math.min(player.maxHP, player.hp + 50);
                        healPotions--;
                        System.out.println("You used a Healing Potion!");
                    } else if (item == 2 && manaPotions > 0) {
                        player.mp = Math.min(player.maxMP, player.mp + 30);
                        manaPotions--;
                        System.out.println("You used a Mana Potion!");
                    } else {
                        System.out.println("No potions left!");
                    }
                }
                default -> System.out.println("Invalid action!");
            }

            if (!enemy.isAlive()) {
                System.out.println("\nEnemy defeated!");
                score++;
                if (rand.nextBoolean()) healPotions++; else manaPotions++;
                System.out.println("You found a potion!");
                difficulty++;
                enemy = (player instanceof Paladins) ? new Warlocks() : new Paladins();
                enemy.maxHP += difficulty * 10;
                enemy.hp = enemy.maxHP;
                System.out.println("A stronger " + enemy.name + " approaches!");
                continue;
            }

            // Enemy turn
            int enemyAction = rand.nextInt(3);
            switch (enemyAction) {
                case 0 -> enemy.attack(player);
                case 1 -> enemy.defend();
                case 2 -> enemy.useSkill(player, in);
            }

            if (player instanceof Paladins pal) {
                if (pal.divineShieldActive) {
                    pal.divineShieldTurns--;
                    if (pal.divineShieldTurns <= 0) pal.divineShieldActive = false;
                }
            }

            if (!player.isAlive()) {
                System.out.println("\nYou were defeated!");
                System.out.println("Final Score: " + score);
                break;
            }
        }
        in.close();
    }
}