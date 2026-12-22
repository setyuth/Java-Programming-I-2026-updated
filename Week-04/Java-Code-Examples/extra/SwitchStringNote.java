// SwitchStringNote.java - OPTIONAL teacher note: switch also accepts a String
import java.util.Scanner;

public class SwitchStringNote {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a word (start/stop): ");
        String command = input.next();
        switch (command) {
            case "start":
                System.out.println("Starting...");
                break;
            case "stop":
                System.out.println("Stopping...");
                break;
            default:
                System.out.println("Unknown command");
        }
        input.close();
    }
}
