import java.util.*;

public class UserFuntions {

    public static int CalculateSum(int a , int b ) {
        int sum = a + b;
        return sum;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int c = CalculateSum(a, b); // Function call directly
        System.out.println("Sum is: "+c);
    }
}