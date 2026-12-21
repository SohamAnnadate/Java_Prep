import java.util.Scanner;

public class countDigit {
    public static int count(int num) {
        int cnt = 0;
        while(num > 0) {
            num = num / 10;
            cnt++;
        }
        return cnt;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any Number : ");
        int num = sc.nextInt();
        System.out.println("Count is : " + count(num));
    }
}
