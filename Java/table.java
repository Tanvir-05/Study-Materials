import java.util.*;


public class Table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int mul;

        for (int i = 1 ; i < 11 ; i++) {
            mul = i * n;
            System.out.println(mul);
        }
    }
}