import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Player player = new Player("Held", 120, 12, 3);

        // Räume erzeugen
        Room spawn  = new NormalRoom("Spawn", "Ein dunkler Startraum.", 0);
        NormalRoom goblin = new NormalRoom("Goblin-Raum", "Es stinkt nach Goblin.", 50);
        NormalRoom armory = new NormalRoom("Waffenladen", "Rostige Schwerter an den Wänden.", 0);
        Room boss = new BossRoom("Boss-Raum", "Eine riesige Halle.", new Enemy("Drache", 80, 10, 4));

        // Gegner verteilen
        for (int i = 1; i <= 3; i++) {
            goblin.addEnemy(new Enemy("Goblin " + i, 20, 6, 1));
        }
        armory.addEnemy(new Enemy("Zombie 1", 30, 8, 2));
        armory.addEnemy(new Enemy("Zombie 2", 30, 8, 2));

        // Verbindungen (die Pfeile im Diagramm)
        spawn.addExit(goblin);
        spawn.addExit(armory);
        goblin.addExit(armory);
        armory.addExit(boss);

        Scanner in = new Scanner(System.in);
        Room current = spawn;

        while (true) {
            current.enter(player, in);

            if (!player.isAlive()) {
                System.out.println("\nGAME OVER");
                break;
            }
            if (!current.canLeave()) {
                continue;   // z. B. Rätsel noch nicht gelöst
            }

            ArrayList<Room> exits = current.getExits();
            if (exits.isEmpty()) {
                System.out.println("\nGewonnen! Gold: " + player.getGold());
                break;
            }

            System.out.println("Wohin?");
            for (int i = 0; i < exits.size(); i++) {
                System.out.println("  " + (i + 1) + ") " + exits.get(i).getName());
            }
            int choice = in.nextInt();
            if (choice >= 1 && choice <= exits.size()) {
                current = exits.get(choice - 1);
            } else {
                System.out.println("Ungültige Eingabe.");
            }
        }
    }
}
