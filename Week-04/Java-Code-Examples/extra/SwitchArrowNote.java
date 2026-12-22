// SwitchArrowNote.java - OPTIONAL teacher note: the newer arrow form of switch
public class SwitchArrowNote {
    public static void main(String[] args) {
        int day = 2;
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 6, 7 -> System.out.println("Weekend!");
            default -> System.out.println("Other day");
        }
    }
}
