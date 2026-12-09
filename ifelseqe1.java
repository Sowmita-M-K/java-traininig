import java.util.Scanner;
public class ifelseqe1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number:  ");
        int num = sc.nextInt();
        if(num>=0){
            System.out.println("its a positive number");
        }
        else{
            System.out.println("its a negative number");
        }

    }
    
}
