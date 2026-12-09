import java.util.Scanner;

public class ifelse5 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a first number");
        int num1 = sc.nextInt();
        System.out.println("enter a second number");
        int num2 = sc.nextInt();
        System.out.println("enter a third number");
        int num3 = sc.nextInt();

        if (num1 > num2) {
            if (num1 > num3) {
                System.out.println("first number is a largest");
            } else {
                System.out.println("third number is a largest");
            }
        } else {
            if (num2 > num3) {
                System.out.println("second number is a largest");
            } else {
                System.out.println("third number is a largest");
            }
        }
    }
}