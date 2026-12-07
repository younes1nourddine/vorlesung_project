import java.util.ArrayList;
import java.util.Scanner;

public class Armory extends Room {

    private ArrayList<ShopItem> items = new ArrayList<>();

    public Armory(String name, String description) {
        super(name, description);
    }

    public void addItem(ShopItem item) {
        items.add(item);
    }

    @Override
    protected void onEnter(Player player, Scanner in) {
        while (true) {
            System.out.println("\n--- Laden --- (Dein Gold: " + player.getGold() + ")");
            for (int i = 0; i < items.size(); i++) {
                ShopItem item = items.get(i);
                System.out.println("  " + (i + 1) + ") " + item.getName() + " – " + item.getPrice() + " Gold");
            }
            System.out.println("  0) Laden verlassen");

            int choice = in.nextInt();
            if (choice == 0) {
                return;
            }
            if (choice < 1 || choice > items.size()) {
                System.out.println("Ungültige Eingabe.");
                continue;
            }

            ShopItem item = items.get(choice - 1);
            if (player.spendGold(item.getPrice())) {
                System.out.println("Du kaufst: " + item.getName());
                item.applyTo(player);
            } else {
                System.out.println("Nicht genug Gold!");
            }
        }
    }
}