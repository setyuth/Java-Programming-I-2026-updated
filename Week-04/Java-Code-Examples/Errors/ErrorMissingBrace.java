// ErrorMissingBrace.java - COMPILE ERROR: closing brace is missing
public class ErrorMissingBrace {
    public static void main(String[] args) {
        int score = 80;
        if (score >= 50) {
            System.out.println("Pass");
        else {
            System.out.println("Fail");
        }
    }
}
