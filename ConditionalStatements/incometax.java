
import java.util.Scanner;

public class incometax {
    public static void main(String[] args) {
        int income;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Income : ");
        income = sc.nextInt();

        if(income <= 250000) {
            System.out.println("You dont have to pay any tax.. ");
        } else if(income >= 250001 && income <= 500000) {
            System.out.println("You need to pay " + 0.05*income + " income tax");
        }  else if(income >= 500001 && income <= 1000000) {
            System.out.println("You need to pay " + 0.2*income + " income tax");
        }  else if(income > 1000000) {
            System.out.println("You need to pay " + 0.3*income + " income tax");
        }
        sc.close();
    }
}
