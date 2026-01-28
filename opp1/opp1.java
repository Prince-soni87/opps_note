

public class opp1 {

    public static void main(String[] args) {

        Student kunal = new Student();   // default constructor
        // kunal.greeting();               // hello my name is prince

        // kunal.changename("soni");
        // kunal.greeting();               // hello my name is soni

        kunal = new Student(36, "prince", 34.3f); // parameterized constructor

        System.out.println(kunal.rno);
        System.out.println(kunal.name);
        System.out.println(kunal.mark);
        Student random=new Student(kunal);
        System.out.println(random.rno);
        System.out.println(random.name);
        System.out.println(random.mark);
    }

    static class Student {
        int rno;
        String name;
        float mark = 90;

        void greeting() {
            System.out.println("hello my name is " + name);
        }

        void changename(String newname) {
            name = newname;
        }

        Student() {
            this.rno = 13;
            this.name = "prince";
            this.mark = 34.3f;
        }

        Student(int rno, String name, float mark) {
            this.rno = rno;
            this.name = name;
            this.mark = mark;
        }
        Student(Student other) {
            this.rno = other.rno;
            this.name = other.name;
            this.mark = other.mark;
        }
    }
}
