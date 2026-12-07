// NextLinePitfall.java - a famous Scanner problem (this program has a bug on purpose)
import java.util.Scanner;

public class NextLinePitfall {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        System.out.print("Enter your name: ");
        String name = input.nextLine();   // reads the rest of the age line!

        System.out.println("Age : " + age);
        System.out.println("Name: [" + name + "]");

        input.close();
    }
}
