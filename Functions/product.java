import java.util.Scanner;

public class product {

    public static int prod(int a, int b) {
        return a * b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a,b;
        System.out.print("Enter a : ");
        a = sc.nextInt();
        System.out.println();
        System.out.print("Enter b : ");
        b = sc.nextInt();
        System.out.println("Product of " + a + " and " + b + " is : " + prod(a,b));
    }
}
