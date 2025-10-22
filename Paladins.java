
            case 1:
                if (mp >= 30) {
                    mp -= 30;
                    holyHealActive = true;
                    System.out.println("The Paladin prepares a Holy Attack!");
                } else System.out.println("Not enough MP!");
                break;
            case 2:
                if (mp >= 50 && !divineShieldActive) {
                    mp -= 50;
                    divineShieldActive = true;
                    divineShieldTurns = 2;
                    System.out.println("The Paladin is now immune for 2 turns!");
                } else System.out.println("Not enough MP or already active!");
                break;
            default:
                System.out.println("Invalid skill!");
        }
    }

    @Override
    public void attack(Characterss target) {
        if (divineShieldActive) {
            System.out.println("Paladin cannot act under Divine Shield!");
            return;
        }
        super.attack(target);
        if (holyHealActive) {
            int heal = (int) ((maxHP * 0.25));
            hp = Math.min(maxHP, hp + heal);
            System.out.println("Holy power restores " + heal + " HP!");
            holyHealActive = false;
        }
    }
}