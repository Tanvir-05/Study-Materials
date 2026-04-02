import java.util.*;

 class UserDefine {
    public int add(int a, int b) {
        return a + b;
    }
}

public class Object {
    public static void main(String[] args) {
        Scanner number = new Scanner(System.in); // takes user input
        
        int a = number.nextInt();
        int b = number.nextInt();

        UserDefine ob = new UserDefine(); // create object 

        int result = ob.add(a, b);   // store result
        System.out.println("the addition is: "+result);  // print result
    }
}