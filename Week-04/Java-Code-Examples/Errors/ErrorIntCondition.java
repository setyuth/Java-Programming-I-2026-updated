// ErrorIntCondition.java - COMPILE ERROR: the condition must be boolean, not int
public class ErrorIntCondition {
    public static void main(String[] args) {
        int score = 80;
        if (score) {
            System.out.println("Has a score");
        }
    }
}
