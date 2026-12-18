
import java.util.Random;
import java.util.Scanner;

public class Main {

    static void getComputerChoice(int number) {
        if (number == 1) {
            System.out.println("computer chose: (1) Rock ");
        }
        else if (number == 2) {
            System.out.println("Computer chose: (2) Paper");
        }
        else {
            System.out.println("Computer chose: (3) Scissors");
        }
    }

    static void startGame(int n, int number) {

        System.out.println("okey! You chosee : " + n);

        if (n == number) {
            System.out.println("huh!Draw same choice");
        }
        else if ((n == 1 && number == 3) ||
                 (n == 2 && number == 1) ||
                 (n == 3 && number == 2)) {

            System.out.println("You Win!");
        }
        else {
            System.out.println("Computer Wins!");
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        System.out.println("game is started!,enter the below invalid number");
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");

        System.out.print("your choice is: ");
        int user = sc.nextInt();

        int number = r.nextInt(3) + 1;

        getComputerChoice(number);

        startGame(user, number);

        sc.close();
    }
}
