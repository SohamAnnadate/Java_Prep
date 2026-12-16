import java.util.Scanner;

public class voting {
    public static void main(String[] args) {
        int age;
        Scanner sc =  new Scanner(System.in);

        System.out.print("Enter your age : ");
        age = sc.nextInt();

        if(age >= 18 ) {
            System.out.println("Eligible for Voting");
        }
        else {
            System.out.println("Not Eligible for Voting");
        }
        sc.close();
    }
}
