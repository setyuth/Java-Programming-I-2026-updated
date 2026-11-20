public class ErrorFinalReassign {
    public static void main(String[] args) {
        final int MAX_SCORE = 100;
        MAX_SCORE = 200;
        System.out.println(MAX_SCORE);
    }
}
