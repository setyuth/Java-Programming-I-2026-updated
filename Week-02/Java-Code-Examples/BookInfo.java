public class BookInfo {
    public static void main(String[] args) {
        final String LIBRARY = "School Library";
        String title = "Learn Java Step by Step";
        int pages = 320;
        double price = 12.5;
        char category = 'T';        // T = Technology
        boolean isAvailable = true;

        System.out.println("===== " + LIBRARY + " =====");
        System.out.println("Title    : " + title);
        System.out.println("Pages    : " + pages);
        System.out.println("Price    : $" + price);
        System.out.println("Category : " + category);
        System.out.println("Available: " + isAvailable);
    }
}
