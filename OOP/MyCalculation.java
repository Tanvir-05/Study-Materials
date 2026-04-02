
class Calculation {

    int x;
    int y;
    int z;

    public void addition(int x, int y) {
        z = x + y;
        System.out.println("addition : " + z);
    }

    public void subtraction(int x, int y) {
        z = x - y;
        System.out.println("Subtraction :" + z);
    }
}

public class MyCalculation extends Calculation {

    public void multiplication(int x, int y) {
        z = x * y;
        System.out.println("Multiplication :" + z);
    }

    public void division(int x, int y) {
        z = x / y;
        System.out.println("Division :" + z);
    }

    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        MyCalculation ob = new MyCalculation();

        ob.addition(a, b);
        ob.subtraction(a, b);
        ob.multiplication(a, b);
        ob.division(a, b);

    }
}
