import java.util.Random;
import java.util.Scanner;
abstract class Characterss {
    Scanner in = new Scanner(System.in);
    Random rand = new Random();
    String name;
    int maxHP, hp;
    int maxMP, mp;
    int maxSP, sp;
    boolean defending = false;

    public Characterss(String name, int hp, int mp, int sp) {
        this.name = name;
        this.maxHP = hp;
        this.hp = hp;
        this.maxMP = mp;
        this.mp = mp;
        this.maxSP = sp;
        this.sp = sp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void attack(Characterss target) {
        if (sp < 2) {
            System.out.println(name + " is too tired to attack!");
            return;
        }
        sp -= 2;
        int damage = new Random().nextInt(10) + 5; // 5–15 dmg
        if (target.defending) {
            damage /= 2;
            System.out.println(target.name + " defended and reduced the damage!");
        }
        target.hp -= damage;
        System.out.println(name + " attacks " + target.name + " for " + damage + " damage!");
    }

    public void defend() {
        if (sp < 3) {
            System.out.println(name + " doesn’t have enough SP to defend!");
            return;
        }
        sp -= 3;
        defending = true;
        System.out.println(name + " braces for the next attack!");
    }

    public abstract void useSkill(Characterss target, Scanner in);

    //public void showStatus() {
        //System.out.printf("%s — HP: %d/%d | MP: %d/%d | SP: %d/%d%n", name, hp, maxHP, mp, maxMP, sp, maxSP);
    //}
    public void showStatus() {
    System.out.println(name + " — HP: " + hp + "/" + maxHP + " | MP: " + mp + "/" + maxMP + " | SP: " + sp + "/" + maxSP);
    }
}