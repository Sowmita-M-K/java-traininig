import java.util.Scanner;
public class ifelseqe6 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("entre a year");
        int year = sc.nextInt();
        if(year%4==0){
            System.out.println("its a lear year");
        }
        else{
            System.out.println("not a leap year");
        }


    }
    
}
