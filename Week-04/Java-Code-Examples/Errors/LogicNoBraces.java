// LogicNoBraces.java - LOGIC ERROR: without { } only ONE statement belongs to the if
public class LogicNoBraces {
    public static void main(String[] args) {
        int score = 30;
        if (score >= 50)
            System.out.println("You passed.");
            System.out.println("Congratulations!");
    }
}
