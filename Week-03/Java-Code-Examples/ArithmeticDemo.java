// ArithmeticDemo.java - the five arithmetic operators
public class ArithmeticDemo {
    public static void main(String[] args) {
        int a = 17;
        int b = 5;

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));   // int / int gives an int
        System.out.println("a % b = " + (a % b));   // remainder

        double x = 17.0;
        double y = 5.0;
        System.out.println("x / y = " + (x / y));   // double / double
        System.out.println("x % y = " + (x % y));

        System.out.println("7 / 2   = " + (7 / 2));
        System.out.println("7.0 / 2 = " + (7.0 / 2));

        // Why parentheses matter when printing
        System.out.println("With parentheses   : " + (a + b));
        System.out.println("Without parentheses: " + a + b);
    }
}
