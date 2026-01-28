package class1;
public class staticint {

    // static variables
    static int a = 4;
    static int b;

    // static block (runs only once when class is loaded)
    static {
        System.out.println("I am in static block");
        b = a * 5;
    }

    // main method
    public static void main(String[] args) {

        // first object
        staticint obj = new staticint();
        System.out.println(staticint.a + " " + staticint.b);

        // modifying static variable
        staticint.b += 3;
        System.out.println(staticint.a + " " + staticint.b);

        // second object
        staticint obj2 = new staticint();
        System.out.println(staticint.a + " " + staticint.b);
    }
}
