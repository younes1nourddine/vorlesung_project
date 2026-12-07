public class Player extends Creature {

    private int gold;
    private int weaponBonus;

    public Player(String name, int health, int attack, int defense) {
        super(name, health, attack, defense);
    }

    @Override
    public int getAttack() {
        return attack + weaponBonus;
    }

    public void addGold(int amount) {
        gold += amount;
        System.out.println("Du sammelst " + amount + " Gold ein (gesamt: " + gold + ").");
    }

    public int getGold() {
        return gold;
    }

    public void setWeaponBonus(int weaponBonus) {
        this.weaponBonus = weaponBonus;
    }

    // Gibt true zurück, wenn genug Gold da war
    public boolean spendGold(int price) {
        if (price > gold) {
            return false;
        }
        gold -= price;
        return true;
    }

    public void increaseDefense(int amount) {
        defense += amount;
    }

    public void heal(int amount) {
        health += amount;
        System.out.println("Du heilst dich um " + amount + " HP (jetzt " + health + " HP).");
    }
}