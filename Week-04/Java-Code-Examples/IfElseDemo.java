// IfElseDemo.java - if and if-else with fixed values
public class IfElseDemo {
    public static void main(String[] args) {
        final int PASS_MARK = 50;
        int score = 72;

        // 1. if only: the block runs only when the condition is true
        if (score >= PASS_MARK) {
            System.out.println("You passed.");
        }

        // 2. if-else: exactly one of the two blocks runs
        if (score >= PASS_MARK) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        // 3. even or odd with the remainder operator
        int number = 7;
        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }

        // 4. a boolean variable can be the condition by itself
        boolean hasTicket = true;
        if (hasTicket) {
            System.out.println("Please enter.");
        } else {
            System.out.println("Please buy a ticket.");
        }

        System.out.println("Done.");   // always runs, it is outside the if
    }
}
