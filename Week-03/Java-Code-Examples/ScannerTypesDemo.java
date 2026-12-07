// ScannerTypesDemo.java - next(), nextInt() and nextDouble()
import java.util.Scanner;

public class ScannerTypesDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String firstName = input.next();

        System.out.print("Enter number of books: ");
        int books = input.nextInt();

        System.out.print("Enter price of one book: ");
        double price = input.nextDouble();

        double total = books * price;
        System.out.println(firstName + " buys " + books + " books.");
        System.out.println("Total: $" + total);

        input.close();
    }
}
