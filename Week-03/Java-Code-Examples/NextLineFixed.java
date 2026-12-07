// NextLineFixed.java - the same program, fixed
import java.util.Scanner;

public class NextLineFixed {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();
        input.nextLine();                 // throw away the rest of the age line

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.println("Age : " + age);
        System.out.println("Name: [" + name + "]");

        input.close();
    }
}
