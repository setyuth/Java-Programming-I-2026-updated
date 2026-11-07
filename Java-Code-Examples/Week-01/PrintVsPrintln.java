public class PrintVsPrintln {
    public static void main(String[] args) {
        // println prints the text and then moves to a NEW line
        System.out.println("Line 1 - using println");
        System.out.println("Line 2 - using println");

        // print prints the text and STAYS on the same line
        System.out.print("Java ");
        System.out.print("is ");
        System.out.print("fun!");

        // println() with nothing inside prints an empty line
        System.out.println();
        System.out.println();

        // mixing print and println
        System.out.print("Name: ");
        System.out.println("Sok Dara");
    }
}
