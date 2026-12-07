import java.util.ArrayList;
import java.util.Scanner;

public abstract class Room {

    public String name;
    public String description;
    public ArrayList<Room> exits = new ArrayList<>();
    protected ArrayList<Enemy> enemies = new ArrayList<>();


    public Room(String name, String description) {
        this.name = name;
        this.description = description;
    }


    public void addExit(Room target) {
        exits.add(target);
    }

    public ArrayList<Room> getExits() {
        return exits;
    }

    public String getName() {
        return name;
    }

    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }

    // Standard: man darf den Raum verlassen. Unterklassen können das überschreiben.
    public boolean canLeave() {
        return true;
    }

    public void enter(Player player, Scanner in) {
        System.out.println("\n=== " + name + " ===");
        System.out.println(description);
        fight(player);
        if (player.isAlive()) {
            onEnter(player, in);
        }
    }


    // Was speziell in diesem Raumtyp passiert: muss jede Unterklasse festlegen
    protected abstract void onEnter(Player player, Scanner in);

    private void fight(Player player) {
        for (Enemy enemy : enemies) {
            if (!enemy.isAlive()) {
                continue;
            }
            System.out.println("Kampf gegen " + enemy.getName() + "!");
            while (enemy.isAlive() && player.isAlive()) {
                player.attack(enemy);
                if (enemy.isAlive()) {
                    enemy.attack(player);
                }
            }
            if (!player.isAlive()) {
                return;
            }
        }
    }
}


