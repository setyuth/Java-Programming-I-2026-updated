// PassFailLive.java - read a score and decide PASS or FAIL
import java.util.Scanner;

public class PassFailLive {
    public static void main(String[] args) {
        final int PASS_MARK = 50;
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your score: ");
        int score = input.nextInt();

        if (score >= PASS_MARK) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
            System.out.println("You need " + (PASS_MARK - score) + " more marks.");
        }
        input.close();
    }
}
