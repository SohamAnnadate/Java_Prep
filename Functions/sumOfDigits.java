
import java.util.Scanner;

public class sumOfDigits {
    public static int Sum(int n) {
        int sum = 0;
        while(n>0) {
            sum = sum + n % 10;
            n = n / 10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any Digit : ");
        int n = sc.nextInt();
        System.out.println("Sum of all Digit is " + Sum(n));
        sc.close();
    }
}