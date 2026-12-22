// ErrorElseWithoutIf.java - COMPILE ERROR: a semicolon after the if block
public class ErrorElseWithoutIf {
    public static void main(String[] args) {
        int score = 40;
        if (score >= 50) {
            System.out.println("Pass");
        };
        else {
            System.out.println("Fail");
        }
    }
}
