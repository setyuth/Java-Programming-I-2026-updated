// ErrorForCommas.java - commas instead of semicolons
public class ErrorForCommas {
    public static void main(String[] args) {
        for (int i = 1, i <= 5, i++) {
            System.out.println(i);
        }
    }
}
