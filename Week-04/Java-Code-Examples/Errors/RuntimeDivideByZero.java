// RuntimeDivideByZero.java - RUNTIME ERROR: int divided by 0 (compare with DivideByZeroCheck)
import java.util.Scanner;

public class RuntimeDivideByZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();
        System.out.println(a + " / " + b + " = " + (a / b));
        input.close();
    }
}
