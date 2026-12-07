import java.util.Scanner;

public class BossRoom extends Room {

    private Enemy boss;

    public BossRoom(String name, String description, Enemy boss) {
        super(name, description);
        this.boss = boss;
        addEnemy(boss);
    }

    @Override
    public void enter(Player player, Scanner in) {
        System.out.println("\n!!! Du spürst eine gewaltige Präsenz ... !!!");
        super.enter(player, in);
    }

    @Override
    protected void onEnter(Player player, Scanner in) {
        System.out.println("Du hast " + boss.getName() + " besiegt!");
    }
}
