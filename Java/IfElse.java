
import java.util.Scanner;

public class IfElse{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        if (age > 18) {
            System.out.println("Overage");
        } else {
            System.out.println("Underage");
        }

        if (age % 2 == 0) {
            System.out.println("even");
        } else {
            System.out.println("odd");
        }
    }
}
