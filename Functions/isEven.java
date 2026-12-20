import java.util.Scanner;

public class isEven {
    public static boolean Even(int no) {
        if(no % 2 == 0) {
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int no;
        System.out.println("Enter the Number : ");
        no = sc.nextInt();
        // System.out.println(Even(no));
        if(Even(no)) {
            System.out.println(no + " is Even");
        }
        else {
            System.out.println(no + " is Not Even");
        }
    }
}
