package class1;

public class Innerclass {
    // static inner class
    //basically static mean it does not depend on object of innerclass
    static class Test {
        String name;

        // constructor
        public Test(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {

        Test a = new Test("Kunal");
        Test b = new Test("Rahul");

        System.out.println(a.name);
        System.out.println(b.name);
    }
    
}
