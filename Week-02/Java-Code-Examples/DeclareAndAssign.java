public class DeclareAndAssign {
    public static void main(String[] args) {
        // 1. Declaration: create the variable with a type and a name
        int score;
        // 2. Assignment: put a value into the variable
        score = 70;
        System.out.println("Score: " + score);

        // 3. Declaration and initialization in one line
        double price = 2.5;
        System.out.println("Price: " + price);

        // 4. Change (reassign) the values later
        score = 85;
        price = 3.0;
        System.out.println("New score: " + score);
        System.out.println("New price: " + price);
    }
}
