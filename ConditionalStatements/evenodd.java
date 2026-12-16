import java.util.Scanner;

public class evenodd {
    public static void main(String args[]) {
        int n ;

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Number : ");
        n = sc.nextInt();

        if(n % 2 == 0 ) {
            System.out.println(n + " is Even No");
        } 
        else {
            System.out.println(n + " is Odd No");
        }
        sc.close();
    }
}
