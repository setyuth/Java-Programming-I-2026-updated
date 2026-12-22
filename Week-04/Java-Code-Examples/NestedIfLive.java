// NestedIfLive.java - nested if: check the PIN first, then the amount
import java.util.Scanner;

public class NestedIfLive {
    public static void main(String[] args) {
        final int CORRECT_PIN = 1234;
        double balance = 500.00;
        Scanner input = new Scanner(System.in);

        System.out.print("Enter PIN: ");
        int pin = input.nextInt();

        if (pin == CORRECT_PIN) {
            System.out.print("Enter amount to withdraw: ");
            double amount = input.nextDouble();
            if (amount <= balance) {
                balance = balance - amount;
                System.out.printf("Approved. New balance: $%.2f%n", balance);
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Wrong PIN.");
        }
        input.close();
    }
}
