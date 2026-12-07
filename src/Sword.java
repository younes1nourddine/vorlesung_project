public class Sword extends ShopItem {

    private int bonus;

    public Sword(String name, int price, int bonus) {
        super(name, price);
        this.bonus = bonus;
    }

    @Override
    public void applyTo(Player player) {
        player.setWeaponBonus(bonus);
        System.out.println("Angriff +" + bonus + "!");
    }
}