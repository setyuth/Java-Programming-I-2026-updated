// LogicOrInsteadOfAnd.java - LOGIC ERROR: || makes the range check always true
public class LogicOrInsteadOfAnd {
    public static void main(String[] args) {
        int score = 150;
        if (score >= 0 || score <= 100) {
            System.out.println("Valid score");
        } else {
            System.out.println("Invalid score");
        }
    }
}
