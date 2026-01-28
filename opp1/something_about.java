public class something_about {

    public static void main(String[] args) {

        // FINAL WITH OBJECT
        final A kunal = new A("Kunal Kushwaha");

        kunal.name = "Other Name"; // allowed
        System.out.println("Name after change: " + kunal.name);

        // FINAL WITH PRIMITIVE
        final int num = 10;
        System.out.println("Final number: " + num);

        // SWAP EXAMPLE
        Integer a = 10;
        Integer b = 20;

        System.out.println("Before swap:");
        System.out.println("a = " + a + ", b = " + b);

        swap(a, b);

        System.out.println("After swap:");
        System.out.println("a = " + a + ", b = " + b);
    }

    static void swap(Integer x, Integer y) {
        Integer temp = x;
        x = y;
        y = temp;
    }
}

class A {
    final int num = 10;
    String name;

    A(String name) {
        this.name = name;
    }
}
