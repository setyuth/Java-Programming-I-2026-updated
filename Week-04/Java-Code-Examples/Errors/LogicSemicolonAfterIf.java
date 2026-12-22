// LogicSemicolonAfterIf.java - LOGIC ERROR: semicolon right after the condition
public class LogicSemicolonAfterIf {
    public static void main(String[] args) {
        int score = 30;
        if (score >= 50);
        {
            System.out.println("You passed!");
        }
        System.out.println("End");
    }
}
