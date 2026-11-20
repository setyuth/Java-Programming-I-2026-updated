public class TypesAwareness {
    public static void main(String[] args) {
        byte smallNumber = 100;             // very small whole numbers
        short mediumNumber = 30000;         // small whole numbers
        int normalNumber = 2000000000;      // normal whole numbers
        long bigNumber = 3000000000L;       // big whole numbers: note the L
        float shortDecimal = 4.5f;          // decimal numbers: note the f
        double longDecimal = 3.14159265358979;

        System.out.println("byte   : " + smallNumber);
        System.out.println("short  : " + mediumNumber);
        System.out.println("int    : " + normalNumber);
        System.out.println("long   : " + bigNumber);
        System.out.println("float  : " + shortDecimal);
        System.out.println("double : " + longDecimal);
    }
}
