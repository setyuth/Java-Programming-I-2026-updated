// ErrorDuplicateCase.java - COMPILE ERROR: the same case value twice
public class ErrorDuplicateCase {
    public static void main(String[] args) {
        int day = 1;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 1:
                System.out.println("Again Monday");
                break;
        }
    }
}
