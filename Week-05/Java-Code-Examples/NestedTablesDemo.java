// NestedTablesDemo.java - a loop inside a loop: tables of 2 to 4
public class NestedTablesDemo {
    public static void main(String[] args) {
        for (int number = 2; number <= 4; number++) {      // outer loop
            System.out.println("Table of " + number);
            for (int i = 1; i <= 3; i++) {                 // inner loop
                System.out.println("  " + number + " x " + i + " = " + (number * i));
            }
        }
    }
}
