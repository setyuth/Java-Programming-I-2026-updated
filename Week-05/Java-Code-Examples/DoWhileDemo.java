// DoWhileDemo.java - ask again until the score is valid
import java.util.Scanner;

public class DoWhileDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int score;

        do {
            System.out.print("Enter score (0-100): ");
            score = input.nextInt();
        } while (score < 0 || score > 100);

        System.out.println("Accepted score: " + score);
        input.close();
    }
}
