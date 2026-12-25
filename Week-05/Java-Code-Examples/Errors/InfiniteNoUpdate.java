// InfiniteNoUpdate.java - WRONG: i never changes
public class InfiniteNoUpdate {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 5) {
            System.out.println("i = " + i);
            // missing: i++;
        }
    }
}
