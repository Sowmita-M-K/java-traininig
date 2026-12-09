import java.util.Scanner;
public class ifelseqe3 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a first number");
        int first = sc.nextInt();
        System.out.println("enter a second number");
        int sec = sc.nextInt();
        if(first>sec){
            System.out.println(" first is largest");

        }
        else{
            System.out.println("second largest");
        }
        
        
    }
    
}
