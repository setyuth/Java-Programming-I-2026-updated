// ErrorCounterScope.java - counter used after the loop
public class ErrorCounterScope {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
        System.out.println("Last: " + i);
    }
}
