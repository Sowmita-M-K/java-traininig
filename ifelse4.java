import java.util.Scanner;
public class ifelse4 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a age: ");
        int age = sc.nextInt();
        System.out.println("enter a your citizenship");
        String citizen = sc.next();
        if(age>=18){
            if("INDIA".equals(citizen)){
                System.out.println("your eligiable to vote here");
            }
            else{
                System.out.println("your citzen is not to vote here");
            }
        }
        else{
            System.out.println("your are not eligeable to age");
        }
    }
    
}
