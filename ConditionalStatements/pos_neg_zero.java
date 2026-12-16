import java.util.Scanner;

public class pos_neg_zero {
    public static void main(String args[]) {
        int num;
        Scanner sc =  new Scanner(System.in);
        System.out.print("Enter the number : ");
        num = sc.nextInt();

        if(num == 0) {
            System.out.println(num + " number is zero");
        }
        if(num > 0) {
            System.out.println(num + " number is Positive");
        }
        else {
            System.out.println(num + " number is Negative");
        }
        sc.close();
    }
}
