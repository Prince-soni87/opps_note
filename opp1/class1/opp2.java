
package class1;

public class opp2 {

    public static void main(String[] args) {
        // Human prince = new Human(22, "Princesoni", 10000, false);
        // Human soni = new Human(23, "soni jee", 500000, false);
        // System.out.println(Human.pupolation);//we can also used prince.population

        // System.out.println(Human.pupolation);// we can also usd soni .population 
        // greeting();here it show error beacuse it depend on object;
    }

    static void fun() {
        // greeting();//you  can't  use  this because  it requires an instance 
        // but  the function you are using in does not depend on  insatancew;

        // you cannot access non static  stuff  without  referencing  their  instances in 
        // a static context 

        opp2 obj = new opp2();
        obj.greeting();
    }

    // we know  that somthing  which is not  static   belong  toan  object 
    void greeting() {
        System.out.println("Hello world");
    }
}
