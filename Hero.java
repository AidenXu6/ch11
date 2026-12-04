public class Hero {
    private int power, maxHp, HP;
    private static int HeroCount;
    private String name;

    public Hero(String Name, int maxHP, int Power) {
        name = Name;
        power = Power;
        maxHp = maxHP;
        HP = maxHP;
        HeroCount += 1;
    }

    public boolean isDefeated() {
        if (HP == 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean attack(Hero target) {
        if (target.isDefeated() == false && target != this) {
            target.takeDamage(target.getPower());
            return true;
        } else {
            return false;
        }
    }

    public void takeDamage(int amount) {
        if (HP - amount >= 0) {
            HP = HP - amount;
        } else if (HP - amount < 0) {
            HP = 0;
        }
    }

    public void heal(int amount) {
        if (this.isDefeated() == false) {
            if (HP + amount <= maxHp) {
                HP = HP + amount;
            } else if (HP + amount > maxHp) {
				HP=maxHp;
            }
        }
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return HP;
    }
    public int getPower() {
        return power;
    }

    public static int getHeroCount() {
        return HeroCount;
    }

    public String toString() {
		if (this.isDefeated()==false){
        return name + " [HP " + HP + "/" + maxHp + "]";
    }else{
		return name + "[DEFEATED]";
	}
    }
}
