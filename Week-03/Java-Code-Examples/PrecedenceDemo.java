// PrecedenceDemo.java - operator precedence and parentheses
public class PrecedenceDemo {
    public static void main(String[] args) {
        System.out.println("2 + 3 * 4     = " + (2 + 3 * 4));
        System.out.println("(2 + 3) * 4   = " + ((2 + 3) * 4));
        System.out.println("10 - 4 - 3    = " + (10 - 4 - 3));
        System.out.println("20 / 5 * 2    = " + (20 / 5 * 2));
        System.out.println("20 / (5 * 2)  = " + (20 / (5 * 2)));
        System.out.println("10 + 7 % 4    = " + (10 + 7 % 4));

        int x = 5;
        x = x + 2 * 3;
        System.out.println("x = 5; x = x + 2 * 3 -> " + x);

        System.out.println("5 + 3 > 7 && 2 * 3 == 6 -> " + (5 + 3 > 7 && 2 * 3 == 6));
    }
}
