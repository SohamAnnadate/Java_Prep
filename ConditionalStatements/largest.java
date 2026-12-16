import java.util.Scanner;
public class largest {
    public static void main(String args[]) {
        int n, m;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Num 1 : ");
        n = sc.nextInt();

        System.out.print("Enter Num 2 : ");
        m = sc.nextInt();

        if(n > m) {
            System.out.print(n + " is Largest");
        }
        else {
            System.out.print(m + " is Greater");
        }
        sc.close();
    }
}
