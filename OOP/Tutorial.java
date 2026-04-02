
import java.util.Scanner;

class Calculator {

    double a, b;

    //local variable
    //constructor: a special types of method
    //which has the same name as it's class name
    Calculator(int a, int b) { // Constructor
        this.a = a;
        this.b = b;
    }

    public void division() {
        double result = a / b;
        System.out.println("Result " + result);
    }

    public void multiply() {
        double result = a * b;
        System.out.println("Result " + result);
    }

}

public class Tutorial {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int fn = s.nextInt();
        int sn = s.nextInt();
        Calculator ob = new Calculator(fn, sn);

        //ob.a=100;
        //ob.b=2;
        ob.division();
        ob.multiply();

        Calculator ob1 = new Calculator(fn, sn); //create another object

        ob1.division();
    }
}
 