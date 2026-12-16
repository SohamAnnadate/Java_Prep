import java.util.Scanner;

public class leapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year;

        System.out.println("Enter a Year : ");
        year = sc.nextInt();

        if(year % 400 == 0 || year % 4 == 0) {
            if(year % 100 != 0) {
                System.out.println("is it a leap year..");
            } else {
                System.out.println("it is not a leap year..");
            }
        }
        sc.close();
    }
}
