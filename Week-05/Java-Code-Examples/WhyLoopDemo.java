// WhyLoopDemo.java - the same work without and with a loop
public class WhyLoopDemo {
    public static void main(String[] args) {
        // Without a loop: one line for every message
        System.out.println("Practice Java!");
        System.out.println("Practice Java!");
        System.out.println("Practice Java!");

        System.out.println("--- with a loop ---");

        // With a loop: write the line once
        for (int i = 1; i <= 3; i++) {
            System.out.println("Practice Java!");
        }
    }
}
