import java.util.Scanner;
public class divi {
    static void checkValid(int n1,int n2) throws ArithmeticException{
        if(n2==0){
            throw new ArithmeticException("error: cannot divide by zero");
        }
        System.out.println("divide"+n1/n2);

    }
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        System.out.print("enter number 1: ");
        int n1 = input.nextInt();
        System.out.print("enter asecond n2: ");
        int n2 = input.nextInt();
        try {
            checkValid(n1,n2);
        } catch (ArithmeticException e) {
            System.out.println("zerodivision error");
        }
    }
    
}
