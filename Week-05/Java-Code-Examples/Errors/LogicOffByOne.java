// LogicOffByOne.java - WRONG: < stops before 5
public class LogicOffByOne {
    public static void main(String[] args) {
        int sum = 0;
        for (int i = 1; i < 5; i++) {
            sum += i;
        }
        System.out.println("Sum from 1 to 5 = " + sum);
    }
}
