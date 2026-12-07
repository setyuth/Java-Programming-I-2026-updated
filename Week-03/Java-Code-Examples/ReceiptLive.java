// ReceiptLive.java - live-coding program: a small shop receipt
import java.util.Scanner;

public class ReceiptLive {
    public static void main(String[] args) {
        final double TAX_RATE = 0.10;       // 10 percent tax
        Scanner input = new Scanner(System.in);

        System.out.print("Item name: ");
        String item = input.nextLine();

        System.out.print("Unit price ($): ");
        double price = input.nextDouble();

        System.out.print("Quantity: ");
        int quantity = input.nextInt();

        double subtotal = price * quantity;
        double tax = subtotal * TAX_RATE;
        double total = subtotal + tax;

        System.out.println();
        System.out.println("===== RECEIPT =====");
        System.out.println("Item     : " + item);
        System.out.printf("Price    : $%.2f%n", price);
        System.out.println("Quantity : " + quantity);
        System.out.printf("Subtotal : $%.2f%n", subtotal);
        System.out.printf("Tax      : $%.2f%n", tax);
        System.out.printf("Total    : $%.2f%n", total);

        input.close();
    }
}
