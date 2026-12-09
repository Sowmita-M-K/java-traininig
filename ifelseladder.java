import java.util.Scanner;
public class ifelseladder {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a bil");
        int units = sc.nextInt();
        double bills;
        if(units<=0){
            System.out.println("invalid input");
        }
        else if (units<=100) {
            bills = units*1.5;
            System.out.println(bills + "its a current bill");
            
        }
        else if(units<=200){
            bills = units*2.5;
            System.out.println(bills + "its a current bill");
        }
        else if(units<=300){
            bills = units*4;
            System.out.println(bills+"its a curret bill");
        }
        else{
            bills = units*6;
            System.out.println(bills);
        }

    }
    
}
