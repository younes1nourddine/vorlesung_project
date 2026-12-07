public class Potion extends ShopItem {

    private int healAmount;

    public Potion(String name, int price, int healAmount) {
        super(name, price);
        this.healAmount = healAmount;
    }

    @Override
    public void applyTo(Player player) {
        player.heal(healAmount);
    }
}