// OutputDemo.java - print, println, escape sequences and printf
public class OutputDemo {
    public static void main(String[] args) {
        System.out.print("Hello ");
        System.out.println("Java");
        System.out.println("Line 1\nLine 2");
        System.out.println("Name\tScore");
        System.out.println("Dara\t85");
        System.out.println("She said \"Hi\"");

        String name = "Sok Dara";
        int age = 20;
        double gpa = 3.756;
        System.out.printf("Name: %s%n", name);
        System.out.printf("Age: %d%n", age);
        System.out.printf("GPA: %.2f%n", gpa);
        System.out.printf("%s is %d years old.%n", name, age);
    }
}
