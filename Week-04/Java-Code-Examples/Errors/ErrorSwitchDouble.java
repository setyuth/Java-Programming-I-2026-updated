// ErrorSwitchDouble.java - COMPILE ERROR: switch does not accept a double
public class ErrorSwitchDouble {
    public static void main(String[] args) {
        double price = 2.5;
        switch (price) {
            case 2.5:
                System.out.println("Two and a half");
                break;
        }
    }
}
