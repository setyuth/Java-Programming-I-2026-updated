// LogicSumReset.java - WRONG: sum starts again in every round
public class LogicSumReset {
    public static void main(String[] args) {
        for (int i = 1; i <= 3; i++) {
            int sum = 0;
            sum += i;
            System.out.println("sum = " + sum);
        }
    }
}
