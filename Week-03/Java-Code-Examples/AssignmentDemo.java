// AssignmentDemo.java - assignment operators, ++ and --
public class AssignmentDemo {
    public static void main(String[] args) {
        int score = 10;
        System.out.println("Start : " + score);

        score += 5;     // score = score + 5
        System.out.println("+= 5  : " + score);
        score -= 3;     // score = score - 3
        System.out.println("-= 3  : " + score);
        score *= 2;     // score = score * 2
        System.out.println("*= 2  : " + score);
        score /= 5;     // score = score / 5
        System.out.println("/= 5  : " + score);
        score %= 3;     // score = score % 3
        System.out.println("%= 3  : " + score);

        int count = 0;
        count++;        // count = count + 1
        count++;
        System.out.println("count after two ++ : " + count);
        count--;        // count = count - 1
        System.out.println("count after one -- : " + count);
    }
}
