// GradeLive.java - student grading program (else-if ladder + nested validation)
import java.util.Scanner;

public class GradeLive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter score (0-100): ");
        int score = input.nextInt();

        if (score >= 0 && score <= 100) {
            char grade;
            if (score >= 85) {
                grade = 'A';
            } else if (score >= 70) {
                grade = 'B';
            } else if (score >= 60) {
                grade = 'C';
            } else if (score >= 50) {
                grade = 'D';
            } else {
                grade = 'F';
            }
            System.out.println("Score: " + score);
            System.out.println("Grade: " + grade);
        } else {
            System.out.println("Invalid score. Please use 0 to 100.");
        }
        input.close();
    }
}
