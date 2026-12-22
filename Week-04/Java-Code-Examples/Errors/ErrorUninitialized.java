// ErrorUninitialized.java - COMPILE ERROR: variable may not get a value
public class ErrorUninitialized {
    public static void main(String[] args) {
        int score = 80;
        String result;
        if (score >= 50) {
            result = "Pass";
        }
        System.out.println(result);
    }
}
