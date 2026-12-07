public class Enemy extends Creature {

    public Enemy(String name, int health, int attack, int defense) {
        super(name, health, attack, defense);
    }

    @Override
    public int getAttack() {
        return attack;
    }
}