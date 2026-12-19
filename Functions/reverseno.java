import java.util.Scanner;

public class reverseno {
    public static int rev(int no) {
        int reverse = 0;
        while(no > 0) {
            int rem = no % 10;
            reverse = (reverse * 10) + rem;
            no = no / 10;
        }
        return reverse;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int no;
        System.out.print("Enter the Number : ");
        no = sc.nextInt();
        System.out.println("Reversed Number is : " + rev(no));
        sc.close();
    }
}
