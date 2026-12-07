import java.util.ArrayList;

public class Room {
    public String name;
    public String description;
    public int gold;
    public String enemy;

    public ArrayList<Room> exits = new ArrayList<>();
    public Room(String name, String description, String enemy, int gold) {
        this.name = name;
        this.description = description;
        this.gold = gold;
        this.enemy = enemy;
    }




}

