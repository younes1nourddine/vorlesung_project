public class Shield extends ShopItem {

    private int bonus;

    public Shield(String name, int price, int bonus) {
        super(name, price);
        this.bonus = bonus;
    }

    @Override
    public void applyTo(Player player) {
        player.increaseDefense(bonus);
        System.out.println("Verteidigung +" + bonus + "!");
    }
}