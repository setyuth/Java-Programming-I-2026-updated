// TypeConversionDemo.java - automatic conversion, casting and integer division
public class TypeConversionDemo {
    public static void main(String[] args) {
        // 1. int -> double happens automatically
        int whole = 7;
        double decimal = whole;
        System.out.println("int 7 stored in a double: " + decimal);

        // 2. integer division and casting
        int a = 7;
        int b = 2;
        System.out.println("a / b               = " + (a / b));
        System.out.println("(double) a / b      = " + ((double) a / b));
        System.out.println("(double) (a / b)    = " + ((double) (a / b)));

        // 3. double -> int needs a cast and cuts the decimal part
        double d = 3.99;
        int cut = (int) d;
        System.out.println("(int) 3.99          = " + cut);

        // 4. int * double gives double
        double price = 9.5;
        int quantity = 4;
        double total = price * quantity;
        System.out.println("9.5 * 4             = " + total);

        // 5. a common logic mistake: average of two int scores
        int s1 = 90;
        int s2 = 85;
        System.out.println("Wrong average       = " + ((s1 + s2) / 2));
        System.out.println("Correct average     = " + ((s1 + s2) / 2.0));

        // 6. + with text: left to right
        System.out.println("Total: " + 5 + 3);
        System.out.println(5 + 3 + " items");
        System.out.println(1 + 2 + "3");
        System.out.println("1" + 2 + 3);
    }
}
