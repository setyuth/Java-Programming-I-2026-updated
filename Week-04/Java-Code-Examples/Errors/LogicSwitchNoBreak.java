// LogicSwitchNoBreak.java - LOGIC ERROR: no break, so execution "falls through"
public class LogicSwitchNoBreak {
    public static void main(String[] args) {
        int day = 2;
        switch (day) {
            case 1:
                System.out.println("Monday");
            case 2:
                System.out.println("Tuesday");
            case 3:
                System.out.println("Wednesday");
            default:
                System.out.println("Other day");
        }
    }
}
