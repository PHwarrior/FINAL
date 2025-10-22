import java.util.Scanner;
class Warlocks extends Characterss {
    Scanner in = new Scanner(System.in);
    boolean shadowBoltActive = false;
    int dotTurns = 0;
    int dotDamage = 5;

    public Warlocks() {
        super("Warlock", 120, 120, 50);
    }

    @Override
    public void useSkill(Characterss target, Scanner in) {
        System.out.println("1. Shadow Bolt (30 MP) — Next attack applies shadow DoT");
        System.out.println("2. Healthstone (40 MP) — Restore 40% max HP");
        System.out.print("Choose skill: ");
        int choice = in.nextInt();

        switch (choice) {
            case 1:
                if (mp >= 30) {
                    mp -= 30;
                    shadowBoltActive = true;
                    System.out.println("Warlock gathers shadow energy!");
                } else System.out.println("Not enough MP!");
                break;
            case 2:
                if (mp >= 40) {
                    mp -= 40;
                    int heal = (int) (maxHP * 0.4);
                    hp = Math.min(maxHP, hp + heal);
                    System.out.println("Warlock consumes a Healthstone and heals " + heal + " HP!");
                } else System.out.println("Not enough MP!");
                break;
            default:
                System.out.println("Invalid skill!");
        }
    }

    @Override
    public void attack(Characterss target) {
        super.attack(target);
        if (shadowBoltActive) {
            dotTurns = 2;
            target.hp -= dotDamage;
            System.out.println("Shadow Bolt inflicts a lingering curse! (DoT active)");
            shadowBoltActive = false;
        }
        if (dotTurns > 0) {
            System.out.println(target.name + " suffers " + dotDamage + " shadow damage from DoT!");
            target.hp -= dotDamage;
            dotTurns--;
        }
    }
}