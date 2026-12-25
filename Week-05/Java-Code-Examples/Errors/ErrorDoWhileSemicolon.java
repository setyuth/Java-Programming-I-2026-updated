// ErrorDoWhileSemicolon.java - missing semicolon after do-while
public class ErrorDoWhileSemicolon {
    public static void main(String[] args) {
        int i = 1;
        do {
            i++;
        } while (i <= 5)
        System.out.println(i);
    }
}
