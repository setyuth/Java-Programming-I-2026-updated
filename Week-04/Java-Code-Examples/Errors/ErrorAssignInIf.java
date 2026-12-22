// ErrorAssignInIf.java - COMPILE ERROR: = (assign) used instead of == (compare)
public class ErrorAssignInIf {
    public static void main(String[] args) {
        int score = 50;
        if (score = 50) {
            System.out.println("Exactly 50");
        }
    }
}
