import java.util.Scanner;
public class ifelseqe2 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int num = sc.nextInt();
        if(num%2==0){
            System.out.println("its a even number");
        }
        else{
            System.out.println("its aodd number");
        }
    }
    
}
