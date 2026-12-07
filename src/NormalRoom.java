import java.util.Scanner;

public class NormalRoom extends Room {

    private int gold;

    public NormalRoom(String name, String description, int gold) {
        super(name, description);
        this.gold = gold;
    }

    public int takeGold() {
        int found = gold;
        gold = 0;
        return found;
    }



    @Override
    protected void onEnter(Player player, Scanner in) {
        if (gold > 0) {
            player.addGold(takeGold());
        }
    }
}
