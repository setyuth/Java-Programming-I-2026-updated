public class ErrorAssignNotCompare {
    public static void main(String[] args) {
        int age = 20;
        boolean isTwenty = (age = 20);
        System.out.println(isTwenty);
    }
}
