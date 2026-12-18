import java.util.Scanner;

public class square {
    public static int NumSqr(int sqr) {
        int num = sqr * sqr;
        return num;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int sqr = sc.nextInt();
        System.out.println("The Square of a number is : " + NumSqr(sqr));
        sc.close();
    }
}