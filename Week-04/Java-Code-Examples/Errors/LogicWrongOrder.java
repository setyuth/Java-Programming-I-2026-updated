// LogicWrongOrder.java - LOGIC ERROR: conditions in the wrong order
public class LogicWrongOrder {
    public static void main(String[] args) {
        int score = 95;
        if (score >= 50) {
            System.out.println("Grade D");
        } else if (score >= 60) {
            System.out.println("Grade C");
        } else if (score >= 70) {
            System.out.println("Grade B");
        } else if (score >= 85) {
            System.out.println("Grade A");
        }
    }
}
