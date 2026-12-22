// ErrorNoParens.java - COMPILE ERROR: the condition needs ( )
public class ErrorNoParens {
    public static void main(String[] args) {
        int score = 80;
        if score >= 50 {
            System.out.println("Pass");
        }
    }
}
