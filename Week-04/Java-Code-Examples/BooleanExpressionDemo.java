// BooleanExpressionDemo.java - a boolean expression always gives true or false
public class BooleanExpressionDemo {
    public static void main(String[] args) {
        int score = 72;
        int age = 19;
        boolean isMember = true;

        System.out.println("score >= 50             : " + (score >= 50));
        System.out.println("score == 100            : " + (score == 100));
        System.out.println("age >= 18 && isMember   : " + (age >= 18 && isMember));
        System.out.println("score < 50 || age < 18  : " + (score < 50 || age < 18));
        System.out.println("!isMember               : " + (!isMember));
        System.out.println("score % 2 == 0          : " + (score % 2 == 0));

        // A boolean expression can be stored in a boolean variable
        boolean passed = score >= 50;
        System.out.println("passed                  : " + passed);
    }
}
