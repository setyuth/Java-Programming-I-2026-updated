// WhileVsDoWhile.java - condition first or body first
public class WhileVsDoWhile {
    public static void main(String[] args) {
        int x = 10;

        while (x < 5) {
            System.out.println("while body");
        }

        do {
            System.out.println("do-while body");
        } while (x < 5);
    }
}
