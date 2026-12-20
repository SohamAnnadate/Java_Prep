import java.util.Scanner;

public class palindrome {
    public static boolean isPal(int n) {
        int ori = n;
        int rev = 0;
        while(n > 0) {
            int rem = n % 10;
            rev = (rev * 10) + rem;
            n = n / 10;
        }
        return ori == rev;
        // if(ori == rev) {
        //     return true;
        // }
        // else {
        //     return false;
        // }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Enter the Number : ");
        num = sc.nextInt();
        if(isPal(num)) {
            System.out.println(num + " is a Palindrome..!");
        }
        else {
            System.out.println(num + " is not palindrome..!");
        }
    }
}
