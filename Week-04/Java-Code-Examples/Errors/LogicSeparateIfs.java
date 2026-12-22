// LogicSeparateIfs.java - LOGIC ERROR: separate if statements instead of else-if
public class LogicSeparateIfs {
    public static void main(String[] args) {
        int score = 90;
        if (score >= 85) {
            System.out.println("Grade A");
        }
        if (score >= 70) {
            System.out.println("Grade B");
        }
        if (score >= 50) {
            System.out.println("Grade D");
        }
    }
}
