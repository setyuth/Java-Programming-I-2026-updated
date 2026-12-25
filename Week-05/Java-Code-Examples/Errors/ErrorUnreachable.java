// ErrorUnreachable.java - code after an endless loop
public class ErrorUnreachable {
    public static void main(String[] args) {
        while (true) {
            System.out.println("again");
        }
        System.out.println("never");
    }
}
