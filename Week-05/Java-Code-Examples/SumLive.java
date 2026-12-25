// SumLive.java - sum of the numbers from 1 to N
import java.util.Scanner;

public class SumLive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = input.nextInt();

        int sum = 0;                 // start before the loop
        for (int i = 1; i <= n; i++) {
            sum += i;                // add the current number
        }

        System.out.println("Sum from 1 to " + n + " = " + sum);
        input.close();
    }
}
