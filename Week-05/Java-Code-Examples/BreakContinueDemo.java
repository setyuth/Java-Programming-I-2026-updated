// BreakContinueDemo.java - break leaves the loop, continue skips one round
public class BreakContinueDemo {
    public static void main(String[] args) {
        System.out.print("break:    ");
        for (int i = 1; i <= 8; i++) {
            if (i == 5) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("continue: ");
        for (int i = 1; i <= 8; i++) {
            if (i == 5) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
