// WhileDemo.java - read marks until the user types -1
import java.util.Scanner;

public class WhileDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int total = 0;
        int count = 0;

        System.out.print("Enter a mark (-1 to stop): ");
        int mark = input.nextInt();

        while (mark != -1) {
            total += mark;
            count++;
            System.out.print("Enter a mark (-1 to stop): ");
            mark = input.nextInt();      // update: read the next value
        }

        System.out.println("Marks entered: " + count);
        System.out.println("Total: " + total);
        input.close();
    }
}
