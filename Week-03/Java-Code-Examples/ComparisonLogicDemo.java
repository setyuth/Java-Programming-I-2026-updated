// ComparisonLogicDemo.java - comparison and logical operators give true or false
public class ComparisonLogicDemo {
    public static void main(String[] args) {
        int age = 20;
        int score = 85;

        System.out.println("age == 20   : " + (age == 20));
        System.out.println("age != 20   : " + (age != 20));
        System.out.println("score > 90  : " + (score > 90));
        System.out.println("score >= 85 : " + (score >= 85));
        System.out.println("score < 50  : " + (score < 50));
        System.out.println("score <= 100: " + (score <= 100));

        boolean hasId = true;
        boolean isMember = false;
        System.out.println("age >= 18 && hasId     : " + (age >= 18 && hasId));
        System.out.println("isMember || hasId      : " + (isMember || hasId));
        System.out.println("!isMember              : " + (!isMember));
        System.out.println("score >= 50 && score <= 100 : " + (score >= 50 && score <= 100));

        System.out.println("true && false : " + (true && false));
        System.out.println("true || false : " + (true || false));
        System.out.println("!true         : " + (!true));
    }
}
