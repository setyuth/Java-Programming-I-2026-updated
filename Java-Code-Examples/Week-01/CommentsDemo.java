/*
 * Program : CommentsDemo
 * Purpose : Show the three kinds of comments in Java
 * Author  : Instructor
 * Week    : 1
 */
public class CommentsDemo {

    // This is a single-line comment. The compiler ignores it.
    public static void main(String[] args) {
        System.out.println("Comments are notes for humans."); // comment at the end of a line

        /* This is a multi-line comment.
           It can use many lines.
           The compiler ignores all of it. */
        System.out.println("The compiler never reads comments.");

        // System.out.println("This line is 'commented out', so it does NOT run.");
        System.out.println("End of program.");
    }
}
