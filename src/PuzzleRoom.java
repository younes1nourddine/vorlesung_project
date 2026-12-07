import java.util.Scanner;

public class PuzzleRoom extends Room {

    private String question;
    private String answer;
    private boolean solved = false;

    public PuzzleRoom(String name, String description, String question, String answer) {
        super(name, description);
        this.question = question;
        this.answer = answer;
    }

    @Override
    protected void onEnter(Player player, Scanner in) {
        if (solved) {
            return;
        }
        System.out.println("Rätsel: " + question);
        String input = in.next();
        if (input.equalsIgnoreCase(answer)) {
            solved = true;
            System.out.println("Richtig! Die Tür öffnet sich.");
        } else {
            System.out.println("Falsch. Versuch es noch einmal.");
        }
    }

    @Override
    public boolean canLeave() {
        return solved;
    }
}
