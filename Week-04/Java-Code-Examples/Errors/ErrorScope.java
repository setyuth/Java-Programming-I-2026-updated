// ErrorScope.java - COMPILE ERROR: variable declared inside a block is not visible outside
public class ErrorScope {
    public static void main(String[] args) {
        int score = 80;
        if (score >= 50) {
            String result = "Pass";
        }
        System.out.println(result);
    }
}
