import java.util.Scanner;

public class RuntimeInputMismatch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        System.out.println("Age: " + age);
    }
}
