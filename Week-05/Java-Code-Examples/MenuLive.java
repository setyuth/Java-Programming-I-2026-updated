// MenuLive.java - a menu that repeats until the user chooses 0
import java.util.Scanner;

public class MenuLive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int choice;

        do {
            System.out.println("1) Hello  2) Java version  0) Exit");
            System.out.print("Choose: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Hello, student!");
                    break;               // leaves the switch only
                case 2:
                    System.out.println("We use JDK 25.");
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Unknown choice.");
            }
        } while (choice != 0);
        input.close();
    }
}
