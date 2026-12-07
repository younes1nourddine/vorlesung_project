public abstract class Creature {
    protected String name;
    protected int health;
    protected int attack;
    protected int defense;

    public Creature(String name, int health, int attack, int defense) {
        this.name = name;
        this.health = health;
        this.attack = attack;
        this.defense = defense;

    }

    public String getName(){ return name;}


    public boolean isAlive() {
        return health > 0;
    }


    public void takeDamage(int damage) {
        int realDamage = Math.max(1, damage - defense);
        health = Math.max(0, health - realDamage);
        System.out.println("  " + name + " erleidet " + realDamage + " Schaden (" + health + " HP übrig)");
    }

    public void attack(Creature target) {
        System.out.println(name + " greift " + target.getName() + " an.");
        target.takeDamage(getAttack());
    }
    public abstract int getAttack();

}

