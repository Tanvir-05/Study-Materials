import java.util.Scanner;

// To use function u have to create object at main function 

 class function {

    public int addition(int a, int b) {
        int c = a + b;
        return c;
    }
}

 public class Method {

    public static void main(String[] args) {
Scanner number  = new Scanner(System.in);
int a = number.nextInt();
int b = number.nextInt();

function ob = new function(); // create object

int c = ob.addition(a,b);// Function call by object 
System.out.print("The addition is: "+c);
 
}
    }
